package br.com.contmatic.prova.model;

import static br.com.contmatic.prova.constants.AuditoriaConstants.alteradoPorObrigatorio;
import static br.com.contmatic.prova.constants.AuditoriaConstants.criadoPorObrigatorio;
import static br.com.contmatic.prova.constants.AuditoriaConstants.dataHoraAlteracaoObrigatoria;
import static br.com.contmatic.prova.constants.AuditoriaConstants.dataHoraCriacaoObrigatoria;
import static br.com.contmatic.prova.constants.AuditoriaConstants.datasInvalidas;
import static br.com.contmatic.prova.util.ValidacaoUtil.ehMaiorOuIgualQue;
import static br.com.contmatic.prova.util.ValidacaoUtil.ehMaiorQue;
import static br.com.contmatic.prova.util.ValidacaoUtil.estaNulo;
import static br.com.contmatic.prova.util.ValidacaoUtil.naoEstaNulo;
import static br.com.contmatic.prova.util.ValidacaoUtil.saoIguais;
import static br.com.contmatic.prova.util.ValidacaoUtil.validarColecaoNaoVazia;
import static br.com.contmatic.prova.util.ValidacaoUtil.validarDataNaoFutura;
import static br.com.contmatic.prova.util.ValidacaoUtil.validarDatasEmOrdem;
import static br.com.contmatic.prova.util.ValidacaoUtil.validarElementosNaoNulos;
import static br.com.contmatic.prova.util.ValidacaoUtil.validarFormato;
import static br.com.contmatic.prova.util.ValidacaoUtil.validarIguais;
import static br.com.contmatic.prova.util.ValidacaoUtil.validarMaiorOuIgualQue;
import static br.com.contmatic.prova.util.ValidacaoUtil.validarMaiorQue;
import static br.com.contmatic.prova.util.ValidacaoUtil.validarNaoNulo;
import static br.com.contmatic.prova.util.ValidacaoUtil.validarTextoNaoEmBranco;
import static br.com.contmatic.prova.util.ValidacaoUtil.validarTextoNaoVazio;
import static br.com.contmatic.prova.util.ValidacaoUtil.validarTextoObrigatorio;
import static java.math.BigDecimal.ONE;
import static java.math.BigDecimal.TEN;
import static java.math.BigDecimal.ZERO;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrowsExactly;
import static org.junit.jupiter.api.Assertions.assertTimeout;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assumptions.assumeTrue;
import static org.junit.jupiter.api.DynamicTest.dynamicTest;
import static org.junit.jupiter.params.provider.Arguments.arguments;

import br.com.contmatic.prova.constants.AuditoriaConstants;
import br.com.contmatic.prova.constants.ComumConstants;
import br.com.contmatic.prova.constants.DocumentoConstants;
import br.com.contmatic.prova.constants.EmpresaConstants;
import br.com.contmatic.prova.constants.EnderecoConstants;
import br.com.contmatic.prova.constants.TelefoneConstants;
import br.com.contmatic.prova.constants.ValidacaoConstants;
import br.com.contmatic.prova.util.CnpjUtil;
import br.com.contmatic.prova.util.CpfUtil;
import br.com.contmatic.prova.util.ValidacaoUtil;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.DisplayNameGenerator;
import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.RepetitionInfo;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;
import org.junit.jupiter.api.TestInfo;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.api.condition.DisabledOnOs;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;
import org.junit.jupiter.api.condition.EnabledOnOs;
import org.junit.jupiter.api.condition.OS;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;
import org.junit.jupiter.params.provider.ArgumentsSource;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.lang.reflect.Modifier;
import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.stream.Stream;

