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
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;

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

    @Nested
    @DisplayName("Cenários Válidos e Formatos Brasileiros")
    class CenariosValidosEFormatos {
        @Test
        @Tag("model")
        void deve_armazenar_todos_os_campos_e_herdar_auditoria() {
            LocalDateTime agora = LocalDateTime.of(2024, 3, 10, 14, 0);
            endereco.setLogradouro("Rua das Flores");
            endereco.setNumero("123-A");
            endereco.setCidade("Suzano");
            endereco.setEstado("sp");
            endereco.setCep("08600-000");
            endereco.setCriadoPor("Carlos");
            endereco.setDataHoraCriacao(agora);
            endereco.setAlteradoPor("Ana");
            endereco.setDataHoraAlteracao(agora.plusHours(1));
            assertAll(() -> assertThat(endereco, instanceOf(Auditoria.class)), () -> assertEquals("Rua das Flores", endereco.getLogradouro()), () -> assertEquals("123-A", endereco.getNumero()), () -> assertEquals("Suzano", endereco.getCidade()), () -> assertThat(endereco.getEstado(), is("SP")), () -> assertThat(endereco.getCep(), equalTo("08600-000")), () -> assertEquals("Carlos", endereco.getCriadoPor()), () -> assertEquals("Ana", endereco.getAlteradoPor()));
        }

        @ParameterizedTest
        @ValueSource(strings = {"Rua A", "Av. Brasil, 200", "Praça da Sé"})
        void deve_aceitar_variacoes_validas_de_logradouro_e_numero_e_cidade(String texto) {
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
        void nao_deve_aceitar_logradouro_vazio_e_preserva_anterior(String valor) {
            endereco.setLogradouro("Rua A");
            IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> endereco.setLogradouro(valor));
            assertAll(() -> assertEquals(logradouroObrigatorio(), erro.getMessage()), () -> assertEquals("Rua A", endereco.getLogradouro()));
        }

        @ParameterizedTest
        @NullAndEmptySource
        @ValueSource(strings = {" ", "  ", "\t", "\n"})
        void nao_deve_aceitar_numero_vazio_e_preserva_anterior(String valor) {
            endereco.setNumero("10");
            IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> endereco.setNumero(valor));
            assertAll(() -> assertEquals(numeroObrigatorio(), erro.getMessage()), () -> assertEquals("10", endereco.getNumero()));
        }

        @ParameterizedTest
        @NullAndEmptySource
        @ValueSource(strings = {" ", "  ", "\t", "\n"})
        void nao_deve_aceitar_cidade_vazia_e_preserva_anterior(String valor) {
            endereco.setCidade("Suzano");
            IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> endereco.setCidade(valor));
            assertAll(() -> assertEquals(cidadeObrigatoria(), erro.getMessage()), () -> assertEquals("Suzano", endereco.getCidade()));
        }

        @ParameterizedTest
        @NullAndEmptySource
        @ValueSource(strings = {" ", "  ", "\t", "\n"})
        void nao_deve_aceitar_estado_vazio_e_preserva_anterior(String valor) {
            endereco.setEstado("SP");
            IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> endereco.setEstado(valor));
            assertAll(() -> assertEquals(estadoObrigatorio(), erro.getMessage()), () -> assertEquals("SP", endereco.getEstado()));
        }

        @ParameterizedTest
        @ValueSource(strings = {"XX", "BR", "S", "SPP", "S1", "12", "S ", " SP", "S-P"})
        void nao_deve_aceitar_uf_invalida_e_preserva_anterior(String uf) {
            endereco.setEstado("SP");
            IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> endereco.setEstado(uf));
            assertAll(() -> assertEquals(estadoInvalido(), erro.getMessage()), () -> assertEquals("SP", endereco.getEstado()));
        }

        @ParameterizedTest
        @NullAndEmptySource
        @ValueSource(strings = {" ", "  ", "\t", "\n"})
        void nao_deve_aceitar_cep_vazio_e_preserva_anterior(String valor) {
            endereco.setCep("08600000");
            IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> endereco.setCep(valor));
            assertAll(() -> assertEquals(cepObrigatorio(), erro.getMessage()), () -> assertEquals("08600000", endereco.getCep()));
        }

        @ParameterizedTest
        @ValueSource(strings = {"1234567", "123456789", "1234-5678", "0860-0000", "12345-67A", "A8600000", "08600 000", "-", " 08600000", "08600000 "})
        void nao_deve_aceitar_cep_invalido_e_preserva_anterior(String cep) {
            endereco.setCep("08600000");
            IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> endereco.setCep(cep));
            assertAll(() -> assertEquals(cepInvalido(), erro.getMessage()), () -> assertEquals("08600000", endereco.getCep()));
        }
    }

    @Nested
    @DisplayName("Igualdade e ToString")
    class IgualdadeEToString {
        @Test
        void deve_respeitar_contrato_e_ignorar_auditoria_na_igualdade() {
            Endereco a = criarEnderecoCompleto("Ana");
            Endereco b = criarEnderecoCompleto("Bia");
            Endereco c = criarEnderecoCompleto("Carlos");
            assertAll(() -> assertTrue(a.equals(a)), () -> assertEquals(a, b), () -> assertEquals(b, a), () -> assertEquals(b, c), () -> assertEquals(a, c), () -> assertEquals(a.hashCode(), b.hashCode()), () -> assertFalse(a.equals(null)), () -> assertNotEquals(a, new Telefone()));
        }

        @Test
        void deve_comparar_cada_atributo_e_formato_literal_do_cep() {
            List<Consumer<Endereco>> alteracoes = List.of(e -> e.setLogradouro("Rua"), e -> e.setNumero("1"), e -> e.setCidade("Suzano"), e -> e.setEstado("SP"), e -> e.setCep("08600000"));
            for (Consumer<Endereco> alterar : alteracoes) {
                Endereco diferente = new Endereco();
                alterar.accept(diferente);
                assertNotEquals(new Endereco(), diferente);
            }
            List<Consumer<Endereco>> mutacoesCompletas = List.of(e -> e.setLogradouro("Outra Rua"), e -> e.setNumero("2000"), e -> e.setCidade("Mogi"), e -> e.setEstado("RJ"), e -> e.setCep("01310100"));
            for (Consumer<Endereco> mutar : mutacoesCompletas) {
                Endereco base = criarEnderecoCompleto("Ana");
                Endereco alterado = criarEnderecoCompleto("Ana");
                mutar.accept(alterado);
                assertNotEquals(base, alterado);
            }
            Endereco semHifen = new Endereco();
            semHifen.setCep("08600000");
            Endereco comHifen = new Endereco();
            comHifen.setCep("08600-000");
            assertNotEquals(semHifen, comHifen);
        }

        @Test
        void deve_exibir_endereco_e_auditoria_no_to_string() {
            Endereco completo = criarEnderecoCompleto("Ana");
            completo.setAlteradoPor("Bia");
            String texto = completo.toString();
            assertAll(() -> assertThat(texto, containsString("Endereco{")), () -> assertThat(texto, containsString("logradouro=Av. Paulista")), () -> assertThat(texto, containsString("numero=1000")), () -> assertThat(texto, containsString("cidade=São Paulo")), () -> assertThat(texto, containsString("estado=SP")), () -> assertThat(texto, containsString("cep=01310-100")), () -> assertThat(texto, containsString("criadoPor=Ana")), () -> assertThat(texto, containsString("alteradoPor=Bia")));
        }
    }
}
