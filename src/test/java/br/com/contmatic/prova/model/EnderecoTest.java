package br.com.contmatic.prova.model;

import static br.com.contmatic.prova.constants.ComumConstants.numeroObrigatorio;
import static br.com.contmatic.prova.constants.EnderecoConstants.cepInvalido;
import static br.com.contmatic.prova.constants.EnderecoConstants.cepObrigatorio;
import static br.com.contmatic.prova.constants.EnderecoConstants.cidadeObrigatoria;
import static br.com.contmatic.prova.constants.EnderecoConstants.estadoInvalido;
import static br.com.contmatic.prova.constants.EnderecoConstants.estadoObrigatorio;
import static br.com.contmatic.prova.constants.EnderecoConstants.logradouroObrigatorio;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.instanceOf;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.LocalDateTime;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.function.Supplier;

@DisplayName("Endereco")
public class EnderecoTest {
    private Endereco endereco;

    @BeforeEach
    void iniciarEndereco() {
        endereco = new Endereco();
    }

    private Endereco criarEnderecoCompleto(String criadoPor) {
        Endereco item = new Endereco();
        item.setLogradouro("Av. Paulista");
        item.setNumero("1000");
        item.setCidade("São Paulo");
        item.setEstado("SP");
        item.setCep("01310-100");
        item.setCriadoPor(criadoPor);
        return item;
    }