@DisplayName("Auditoria e Utilitários")
@DisplayNameGeneration(DisplayNameGenerator.ReplaceUnderscores.class)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class AuditoriaTest {
    private static LocalDateTime dataBase;
    private Auditoria auditoria;

    @BeforeAll
    static void iniciarSuite() {
        dataBase = LocalDateTime.of(2024, 6, 15, 10, 30);
    }

    @AfterAll
    static void finalizarSuite() {
        dataBase = null;
    }

    @BeforeEach
    void iniciarAuditoria() {
        auditoria = new Auditoria();
    }

    @AfterEach
    void limparAuditoria() {
        auditoria = null;
    }

    private Auditoria criarAuditoriaCompleta() {
        Auditoria registro = new Auditoria();
        registro.setCriadoPor("Ana");
        registro.setDataHoraCriacao(dataBase);
        registro.setAlteradoPor("Bia");
        registro.setDataHoraAlteracao(dataBase.plusHours(2));
        return registro;
    }

    private void verificarPreservacaoDeTexto(String valorAnterior, Consumer<String> acao, Supplier<String> leitor, String valorInvalido, String mensagemEsperada) {
        acao.accept(valorAnterior);
        IllegalArgumentException erro = assertThrowsExactly(IllegalArgumentException.class, () -> acao.accept(valorInvalido));
        assertAll(() -> assertEquals(mensagemEsperada, erro.getMessage()), () -> assertEquals(valorAnterior, leitor.get()));
    }

    private void assertDiferemPorAtributo(Consumer<Auditoria> mutarParcial, Consumer<Auditoria> mutarCompleto) {
        Auditoria original = new Auditoria();
        Auditoria diferente = new Auditoria();
        mutarParcial.accept(diferente);
        assertNotEquals(original, diferente);
        assertNotEquals(diferente, original);
        Auditoria completo = criarAuditoriaCompleta();
        Auditoria alterado = criarAuditoriaCompleta();
        mutarCompleto.accept(alterado);
        assertNotEquals(completo, alterado);
    }

    @Nested
    @DisplayName("Armazenamento e Herança")
    class ArmazenamentoEHeranca {
        @Test
        @Order(1)
        @Tag("model")
        @Timeout(2)
        void deve_armazenar_todos_os_campos_de_auditoria() {
            auditoria.setCriadoPor("Ana");
            auditoria.setAlteradoPor("Bia");
            auditoria.setDataHoraCriacao(dataBase);
            auditoria.setDataHoraAlteracao(dataBase.plusMinutes(5));
            assertAll(() -> assertThat(auditoria.getCriadoPor(), is("Ana")), () -> assertThat(auditoria.getAlteradoPor(), equalTo("Bia")), () -> assertEquals(dataBase, auditoria.getDataHoraCriacao()), () -> assertEquals(dataBase.plusMinutes(5), auditoria.getDataHoraAlteracao()));
        }

        @Test
        @Tag("model")
        void deve_atualizar_dados_de_alteracao() {
            auditoria.setAlteradoPor("Bia");
            auditoria.setDataHoraAlteracao(dataBase.plusMinutes(5));
            auditoria.setAlteradoPor("Carlos");
            auditoria.setDataHoraAlteracao(dataBase.plusDays(1));
            assertAll(() -> assertThat(auditoria.getAlteradoPor(), equalTo("Carlos")), () -> assertEquals(dataBase.plusDays(1), auditoria.getDataHoraAlteracao()));
        }

        @TestFactory
        @DisplayName("Todas as models devem herdar de Auditoria e aplicar suas validações")
        Stream<DynamicTest> a_auditoria_eh_herdada_por_todas_as_models() {
            return Stream.of(new Empresa(), new Endereco(), new Telefone()).flatMap(modelo -> Stream.of(herdaAuditoria(modelo), armazenaCamposDeTexto(modelo), armazenaDatasDeAuditoria(modelo), incluiCamposDeAuditoriaNoToString(modelo), rejeitaCriadoPorEmBranco(modelo), rejeitaAlteradoPorNulo(modelo), rejeitaDataHoraCriacaoNula(modelo), rejeitaAlteracaoAnteriorACriacao(modelo)));
        }

        private DynamicTest herdaAuditoria(Auditoria modelo) {
            return dynamicTest(modelo.getClass().getSimpleName() + " herda de Auditoria", () -> assertTrue(modelo instanceof Auditoria));
        }

        private DynamicTest armazenaCamposDeTexto(Auditoria modelo) {
            return dynamicTest(modelo.getClass().getSimpleName() + " armazena criadoPor e alteradoPor", () -> {
                modelo.setCriadoPor("Sistema");
                modelo.setAlteradoPor("Admin");
                assertAll(() -> assertEquals("Sistema", modelo.getCriadoPor()), () -> assertEquals("Admin", modelo.getAlteradoPor()));
            });
        }

        private DynamicTest armazenaDatasDeAuditoria(Auditoria modelo) {
            return dynamicTest(modelo.getClass().getSimpleName() + " armazena datas de auditoria", () -> {
                modelo.setDataHoraCriacao(dataBase);
                modelo.setDataHoraAlteracao(dataBase.plusDays(1));
                assertAll(() -> assertEquals(dataBase, modelo.getDataHoraCriacao()), () -> assertEquals(dataBase.plusDays(1), modelo.getDataHoraAlteracao()));
            });
        }

        private DynamicTest incluiCamposDeAuditoriaNoToString(Auditoria modelo) {
            return dynamicTest(modelo.getClass().getSimpleName() + " inclui campos de auditoria no toString", () -> {
                modelo.setCriadoPor("Sistema");
                modelo.setAlteradoPor("Admin");
                String texto = modelo.toString();
                assertAll(() -> assertThat(texto, containsString("criadoPor=Sistema")), () -> assertThat(texto, containsString("alteradoPor=Admin")));
            });
        }

        private DynamicTest rejeitaCriadoPorEmBranco(Auditoria modelo) {
            return dynamicTest(modelo.getClass().getSimpleName() + " rejeita criadoPor em branco", () -> assertThrowsExactly(IllegalArgumentException.class, () -> modelo.setCriadoPor(" ")));
        }

        private DynamicTest rejeitaAlteradoPorNulo(Auditoria modelo) {
            return dynamicTest(modelo.getClass().getSimpleName() + " rejeita alteradoPor nulo", () -> assertThrowsExactly(IllegalArgumentException.class, () -> modelo.setAlteradoPor(null)));
        }

        private DynamicTest rejeitaDataHoraCriacaoNula(Auditoria modelo) {
            return dynamicTest(modelo.getClass().getSimpleName() + " rejeita dataHoraCriacao nula", () -> assertThrowsExactly(IllegalArgumentException.class, () -> modelo.setDataHoraCriacao(null)));
        }

        private DynamicTest rejeitaAlteracaoAnteriorACriacao(Auditoria modelo) {
            return dynamicTest(modelo.getClass().getSimpleName() + " rejeita alteração anterior à criação", () -> {
                modelo.setDataHoraCriacao(dataBase);
                modelo.setDataHoraAlteracao(dataBase.plusDays(1));
                assertThrowsExactly(IllegalArgumentException.class, () -> modelo.setDataHoraAlteracao(dataBase.minusSeconds(1)));
            });
        }
    }

    @Nested
    @DisplayName("Validações de Auditoria")
    class ValidacoesAuditoria {
        @ParameterizedTest
        @NullAndEmptySource
        @ValueSource(strings = {" ", "  ", "\t", "\n", "\r"})
        void nao_deve_aceitar_criado_por_invalido(String valor) {
            verificarPreservacaoDeTexto("Ana", auditoria::setCriadoPor, auditoria::getCriadoPor, valor, criadoPorObrigatorio());
        }

        @ParameterizedTest
        @NullAndEmptySource
        @ValueSource(strings = {" ", "  ", "\t", "\n", "\r"})
        void nao_deve_aceitar_alterado_por_invalido(String valor) {
            verificarPreservacaoDeTexto("Bia", auditoria::setAlteradoPor, auditoria::getAlteradoPor, valor, alteradoPorObrigatorio());
        }

        @Test
        void nao_deve_aceitar_data_hora_criacao_nula() {
            auditoria.setDataHoraCriacao(dataBase);
            IllegalArgumentException erro = assertThrowsExactly(IllegalArgumentException.class, () -> auditoria.setDataHoraCriacao(null));
            assertAll(() -> assertEquals(dataHoraCriacaoObrigatoria(), erro.getMessage()), () -> assertEquals(dataBase, auditoria.getDataHoraCriacao()));
        }

        @Test
        void nao_deve_aceitar_data_hora_alteracao_nula() {
            auditoria.setDataHoraAlteracao(dataBase);
            IllegalArgumentException erro = assertThrowsExactly(IllegalArgumentException.class, () -> auditoria.setDataHoraAlteracao(null));
            assertAll(() -> assertEquals(dataHoraAlteracaoObrigatoria(), erro.getMessage()), () -> assertEquals(dataBase, auditoria.getDataHoraAlteracao()));
        }

        @Test
        void nao_deve_aceitar_alteracao_anterior_a_criacao_nem_por_um_nanossegundo() {
            auditoria.setDataHoraCriacao(dataBase);
            auditoria.setDataHoraAlteracao(dataBase.plusNanos(1));
            IllegalArgumentException erro = assertThrowsExactly(IllegalArgumentException.class, () -> auditoria.setDataHoraAlteracao(dataBase.minusNanos(1)));
            assertAll(() -> assertEquals(datasInvalidas(), erro.getMessage()), () -> assertEquals(dataBase.plusNanos(1), auditoria.getDataHoraAlteracao()));
        }

        @Test
        void nao_deve_aceitar_criacao_posterior_a_alteracao() {
            auditoria.setDataHoraAlteracao(dataBase);
            auditoria.setDataHoraCriacao(dataBase.minusSeconds(10));
            IllegalArgumentException erro = assertThrowsExactly(IllegalArgumentException.class, () -> auditoria.setDataHoraCriacao(dataBase.plusNanos(1)));
            assertAll(() -> assertEquals(datasInvalidas(), erro.getMessage()), () -> assertEquals(dataBase.minusSeconds(10), auditoria.getDataHoraCriacao()));
        }

        @RepeatedTest(3)
        void deve_aceitar_datas_iguais_ou_posteriores_em_qualquer_ordem() {
            Auditoria primeira = new Auditoria();
            primeira.setDataHoraCriacao(dataBase);
            primeira.setDataHoraAlteracao(dataBase);
            Auditoria segunda = new Auditoria();
            segunda.setDataHoraAlteracao(dataBase.plusYears(1));
            segunda.setDataHoraCriacao(dataBase);
            assertAll(() -> assertEquals(dataBase, primeira.getDataHoraAlteracao()), () -> assertEquals(dataBase, segunda.getDataHoraCriacao()));
        }
    }

    @Nested
    @DisplayName("Contrato de Igualdade e ToString")
    class ContratoIgualdadeEToString {
        @Test
        void deve_respeitar_contrato_de_igualdade() {
            Auditoria a = criarAuditoriaCompleta();
            Auditoria b = criarAuditoriaCompleta();
            Auditoria c = criarAuditoriaCompleta();
            assertAll(() -> assertTrue(a.equals(a)), () -> assertEquals(a, b), () -> assertEquals(b, a), () -> assertEquals(b, c), () -> assertEquals(a, c), () -> assertFalse(a.equals(null)), () -> assertFalse(a.equals(new Empresa())));
        }

        @Test
        void deve_possuir_hashcode_consistente_com_igualdade() {
            Auditoria a = criarAuditoriaCompleta();
            Auditoria b = criarAuditoriaCompleta();
            Auditoria c = criarAuditoriaCompleta();
            assertAll(() -> assertEquals(a.hashCode(), b.hashCode()), () -> assertEquals(b.hashCode(), c.hashCode()));
        }

        @Test
        void deve_diferenciar_por_criado_por() {
            assertDiferemPorAtributo(a -> a.setCriadoPor("Ana"), a -> a.setCriadoPor("Outro"));
        }

        @Test
        void deve_diferenciar_por_data_hora_criacao() {
            assertDiferemPorAtributo(a -> a.setDataHoraCriacao(dataBase), a -> a.setDataHoraCriacao(dataBase.minusHours(1)));
        }

        @Test
        void deve_diferenciar_por_alterado_por() {
            assertDiferemPorAtributo(a -> a.setAlteradoPor("Bia"), a -> a.setAlteradoPor("Outra"));
        }

        @Test
        void deve_diferenciar_por_data_hora_alteracao() {
            assertDiferemPorAtributo(a -> a.setDataHoraAlteracao(dataBase.plusHours(1)), a -> a.setDataHoraAlteracao(dataBase.plusHours(5)));
        }

        @Test
        void deve_formatar_to_string_com_todos_os_campos() {
            Auditoria registro = criarAuditoriaCompleta();
            String texto = registro.toString();
            assertAll(() -> assertThat(texto, containsString("Auditoria{")), () -> assertThat(texto, containsString("criadoPor=Ana")), () -> assertThat(texto, containsString("dataHoraCriacao=" + dataBase)), () -> assertThat(texto, containsString("alteradoPor=Bia")), () -> assertThat(texto, containsString("dataHoraAlteracao=" + dataBase.plusHours(2))));
        }
    }

    @Nested
    @DisplayName("Utilitários de Validação e Classes de Apoio")
    class UtilitariosEClassesDeApoio {
        @Test
        @EnabledOnOs({OS.LINUX, OS.WINDOWS, OS.MAC})
        void deve_interpretar_valores_nulos_com_objects() {
            assumeTrue(naoEstaNulo(dataBase));
            assertAll(() -> assertTrue(estaNulo(null)), () -> assertFalse(estaNulo("x")), () -> assertTrue(naoEstaNulo("x")), () -> assertFalse(naoEstaNulo(null)));
        }

        @Test
        @EnabledOnOs({OS.LINUX, OS.WINDOWS, OS.MAC})
        void deve_comparar_igualdades_com_objects() {
            assertAll(() -> assertTrue(saoIguais("a", "a")), () -> assertTrue(saoIguais(null, null)), () -> assertFalse(saoIguais("a", null)), () -> assertFalse(saoIguais("a", "b")));
        }

        @Test
        @EnabledOnOs({OS.LINUX, OS.WINDOWS, OS.MAC})
        void deve_comparar_maior_que_decimal() {
            assertAll(() -> assertTrue(ehMaiorQue(TEN, ONE)), () -> assertFalse(ehMaiorQue(ONE, ONE)), () -> assertFalse(ehMaiorQue(ONE, TEN)), () -> assertFalse(ehMaiorQue(null, ONE)), () -> assertFalse(ehMaiorQue(ONE, null)));
        }

        @Test
        @EnabledOnOs({OS.LINUX, OS.WINDOWS, OS.MAC})
        void deve_comparar_maior_ou_igual_que_decimal() {
            assertAll(() -> assertTrue(ehMaiorOuIgualQue(TEN, ONE)), () -> assertTrue(ehMaiorOuIgualQue(ONE, ONE)), () -> assertFalse(ehMaiorOuIgualQue(ZERO, ONE)), () -> assertFalse(ehMaiorOuIgualQue(null, ONE)), () -> assertFalse(ehMaiorOuIgualQue(ONE, null)));
        }

        @ParameterizedTest
        @CsvSource({"10,5", "2,1", "100,0", "1,-1"})
        void deve_aceitar_maior_que_inteiro(int maior, int menor) {
            assertDoesNotThrow(() -> validarMaiorQue(maior, menor, "erro"));
        }

        @ParameterizedTest
        @CsvSource({"10,5", "2,1", "100,0", "1,-1"})
        void deve_aceitar_maior_que_decimal(int maior, int menor) {
            assertDoesNotThrow(() -> validarMaiorQue(BigDecimal.valueOf(maior), BigDecimal.valueOf(menor), "erro"));
        }

        @ParameterizedTest
        @ValueSource(ints = {10, 2, 100, 1})
        void deve_aceitar_maior_ou_igual_decimal_quando_igual(int maior) {
            assertDoesNotThrow(() -> validarMaiorOuIgualQue(BigDecimal.valueOf(maior), BigDecimal.valueOf(maior), "erro"));
        }

        @ParameterizedTest
        @CsvSource({"10,5", "2,1", "100,0", "1,-1"})
        void deve_rejeitar_maior_que_inteiro_quando_menor(int maior, int menor) {
            assertThrowsExactly(IllegalArgumentException.class, () -> validarMaiorQue(menor, maior, "menor"));
        }

        @ParameterizedTest
        @CsvSource({"10,5", "2,1", "100,0", "1,-1"})
        void deve_rejeitar_maior_que_inteiro_quando_igual(int maior, int menor) {
            assertThrowsExactly(IllegalArgumentException.class, () -> validarMaiorQue(maior, maior, "igual"));
        }

        @ParameterizedTest
        @CsvSource({"10,5", "2,1", "100,0", "1,-1"})
        void deve_rejeitar_maior_que_decimal_quando_menor(int maior, int menor) {
            assertThrowsExactly(IllegalArgumentException.class, () -> validarMaiorQue(BigDecimal.valueOf(menor), BigDecimal.valueOf(maior), "decimal"));
        }

        @ParameterizedTest
        @CsvSource({"10,5", "2,1", "100,0", "1,-1"})
        void deve_rejeitar_maior_ou_igual_decimal_quando_menor(int maior, int menor) {
            assertThrowsExactly(IllegalArgumentException.class, () -> validarMaiorOuIgualQue(BigDecimal.valueOf(menor), BigDecimal.valueOf(maior), "decimal"));
        }

        @Test
        void deve_rejeitar_maior_que_decimal_quando_valor_nulo() {
            assertThrowsExactly(IllegalArgumentException.class, () -> validarMaiorQue(null, ZERO, "nulo"));
        }

        @Test
        void deve_rejeitar_maior_ou_igual_decimal_quando_valor_nulo() {
            assertThrowsExactly(IllegalArgumentException.class, () -> validarMaiorOuIgualQue(null, ZERO, "nulo"));
        }

        @Test
        void deve_rejeitar_maior_que_decimal_quando_limite_nulo() {
            assertThrowsExactly(IllegalArgumentException.class, () -> validarMaiorQue(TEN, null, "lim"));
        }

        @Test
        void deve_aceitar_igualdade_quando_valores_sao_iguais() {
            assertDoesNotThrow(() -> validarIguais("abc", "abc", "dif"));
            assertDoesNotThrow(() -> validarIguais(null, null, "dif"));
        }

        @Test
        void deve_rejeitar_igualdade_quando_valores_diferem() {
            assertThrowsExactly(IllegalArgumentException.class, () -> validarIguais("abc", "xyz", "dif"));
            assertThrowsExactly(IllegalArgumentException.class, () -> validarIguais("abc", null, "dif"));
        }

        @Test
        void deve_aceitar_nao_nulo_quando_valor_presente() {
            assertDoesNotThrow(() -> validarNaoNulo("ok", "nulo"));
        }

        @Test
        void deve_rejeitar_nao_nulo_quando_valor_nulo() {
            assertThrowsExactly(IllegalArgumentException.class, () -> validarNaoNulo(null, "nulo"));
        }

        @Test
        void deve_aceitar_texto_nao_vazio_quando_preenchido() {
            assertDoesNotThrow(() -> validarTextoNaoVazio("ok", "vazio"));
        }

        @Test
        void deve_rejeitar_texto_nao_vazio_quando_nulo_ou_vazio() {
            assertThrowsExactly(IllegalArgumentException.class, () -> validarTextoNaoVazio(null, "vazio"));
            assertThrowsExactly(IllegalArgumentException.class, () -> validarTextoNaoVazio("", "vazio"));
        }

        @Test
        void deve_aceitar_texto_nao_em_branco_quando_preenchido() {
            assertDoesNotThrow(() -> validarTextoNaoEmBranco("ok", "branco"));
        }

        @Test
        void deve_rejeitar_texto_nao_em_branco_quando_nulo_vazio_ou_branco() {
            assertThrowsExactly(IllegalArgumentException.class, () -> validarTextoNaoEmBranco(null, "branco"));
            assertThrowsExactly(IllegalArgumentException.class, () -> validarTextoNaoEmBranco("", "branco"));
            assertThrowsExactly(IllegalArgumentException.class, () -> validarTextoNaoEmBranco(" ", "branco"));
        }

        @Test
        void deve_aceitar_texto_obrigatorio_quando_preenchido() {
            assertDoesNotThrow(() -> validarTextoObrigatorio("ok", "obrig"));
        }

        @Test
        void deve_aceitar_colecao_nao_vazia_quando_preenchida() {
            assertDoesNotThrow(() -> validarColecaoNaoVazia(List.of("a"), "lista"));
        }

        @Test
        void deve_rejeitar_colecao_vazia_ou_nula() {
            assertThrowsExactly(IllegalArgumentException.class, () -> validarColecaoNaoVazia(null, "lista"));
            assertThrowsExactly(IllegalArgumentException.class, () -> validarColecaoNaoVazia(List.of(), "lista"));
        }

        @Test
        void deve_aceitar_elementos_nao_nulos_quando_validos() {
            assertDoesNotThrow(() -> validarElementosNaoNulos(List.of("a"), "elem"));
        }

        @Test
        void deve_rejeitar_elementos_nulos_na_colecao() {
            assertThrowsExactly(IllegalArgumentException.class, () -> validarElementosNaoNulos(null, "elem"));
            assertThrowsExactly(IllegalArgumentException.class, () -> validarElementosNaoNulos(Arrays.asList("a", null), "elem"));
        }

        @Test
        void deve_aceitar_formato_quando_valido() {
            assertDoesNotThrow(() -> validarFormato("12", "[0-9]{2}", "fmt"));
        }

        @Test
        void deve_rejeitar_formato_quando_invalido() {
            assertThrowsExactly(IllegalArgumentException.class, () -> validarFormato(null, "[0-9]{2}", "fmt"));
            assertThrowsExactly(IllegalArgumentException.class, () -> validarFormato("", "[0-9]{2}", "fmt"));
            assertThrowsExactly(IllegalArgumentException.class, () -> validarFormato(" ", "[0-9]{2}", "fmt"));
            assertThrowsExactly(IllegalArgumentException.class, () -> validarFormato("1a", "[0-9]{2}", "fmt"));
        }

        @Test
        void deve_aceitar_data_nao_futura_quando_valida() {
            LocalDate hoje = LocalDate.of(2025, 1, 10);
            assertDoesNotThrow(() -> validarDataNaoFutura(LocalDate.MIN, hoje, "data"));
            assertDoesNotThrow(() -> validarDataNaoFutura(hoje.minusDays(1), hoje, "data"));
            assertDoesNotThrow(() -> validarDataNaoFutura(hoje, hoje, "data"));
        }

        @Test
        void deve_rejeitar_data_futura() {
            LocalDate hoje = LocalDate.of(2025, 1, 10);
            assertThrowsExactly(IllegalArgumentException.class, () -> validarDataNaoFutura(hoje.plusDays(1), hoje, "data"));
            assertThrowsExactly(IllegalArgumentException.class, () -> validarDataNaoFutura(LocalDate.MAX, hoje, "data"));
        }

        @Test
        void deve_rejeitar_data_nao_futura_nula() {
            LocalDate hoje = LocalDate.of(2025, 1, 10);
            assertThrowsExactly(IllegalArgumentException.class, () -> validarDataNaoFutura(null, hoje, "data"));
        }

        @Test
        void deve_aceitar_datas_em_ordem_com_valor_nulo() {
            assertDoesNotThrow(() -> validarDatasEmOrdem(null, dataBase, "ordem"));
            assertDoesNotThrow(() -> validarDatasEmOrdem(dataBase, null, "ordem"));
        }

        @ParameterizedTest
        @NullSource
        @ValueSource(strings = {"", " ", "\t"})
        void deve_rejeitar_textos_invalidos_no_texto_obrigatorio(String valor) {
            IllegalArgumentException erro = assertThrowsExactly(IllegalArgumentException.class, () -> validarTextoObrigatorio(valor, "texto obrigatório"));
            assertEquals("texto obrigatório", erro.getMessage());
        }

        @ParameterizedTest
        @MethodSource("br.com.contmatic.prova.model.AuditoriaTest#classesUtilitariasEConstantes")
        void deve_manter_construtor_privado_nas_classes_de_apoio(Class<?> classe) throws Exception {
            assertTrue(Modifier.isPrivate(classe.getDeclaredConstructor().getModifiers()));
        }

        @Test
        void deve_proteger_arrays_de_pesos_contra_mutacao_externa() {
            assertTimeout(Duration.ofSeconds(1), () -> {
                int[] cpf1 = DocumentoConstants.cpfPesosPrimeiro();
                int[] cpf2 = DocumentoConstants.cpfPesosSegundo();
                int[] cnpj1 = DocumentoConstants.cnpjPesosPrimeiro();
                int[] cnpj2 = DocumentoConstants.cnpjPesosSegundo();
                assertNotSame(cpf1, DocumentoConstants.cpfPesosPrimeiro());
                assertArrayEquals(new int[] {10, 9, 8, 7, 6, 5, 4, 3, 2}, cpf1);
                assertArrayEquals(new int[] {11, 10, 9, 8, 7, 6, 5, 4, 3, 2}, cpf2);
                assertArrayEquals(new int[] {5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2}, cnpj1);
                assertArrayEquals(new int[] {6, 5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2}, cnpj2);
                Arrays.fill(cpf1, -1);
                assertArrayEquals(new int[] {10, 9, 8, 7, 6, 5, 4, 3, 2}, DocumentoConstants.cpfPesosPrimeiro());
            });
        }

        @ParameterizedTest
        @ValueSource(strings = {"52998224725", "00000000604", "11144477735", "39053344705"})
        void deve_aceitar_cpfs_validos(String cpf) {
            assertTrue(CpfUtil.ehCpfValido(cpf));
        }

        @ParameterizedTest
        @NullAndEmptySource
        @ValueSource(strings = {" ", "123", "1234567890", "529982247250", "00000000000", "11111111111", "99999999999", "52998224735", "52998224724", "5299822472X", "529.982.247-25", " 52998224725"})
        void deve_rejeitar_cpfs_invalidos(String cpf) {
            assertFalse(CpfUtil.ehCpfValido(cpf));
        }

        @ParameterizedTest
        @ValueSource(strings = {"11222333000181", "11.222.333/0001-81", "12ABC34501DE35", "12.ABC.345/01DE-35", "12.abc.345/01de-35", "00000000000604"})
        void deve_aceitar_cnpjs_validos_no_utilitario(String cnpj) {
            assertTrue(CnpjUtil.ehCnpjValido(cnpj));
        }

        @ParameterizedTest
        @NullAndEmptySource
        @ValueSource(strings = {" ", "123", "00000000000000", "00.000.000/0000-00", "11111111111111", "11.111.111/1111-11", "99999999999999", "11222333000180", "11222333000191", "12ABC34501DE45", "12ABC34501DE34", "12ABC34501DEA5", "11.222.333-0001/81", "11.222.333/0001-8!", "11222333000181 ", " 11222333000181"})
        void deve_rejeitar_cnpjs_invalidos_no_utilitario(String cnpj) {
            assertAll(() -> assertFalse(CnpjUtil.ehCnpjValido(cnpj)), () -> assertNull(CnpjUtil.normalizarCnpjValido(cnpj)));
        }

        @ParameterizedTest(name = "cnpj [{index}]: {0} -> esperado={1}")
        @CsvFileSource(resources = "/cnpjs-validade.csv", numLinesToSkip = 1)
        void deve_validar_cnpjs_do_arquivo(String cnpj, boolean valido) {
            assertEquals(valido, CnpjUtil.ehCnpjValido(cnpj));
        }

        @ParameterizedTest(name = "cpf [{index}]: {0} -> esperado={1}")
        @CsvFileSource(resources = "/cpfs-validade.csv", numLinesToSkip = 1)
        void deve_validar_cpfs_do_arquivo(String cpf, boolean valido) {
            assertEquals(valido, CpfUtil.ehCpfValido(cpf));
        }

        @ParameterizedTest(name = "capital social invalido [{index}]: {0}")
        @ArgumentsSource(ArgumentosDeCapitalInvalido.class)
        void deve_rejeitar_capital_social_com_provider(BigDecimal capital) {
            Empresa alvo = new Empresa();
            assertThrowsExactly(IllegalArgumentException.class, () -> alvo.setCapitalSocial(capital));
        }

        @RepeatedTest(3)
        void deve_injetar_informacoes_da_repeticao(RepetitionInfo info) {
            assertAll(() -> assertTrue(info.getCurrentRepetition() >= 1), () -> assertEquals(3, info.getTotalRepetitions()));
        }

        @Test
        @Tag("utilitarios")
        void deve_injetar_informacoes_do_teste(TestInfo info) {
            assertAll(() -> assertTrue(info.getTags().contains("utilitarios")), () -> assertTrue(info.getTestMethod().isPresent()));
        }

        @DisabledOnOs({OS.SOLARIS, OS.AIX, OS.OTHER})
        @Test
        void deve_executar_em_sistemas_operacionais_conhecidos() {
            assertTrue(naoEstaNulo(dataBase));
        }

        @EnabledIfSystemProperty(named = "os.name", matches = "(?i)(linux|windows|mac|solaris|aix).*")
        @Test
        void deve_executar_em_sistemas_operacionais_suportados() {
            assertTrue(naoEstaNulo(dataBase));
        }

        @Test
        void deve_normalizar_formato_de_cnpj_apenas_quando_padrao_valido() {
            assertAll(() -> assertNull(CnpjUtil.normalizarFormatoCnpj(null)), () -> assertNull(CnpjUtil.normalizarFormatoCnpj("123")), () -> assertEquals("12ABC34501DE35", CnpjUtil.normalizarFormatoCnpj("12.abc.345/01de-35")));
        }
    }

    static Stream<Class<?>> classesUtilitariasEConstantes() {
        return Stream.of(AuditoriaConstants.class, ComumConstants.class, DocumentoConstants.class, EmpresaConstants.class, EnderecoConstants.class, TelefoneConstants.class, ValidacaoConstants.class, CnpjUtil.class, CpfUtil.class, ValidacaoUtil.class);
    }

    static class ArgumentosDeCapitalInvalido implements ArgumentsProvider {
        @Override
        public Stream<? extends Arguments> provideArguments(ExtensionContext context) {
            return Stream.of(arguments(new BigDecimal("-1")), arguments(new BigDecimal("-0.01")), arguments(new BigDecimal("-1000.50")));
        }
    }
}
