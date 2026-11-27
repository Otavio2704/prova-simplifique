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
import org.junit.jupiter.api.TestInfo;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.LocalDateTime;
import java.util.List;
import java.util.function.Consumer;

@DisplayName("Telefone")
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class TelefoneTest {
    private Telefone telefone;

    @BeforeEach
    void iniciarTelefone(TestInfo info) {
        telefone = new Telefone();
        assertTrue(info.getDisplayName() != null);
    }

    private Telefone criarTelefoneCompleto(String ddd, String numero, String criadoPor) {
        Telefone item = new Telefone();
        item.setDdd(ddd);
        item.setNumero(numero);
        item.setCriadoPor(criadoPor);
        return item;
    }

    @Nested
    @DisplayName("Cenários Válidos e Formatos")
    class CenariosValidosEFormatos {
        @Test
        @Tag("model")
        void deve_armazenar_ddd_numero_e_auditoria_herdada() {
            LocalDateTime agora = LocalDateTime.of(2024, 4, 20, 16, 15);
            telefone.setDdd("11");
            telefone.setNumero("91234-5678");
            telefone.setCriadoPor("Ana");
            telefone.setDataHoraCriacao(agora);
            telefone.setAlteradoPor("Bia");
            telefone.setDataHoraAlteracao(agora.plusMinutes(10));
            assertAll(() -> assertThat(telefone, instanceOf(Auditoria.class)), () -> assertThat(telefone.getDdd(), is("11")), () -> assertEquals("91234-5678", telefone.getNumero()), () -> assertEquals("Ana", telefone.getCriadoPor()), () -> assertEquals("Bia", telefone.getAlteradoPor()));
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
        void nao_deve_aceitar_ddd_vazio_e_preserva_anterior(String valor) {
            telefone.setDdd("11");
            IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> telefone.setDdd(valor));
            assertAll(() -> assertEquals(dddObrigatorio(), erro.getMessage()), () -> assertEquals("11", telefone.getDdd()));
        }

        @ParameterizedTest
        @ValueSource(strings = {"1", "111", "a1", "AA", "(11)", "+11", "1-1", " 11", "11 "})
        void nao_deve_aceitar_ddd_invalido_e_preserva_anterior(String ddd) {
            telefone.setDdd("11");
            IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> telefone.setDdd(ddd));
            assertAll(() -> assertEquals(dddInvalido(), erro.getMessage()), () -> assertEquals("11", telefone.getDdd()));
        }

        @ParameterizedTest
        @NullAndEmptySource
        @ValueSource(strings = {" ", "  ", "\t", "\n"})
        void nao_deve_aceitar_numero_vazio_e_preserva_anterior(String valor) {
            telefone.setNumero("12345678");
            IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> telefone.setNumero(valor));
            assertAll(() -> assertEquals(numeroObrigatorio(), erro.getMessage()), () -> assertEquals("12345678", telefone.getNumero()));
        }

        @ParameterizedTest
        @ValueSource(strings = {"1234567", "1234567890", "123-45678", "12345-67890", "1234-567A", "abcdefgh", "1234--5678", "1234 5678", " 12345678", "912345678 "})
        void nao_deve_aceitar_numero_invalido_e_preserva_anterior(String numero) {
            telefone.setNumero("12345678");
            IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> telefone.setNumero(numero));
            assertAll(() -> assertEquals(numeroInvalido(), erro.getMessage()), () -> assertEquals("12345678", telefone.getNumero()));
        }
    }

    @Nested
    @DisplayName("Igualdade e ToString")
    class IgualdadeEToString {
        @Test
        void deve_respeitar_contrato_e_ignorar_auditoria_na_igualdade() {
            Telefone a = criarTelefoneCompleto("11", "912345678", "Ana");
            Telefone b = criarTelefoneCompleto("11", "912345678", "Bia");
            Telefone c = criarTelefoneCompleto("11", "912345678", "Carlos");
            assertAll(() -> assertTrue(a.equals(a)), () -> assertEquals(a, b), () -> assertEquals(b, a), () -> assertEquals(b, c), () -> assertEquals(a, c), () -> assertEquals(a.hashCode(), b.hashCode()), () -> assertFalse(a.equals(null)), () -> assertNotEquals(a, new Auditoria()));
        }

        @Test
        void deve_comparar_cada_atributo_e_formato_literal_do_numero() {
            List<Consumer<Telefone>> alteracoes = List.of(t -> t.setDdd("11"), t -> t.setNumero("12345678"));
            for (Consumer<Telefone> alterar : alteracoes) {
                Telefone diferente = new Telefone();
                alterar.accept(diferente);
                assertNotEquals(new Telefone(), diferente);
            }
            Telefone semHifen = criarTelefoneCompleto("11", "912345678", "Ana");
            Telefone comHifen = criarTelefoneCompleto("11", "91234-5678", "Ana");
            Telefone outroDdd = criarTelefoneCompleto("21", "912345678", "Ana");
            Telefone outroNumero = criarTelefoneCompleto("11", "987654321", "Ana");
            assertAll(() -> assertNotEquals(semHifen, comHifen), () -> assertNotEquals(semHifen, outroDdd), () -> assertNotEquals(semHifen, outroNumero));
        }

        @Test
        void deve_exibir_telefone_e_auditoria_no_to_string() {
            Telefone completo = criarTelefoneCompleto("11", "12345678", "Ana");
            completo.setAlteradoPor("Bia");
            String texto = completo.toString();
            assertAll(() -> assertThat(texto, containsString("Telefone{")), () -> assertThat(texto, containsString("ddd=11")), () -> assertThat(texto, containsString("numero=12345678")), () -> assertThat(texto, containsString("criadoPor=Ana")), () -> assertThat(texto, containsString("alteradoPor=Bia")));
        }
    }
}