    private void verificarPreservacaoDeTexto(String valorAnterior, Consumer<String> acao, Supplier<String> leitor, String valorInvalido, String mensagemEsperada) {
        acao.accept(valorAnterior);
        IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> acao.accept(valorInvalido));
        assertAll(() -> assertEquals(mensagemEsperada, erro.getMessage()), () -> assertEquals(valorAnterior, leitor.get()));
    }

    private void assertDiferemPorAtributo(Consumer<Endereco> mutarParcial, Consumer<Endereco> mutarCompleto) {
        Endereco original = new Endereco();
        Endereco diferente = new Endereco();
        mutarParcial.accept(diferente);
        assertNotEquals(original, diferente);
        Endereco completo = criarEnderecoCompleto("Ana");
        Endereco alterado = criarEnderecoCompleto("Ana");
        mutarCompleto.accept(alterado);
        assertNotEquals(completo, alterado);
    }

    @Nested
    @DisplayName("Cenários Válidos e Formatos Brasileiros")
    class CenariosValidosEFormatos {
        @Test
        @Tag("model")
        void deve_armazenar_campos_de_endereco() {
            endereco.setLogradouro("Rua das Flores");
            endereco.setNumero("123-A");
            endereco.setCidade("Suzano");
            endereco.setEstado("SP");
            endereco.setCep("08600-000");
            assertAll(() -> assertEquals("Rua das Flores", endereco.getLogradouro()), () -> assertEquals("123-A", endereco.getNumero()), () -> assertEquals("Suzano", endereco.getCidade()), () -> assertThat(endereco.getEstado(), is("SP")), () -> assertThat(endereco.getCep(), equalTo("08600-000")));
        }

        @Test
        void deve_normalizar_uf_para_maiusculas() {
            endereco.setEstado("sp");
            assertThat(endereco.getEstado(), is("SP"));
        }

        @Test
        void deve_armazenar_auditoria_herdada() {
            LocalDateTime agora = LocalDateTime.of(2024, 3, 10, 14, 0);
            endereco.setCriadoPor("Carlos");
            endereco.setDataHoraCriacao(agora);
            endereco.setAlteradoPor("Ana");
            endereco.setDataHoraAlteracao(agora.plusHours(1));
            assertAll(() -> assertThat(endereco, instanceOf(Auditoria.class)), () -> assertEquals("Carlos", endereco.getCriadoPor()), () -> assertEquals(agora, endereco.getDataHoraCriacao()), () -> assertEquals("Ana", endereco.getAlteradoPor()), () -> assertEquals(agora.plusHours(1), endereco.getDataHoraAlteracao()));
        }

        @ParameterizedTest
        @ValueSource(strings = {"Rua A", "Av. Brasil, 200", "Praça da Sé"})
        void deve_aceitar_variacoes_de_textos_livres(String texto) {
            endereco.setLogradouro(texto);
            endereco.setNumero("S/N");
            endereco.setCidade("São José dos Campos");
            assertAll(() -> assertEquals(texto, endereco.getLogradouro()), () -> assertEquals("S/N", endereco.getNumero()), () -> assertEquals("São José dos Campos", endereco.getCidade()));
        }

        @ParameterizedTest
        @ValueSource(strings = {"AC", "AL", "AP", "AM", "BA", "CE", "DF", "ES", "GO", "MA", "MT", "MS", "MG", "PA", "PB", "PR", "PE", "PI", "RJ", "RN", "RS", "RO", "RR", "SC", "SP", "SE", "TO", "sp", "Sp", "rJ", "mg", "df", "to"})
        void deve_aceitar_todas_as_ufs_brasileiras_em_qualquer_caixa(String uf) {
            endereco.setEstado(uf);
            assertEquals(uf.toUpperCase(Locale.ROOT), endereco.getEstado());
        }

        @ParameterizedTest
        @ValueSource(strings = {"00000000", "08600000", "08600-000", "99999-999"})
        void deve_aceitar_cep_valido_com_ou_sem_hifen(String cep) {
            endereco.setCep(cep);
            assertEquals(cep, endereco.getCep());
        }
    }

    @Nested
    @DisplayName("Cenários Inválidos de Endereço")
    class CenariosInvalidosEndereco {
        @ParameterizedTest
        @NullAndEmptySource
        @ValueSource(strings = {" ", "  ", "\t", "\n"})
        void deve_preservar_logradouro_anterior_quando_vazio(String valor) {
            verificarPreservacaoDeTexto("Rua A", endereco::setLogradouro, endereco::getLogradouro, valor, logradouroObrigatorio());
        }

        @ParameterizedTest
        @NullAndEmptySource
        @ValueSource(strings = {" ", "  ", "\t", "\n"})
        void deve_preservar_numero_anterior_quando_vazio(String valor) {
            verificarPreservacaoDeTexto("10", endereco::setNumero, endereco::getNumero, valor, numeroObrigatorio());
        }

        @ParameterizedTest
        @NullAndEmptySource
        @ValueSource(strings = {" ", "  ", "\t", "\n"})
        void deve_preservar_cidade_anterior_quando_vazia(String valor) {
            verificarPreservacaoDeTexto("Suzano", endereco::setCidade, endereco::getCidade, valor, cidadeObrigatoria());
        }

        @ParameterizedTest
        @NullAndEmptySource
        @ValueSource(strings = {" ", "  ", "\t", "\n"})
        void deve_preservar_estado_anterior_quando_vazio(String valor) {
            verificarPreservacaoDeTexto("SP", endereco::setEstado, endereco::getEstado, valor, estadoObrigatorio());
        }

        @ParameterizedTest
        @ValueSource(strings = {"XX", "BR", "S", "SPP", "S1", "12", "S ", " SP", "S-P"})
        void deve_preservar_estado_anterior_quando_uf_invalida(String uf) {
            verificarPreservacaoDeTexto("SP", endereco::setEstado, endereco::getEstado, uf, estadoInvalido());
        }

        @ParameterizedTest
        @NullAndEmptySource
        @ValueSource(strings = {" ", "  ", "\t", "\n"})
        void deve_preservar_cep_anterior_quando_vazio(String valor) {
            verificarPreservacaoDeTexto("08600000", endereco::setCep, endereco::getCep, valor, cepObrigatorio());
        }

        @ParameterizedTest
        @ValueSource(strings = {"1234567", "123456789", "1234-5678", "0860-0000", "12345-67A", "A8600000", "08600 000", "-", " 08600000", "08600000 "})
        void deve_preservar_cep_anterior_quando_invalido(String cep) {
            verificarPreservacaoDeTexto("08600000", endereco::setCep, endereco::getCep, cep, cepInvalido());
        }
    }

    @Nested
    @DisplayName("Igualdade e ToString")
    class IgualdadeEToString {
        @Test
        void deve_respeitar_contrato_de_igualdade_ignorando_auditoria() {
            Endereco a = criarEnderecoCompleto("Ana");
            Endereco b = criarEnderecoCompleto("Bia");
            Endereco c = criarEnderecoCompleto("Carlos");
            assertAll(() -> assertTrue(a.equals(a)), () -> assertEquals(a, b), () -> assertEquals(b, a), () -> assertEquals(b, c), () -> assertEquals(a, c), () -> assertFalse(a.equals(null)), () -> assertNotEquals(a, new Telefone()));
        }

        @Test
        void deve_possuir_hashcode_consistente_com_igualdade() {
            Endereco a = criarEnderecoCompleto("Ana");
            Endereco b = criarEnderecoCompleto("Bia");
            assertEquals(a.hashCode(), b.hashCode());
        }

        @Test
        void deve_diferenciar_por_logradouro() {
            assertDiferemPorAtributo(e -> e.setLogradouro("Rua"), e -> e.setLogradouro("Outra Rua"));
        }

        @Test
        void deve_diferenciar_por_numero() {
            assertDiferemPorAtributo(e -> e.setNumero("1"), e -> e.setNumero("2000"));
        }

        @Test
        void deve_diferenciar_por_cidade() {
            assertDiferemPorAtributo(e -> e.setCidade("Suzano"), e -> e.setCidade("Mogi"));
        }

        @Test
        void deve_diferenciar_por_estado() {
            assertDiferemPorAtributo(e -> e.setEstado("SP"), e -> e.setEstado("RJ"));
        }

        @Test
        void deve_diferenciar_por_cep() {
            assertDiferemPorAtributo(e -> e.setCep("08600000"), e -> e.setCep("01310100"));
        }

        @Test
        void deve_diferenciar_formato_de_cep_com_hifen_do_sem_hifen() {
            Endereco semHifen = new Endereco();
            semHifen.setCep("08600000");
            Endereco comHifen = new Endereco();
            comHifen.setCep("08600-000");
            assertNotEquals(semHifen, comHifen);
        }

        @Test
        void deve_exibir_campos_de_endereco_no_to_string() {
            Endereco completo = criarEnderecoCompleto("Ana");
            String texto = completo.toString();
            assertAll(() -> assertThat(texto, containsString("Endereco{")), () -> assertThat(texto, containsString("logradouro=Av. Paulista")), () -> assertThat(texto, containsString("numero=1000")), () -> assertThat(texto, containsString("cidade=São Paulo")), () -> assertThat(texto, containsString("estado=SP")), () -> assertThat(texto, containsString("cep=01310-100")));
        }

        @Test
        void deve_exibir_campos_de_auditoria_no_to_string() {
            Endereco completo = criarEnderecoCompleto("Ana");
            completo.setAlteradoPor("Bia");
            String texto = completo.toString();
            assertAll(() -> assertThat(texto, containsString("criadoPor=Ana")), () -> assertThat(texto, containsString("alteradoPor=Bia")));
        }
    }
}
