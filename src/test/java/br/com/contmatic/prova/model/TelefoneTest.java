package br.com.contmatic.prova.model;

import static br.com.contmatic.prova.constants.ComumConstants.numeroObrigatorio;
import static br.com.contmatic.prova.constants.TelefoneConstants.dddInvalido;
import static br.com.contmatic.prova.constants.TelefoneConstants.dddObrigatorio;
import static br.com.contmatic.prova.constants.TelefoneConstants.numeroInvalido;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.containsString;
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
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.LocalDateTime;
import java.util.function.Consumer;
import java.util.function.Supplier;

@DisplayName("Telefone")
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class TelefoneTest {
    private Telefone telefone;

    @BeforeEach
    void iniciarTelefone() {
        telefone = new Telefone();
    }

    private Telefone criarTelefoneCompleto(String ddd, String numero, String criadoPor) {
        Telefone item = new Telefone();
        item.setDdd(ddd);
        item.setNumero(numero);
        item.setCriadoPor(criadoPor);
        return item;
    }

    private void verificarPreservacaoDeTexto(String valorAnterior, Consumer<String> acao, Supplier<String> leitor, String valorInvalido, String mensagemEsperada) {
        acao.accept(valorAnterior);
        IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> acao.accept(valorInvalido));
        assertAll(() -> assertEquals(mensagemEsperada, erro.getMessage()), () -> assertEquals(valorAnterior, leitor.get()));
    }

    private void assertDiferemPorAtributo(Consumer<Telefone> mutarParcial, Consumer<Telefone> mutarCompleto) {
        Telefone original = new Telefone();
        Telefone diferente = new Telefone();
        mutarParcial.accept(diferente);
        assertNotEquals(original, diferente);
        Telefone completo = criarTelefoneCompleto("11", "912345678", "Ana");
        Telefone alterado = criarTelefoneCompleto("11", "912345678", "Ana");
        mutarCompleto.accept(alterado);
        assertNotEquals(completo, alterado);
    }

    @Nested
    @DisplayName("Cenários Válidos e Formatos")
    class CenariosValidosEFormatos {
        @Test
        @Tag("model")
        void deve_armazenar_campos_de_telefone() {
            telefone.setDdd("11");
            telefone.setNumero("91234-5678");
            assertAll(() -> assertThat(telefone.getDdd(), is("11")), () -> assertEquals("91234-5678", telefone.getNumero()));
        }

        @Test
        void deve_armazenar_auditoria_herdada() {
            LocalDateTime agora = LocalDateTime.of(2024, 4, 20, 16, 15);
            telefone.setCriadoPor("Ana");
            telefone.setDataHoraCriacao(agora);
            telefone.setAlteradoPor("Bia");
            telefone.setDataHoraAlteracao(agora.plusMinutes(10));
            assertAll(() -> assertThat(telefone, instanceOf(Auditoria.class)), () -> assertEquals("Ana", telefone.getCriadoPor()), () -> assertEquals(agora, telefone.getDataHoraCriacao()), () -> assertEquals("Bia", telefone.getAlteradoPor()), () -> assertEquals(agora.plusMinutes(10), telefone.getDataHoraAlteracao()));
        }

        @ParameterizedTest
        @ValueSource(strings = {"00", "11", "21", "99"})
        void deve_aceitar_ddd_com_dois_digitos(String ddd) {
            telefone.setDdd(ddd);
            assertEquals(ddd, telefone.getDdd());
        }

        @ParameterizedTest
        @ValueSource(strings = {"12345678", "1234-5678", "912345678", "91234-5678", "81234-5678"})
        void deve_aceitar_telefone_com_oito_ou_nove_digitos(String numero) {
            telefone.setNumero(numero);
            assertEquals(numero, telefone.getNumero());
        }
    }

    @Nested
    @DisplayName("Cenários Inválidos de Telefone")
    class CenariosInvalidosTelefone {
        @ParameterizedTest
        @NullAndEmptySource
        @ValueSource(strings = {" ", "  ", "\t", "\n"})
        void deve_preservar_ddd_anterior_quando_vazio(String valor) {
            verificarPreservacaoDeTexto("11", telefone::setDdd, telefone::getDdd, valor, dddObrigatorio());
        }

        @ParameterizedTest
        @ValueSource(strings = {"1", "111", "a1", "AA", "(11)", "+11", "1-1", " 11", "11 "})
        void deve_preservar_ddd_anterior_quando_invalido(String ddd) {
            verificarPreservacaoDeTexto("11", telefone::setDdd, telefone::getDdd, ddd, dddInvalido());
        }

        @ParameterizedTest
        @NullAndEmptySource
        @ValueSource(strings = {" ", "  ", "\t", "\n"})
        void deve_preservar_numero_anterior_quando_vazio(String valor) {
            verificarPreservacaoDeTexto("12345678", telefone::setNumero, telefone::getNumero, valor, numeroObrigatorio());
        }

        @ParameterizedTest
        @ValueSource(strings = {"1234567", "1234567890", "123-45678", "12345-67890", "1234-567A", "abcdefgh", "1234--5678", "1234 5678", " 12345678", "912345678 "})
        void deve_preservar_numero_anterior_quando_invalido(String numero) {
            verificarPreservacaoDeTexto("12345678", telefone::setNumero, telefone::getNumero, numero, numeroInvalido());
        }
    }

    @Nested
    @DisplayName("Igualdade e ToString")
    class IgualdadeEToString {
        @Test
        void deve_respeitar_contrato_de_igualdade_ignorando_auditoria() {
            Telefone a = criarTelefoneCompleto("11", "912345678", "Ana");
            Telefone b = criarTelefoneCompleto("11", "912345678", "Bia");
            Telefone c = criarTelefoneCompleto("11", "912345678", "Carlos");
            assertAll(() -> assertTrue(a.equals(a)), () -> assertEquals(a, b), () -> assertEquals(b, a), () -> assertEquals(b, c), () -> assertEquals(a, c), () -> assertFalse(a.equals(null)), () -> assertNotEquals(a, new Auditoria()));
        }

        @Test
        void deve_possuir_hashcode_consistente_com_igualdade() {
            Telefone a = criarTelefoneCompleto("11", "912345678", "Ana");
            Telefone b = criarTelefoneCompleto("11", "912345678", "Bia");
            assertEquals(a.hashCode(), b.hashCode());
        }

        @Test
        void deve_diferenciar_por_ddd() {
            assertDiferemPorAtributo(t -> t.setDdd("11"), t -> t.setDdd("21"));
        }

        @Test
        void deve_diferenciar_por_numero() {
            assertDiferemPorAtributo(t -> t.setNumero("12345678"), t -> t.setNumero("987654321"));
        }

        @Test
        void deve_diferenciar_formato_de_numero_com_hifen_do_sem_hifen() {
            Telefone semHifen = criarTelefoneCompleto("11", "912345678", "Ana");
            Telefone comHifen = criarTelefoneCompleto("11", "91234-5678", "Ana");
            assertNotEquals(semHifen, comHifen);
        }

        @Test
        void deve_exibir_campos_de_telefone_no_to_string() {
            Telefone completo = criarTelefoneCompleto("11", "12345678", "Ana");
            String texto = completo.toString();
            assertAll(() -> assertThat(texto, containsString("Telefone{")), () -> assertThat(texto, containsString("ddd=11")), () -> assertThat(texto, containsString("numero=12345678")));
        }

        @Test
        void deve_exibir_campos_de_auditoria_no_to_string() {
            Telefone completo = criarTelefoneCompleto("11", "12345678", "Ana");
            completo.setAlteradoPor("Bia");
            String texto = completo.toString();
            assertAll(() -> assertThat(texto, containsString("criadoPor=Ana")), () -> assertThat(texto, containsString("alteradoPor=Bia")));
        }
    }
}
