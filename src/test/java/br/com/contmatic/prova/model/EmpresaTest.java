package br.com.contmatic.prova.model;

import static br.com.contmatic.prova.constants.EmpresaConstants.atividadeObrigatoria;
import static br.com.contmatic.prova.constants.EmpresaConstants.capitalSocialInvalido;
import static br.com.contmatic.prova.constants.EmpresaConstants.capitalSocialObrigatorio;
import static br.com.contmatic.prova.constants.EmpresaConstants.cnpjInvalido;
import static br.com.contmatic.prova.constants.EmpresaConstants.cnpjObrigatorio;
import static br.com.contmatic.prova.constants.EmpresaConstants.dataFundacaoFutura;
import static br.com.contmatic.prova.constants.EmpresaConstants.dataFundacaoObrigatoria;
import static br.com.contmatic.prova.constants.EmpresaConstants.enderecoObrigatorio;
import static br.com.contmatic.prova.constants.EmpresaConstants.razaoSocialObrigatoria;
import static br.com.contmatic.prova.constants.EmpresaConstants.situacaoObrigatoria;
import static br.com.contmatic.prova.constants.EmpresaConstants.telefoneNulo;
import static br.com.contmatic.prova.constants.EmpresaConstants.telefonesObrigatorios;
import static br.com.contmatic.prova.constants.EmpresaConstants.telefonesVazios;
import static java.math.BigDecimal.ZERO;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.empty;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.instanceOf;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.not;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertIterableEquals;
import static org.junit.jupiter.api.Assertions.assertLinesMatch;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertThrowsExactly;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assumptions.assumeFalse;
import static org.junit.jupiter.api.Assumptions.assumingThat;

import br.com.contmatic.prova.util.CpfUtil;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EmptySource;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Month;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Supplier;

@DisplayName("Empresa")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class EmpresaTest {
    private static LocalDate dataFundacaoExemplo;
    private static LocalDateTime dataAuditoria;
    private Empresa empresa;

    @BeforeAll
    static void iniciarTodos() {
        dataFundacaoExemplo = LocalDate.of(2020, 1, 1);
        dataAuditoria = LocalDateTime.of(2024, 5, 1, 9, 0);
    }

    @AfterAll
    static void finalizarTodos() {
        dataFundacaoExemplo = null;
        dataAuditoria = null;
    }

    @BeforeEach
    void criarEmpresa() {
        empresa = new Empresa();
    }

    @AfterEach
    void limparEmpresa() {
        empresa = null;
    }

    private Telefone criarTelefoneValido(String ddd, String numero) {
        Telefone telefone = new Telefone();
        telefone.setDdd(ddd);
        telefone.setNumero(numero);
        return telefone;
    }

    private Endereco criarEnderecoValido() {
        Endereco endereco = new Endereco();
        endereco.setLogradouro("Rua Central");
        endereco.setNumero("100");
        endereco.setCidade("Suzano");
        endereco.setEstado("SP");
        endereco.setCep("08600000");
        return endereco;
    }

    private <T> void verificarPreservacao(T valorAnterior, Consumer<T> acao, Supplier<T> leitor, T valorInvalido, String mensagemEsperada) {
        acao.accept(valorAnterior);
        IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> acao.accept(valorInvalido));
        assertAll(() -> assertEquals(mensagemEsperada, erro.getMessage()), () -> assertEquals(valorAnterior, leitor.get()));
    }

    @Nested
    @DisplayName("Cenários Válidos e Coleções")
    class CenariosValidosEColecoes {
        @Test
        @Order(1)
        @Tag("model")
        @Timeout(2)
        void deve_ser_instancia_de_auditoria() {
            assertThat(empresa, instanceOf(Auditoria.class));
        }

        @Test
        void deve_armazenar_cnpj_normalizado() {
            empresa.setCnpj("11.222.333/0001-81");
            assertEquals("11222333000181", empresa.getCnpj());
        }

        @Test
        void deve_armazenar_razao_social() {
            empresa.setRazaoSocial("Padaria Pão Bom");
            assertThat(empresa.getRazaoSocial(), is("Padaria Pão Bom"));
        }

        @Test
        void deve_armazenar_capital_social() {
            empresa.setCapitalSocial(new BigDecimal("5000.00"));
            assertEquals(new BigDecimal("5000.00"), empresa.getCapitalSocial());
        }

        @Test
        void deve_armazenar_data_fundacao() {
            empresa.setDataFundacao(dataFundacaoExemplo);
            assertEquals(dataFundacaoExemplo, empresa.getDataFundacao());
        }

        @Test
        void deve_armazenar_situacao_ativa() {
            empresa.setAtiva(true);
            assertEquals(Boolean.TRUE, empresa.getAtiva());
        }

        @Test
        void deve_armazenar_telefones() {
            Telefone telefone = criarTelefoneValido("11", "999999999");
            empresa.setTelefones(List.of(telefone));
            assertIterableEquals(List.of(telefone), empresa.getTelefones());
        }

        @Test
        void deve_armazenar_endereco_como_referencia() {
            Endereco endereco = criarEnderecoValido();
            empresa.setEndereco(endereco);
            assertSame(endereco, empresa.getEndereco());
        }

        @Test
        void deve_armazenar_auditoria_herdada() {
            empresa.setCriadoPor("Ana");
            empresa.setDataHoraCriacao(dataAuditoria);
            empresa.setAlteradoPor("Bia");
            empresa.setDataHoraAlteracao(dataAuditoria.plusHours(1));
            assertAll(() -> assertEquals("Ana", empresa.getCriadoPor()), () -> assertEquals(dataAuditoria, empresa.getDataHoraCriacao()), () -> assertEquals("Bia", empresa.getAlteradoPor()), () -> assertEquals(dataAuditoria.plusHours(1), empresa.getDataHoraAlteracao()));
        }

        @Test
        void deve_aceitar_empresa_inativa() {
            empresa.setAtiva(false);
            assertEquals(Boolean.FALSE, empresa.getAtiva());
        }

        @Test
        void deve_aceitar_multiplos_telefones() {
            Telefone fixo = criarTelefoneValido("11", "47471234");
            Telefone celular = criarTelefoneValido("11", "98888-7777");
            empresa.setTelefones(List.of(fixo, celular));
            assertIterableEquals(List.of(fixo, celular), empresa.getTelefones());
        }

        @Test
        void deve_substituir_lista_de_telefones() {
            Telefone fixo = criarTelefoneValido("11", "47471234");
            Telefone celular = criarTelefoneValido("11", "98888-7777");
            empresa.setTelefones(List.of(fixo, celular));
            empresa.setTelefones(List.of(celular));
            assertIterableEquals(List.of(celular), empresa.getTelefones());
        }

        @Test
        void deve_iniciar_sem_atividades() {
            assertThat(empresa.getAtividades(), is(empty()));
        }

        @Test
        void deve_adicionar_atividade() {
            assertTrue(empresa.adicionarAtividade("Comércio"));
            assertThat(empresa.getAtividades(), hasItem("Comércio"));
        }

        @Test
        void deve_rejeitar_atividade_duplicada_retornando_false() {
            empresa.adicionarAtividade("Comércio");
            assertFalse(empresa.adicionarAtividade("Comércio"));
        }

        @Test
        void deve_adicionar_multiplas_atividades() {
            empresa.adicionarAtividade("Comércio");
            empresa.adicionarAtividade("Serviços");
            assertThat(empresa.getAtividades(), hasSize(2));
        }

        @Test
        void deve_expor_visao_imutavel_das_atividades() {
            assertThrows(UnsupportedOperationException.class, () -> empresa.getAtividades().add("Indústria"));
        }

        @Test
        void deve_remover_atividade_existente_retornando_true() {
            empresa.adicionarAtividade("Comércio");
            assertTrue(empresa.removerAtividade("Comércio"));
        }

        @Test
        void deve_remover_atividade_inexistente_retornando_false() {
            assertFalse(empresa.removerAtividade("Inexistente"));
        }

        @Test
        void deve_esvaziar_colecao_ao_remover_todas_as_atividades() {
            empresa.adicionarAtividade("Comércio");
            empresa.removerAtividade("Comércio");
            assertThat(empresa.getAtividades(), is(empty()));
        }

        @Test
        void deve_nao_expor_setter_de_atividades() {
            assertThrowsExactly(NoSuchMethodException.class, () -> Empresa.class.getMethod("setAtividades", Set.class));
        }

        @Test
        void deve_retornar_atividades_como_conjunto() {
            empresa.adicionarAtividade("Comércio");
            assertEquals(Set.of("Comércio"), empresa.getAtividades());
        }

        @Test
        void deve_fazer_copia_defensiva_da_lista_de_telefones_na_entrada() {
            Telefone telefone = criarTelefoneValido("11", "999999999");
            List<Telefone> original = new ArrayList<>(List.of(telefone));
            empresa.setTelefones(original);
            original.clear();
            assertIterableEquals(List.of(telefone), empresa.getTelefones());
        }

        @Test
        void deve_retornar_lista_imutavel_de_telefones() {
            Telefone telefone = criarTelefoneValido("11", "999999999");
            empresa.setTelefones(List.of(telefone));
            assertThrows(UnsupportedOperationException.class, () -> empresa.getTelefones().clear());
        }

        @ParameterizedTest
        @ValueSource(strings = {"0", "0.00", "0.01", "1000000.99"})
        void deve_aceitar_capital_social_maior_ou_igual_a_zero(String valor) {
            BigDecimal capital = new BigDecimal(valor);
            empresa.setCapitalSocial(capital);
            assertEquals(capital, empresa.getCapitalSocial());
        }

        @ParameterizedTest
        @ValueSource(strings = {"11222333000181", "11.222.333/0001-81", "12ABC34501DE35", "12abc34501de35", "12.abc.345/01de-35", "00000000000604"})
        void deve_normalizar_cnpjs_validos(String cnpj) {
            empresa.setCnpj(cnpj);
            assertEquals(cnpj.replace(".", "").replace("/", "").replace("-", "").toUpperCase(), empresa.getCnpj());
        }

        @ParameterizedTest
        @EnumSource(value = Month.class, names = {"DECEMBER", "JANUARY", "FEBRUARY"})
        void deve_aceitar_data_fundacao_nos_meses_de_verao(Month mes) {
            LocalDate data = LocalDate.of(2020, mes, 15);
            assumeFalse(data.isAfter(LocalDate.now()));
            empresa.setDataFundacao(data);
            assertEquals(data, empresa.getDataFundacao());
        }

        @ParameterizedTest
        @EnumSource(value = Month.class, mode = EnumSource.Mode.EXCLUDE, names = {"FEBRUARY"})
        void deve_aceitar_data_fundacao_em_meses_que_nao_sejam_fevereiro(Month mes) {
            LocalDate data = LocalDate.of(2021, mes, 28);
            assumeFalse(data.isAfter(LocalDate.now()));
            empresa.setDataFundacao(data);
            assertEquals(data, empresa.getDataFundacao());
        }

        @ParameterizedTest(name = "\"{0}\" -> ativa={1}")
        @CsvSource(value = {"'Padaria, Pão Bom';true", "'Construtora, Silva';false"}, delimiter = ';')
        void deve_aceitar_razao_social_com_virgula_entre_aspas(String razao, boolean ativa) {
            empresa.setRazaoSocial(razao);
            empresa.setAtiva(ativa);
            assertAll(() -> assertEquals(razao, empresa.getRazaoSocial()), () -> assertEquals(ativa, empresa.getAtiva()));
        }

        @ParameterizedTest
        @EnumSource(Month.class)
        void deve_aceitar_data_fundacao_passada_em_qualquer_mes(Month mes) {
            LocalDate dataPassada = LocalDate.of(2020, mes, 15);
            assumeFalse(dataPassada.isAfter(LocalDate.now()));
            empresa.setDataFundacao(dataPassada);
            assertEquals(dataPassada, empresa.getDataFundacao());
        }

        @Test
        void deve_aceitar_data_fundacao_distante_no_passado() {
            LocalDate antiga = LocalDate.of(1900, 1, 1);
            empresa.setDataFundacao(antiga);
            assertEquals(antiga, empresa.getDataFundacao());
        }

        @Test
        void deve_aceitar_data_fundacao_ontem() {
            LocalDate ontem = LocalDate.now().minusDays(1);
            empresa.setDataFundacao(ontem);
            assertEquals(ontem, empresa.getDataFundacao());
        }

        @Test
        void deve_aceitar_data_fundacao_hoje() {
            LocalDate hoje = LocalDate.now();
            empresa.setDataFundacao(hoje);
            assertEquals(hoje, empresa.getDataFundacao());
        }
    }

    @Nested
    @DisplayName("Cenários Inválidos de Empresa")
    class CenariosInvalidosEmpresa {
        @ParameterizedTest
        @NullAndEmptySource
        @ValueSource(strings = {" ", "  ", "\t", "\n"})
        void deve_preservar_razao_social_anterior_quando_invalida(String valor) {
            verificarPreservacao("Padaria Original", empresa::setRazaoSocial, empresa::getRazaoSocial, valor, razaoSocialObrigatoria());
        }

        @ParameterizedTest
        @NullAndEmptySource
        @ValueSource(strings = {" ", "  ", "\t", "\n"})
        void deve_preservar_cnpj_anterior_quando_vazio(String valor) {
            verificarPreservacao("11222333000181", empresa::setCnpj, empresa::getCnpj, valor, cnpjObrigatorio());
        }

        @ParameterizedTest
        @ValueSource(strings = {"123", "1122233300018", "112223330001810", "11.222.333000181", "11.222.333-0001/81", "11222333/0001-81", " 11222333000181", "11222333000181 ", "11222333000180", "11222333000191", "12ABC34501DE34", "12ABC34501DEA5", "11.222.333/0001-8!", "00000000000000", "11111111111111", "99999999999999"})
        void deve_preservar_cnpj_anterior_quando_invalido(String valor) {
            verificarPreservacao("11222333000181", empresa::setCnpj, empresa::getCnpj, valor, cnpjInvalido());
        }

        @ParameterizedTest
        @ValueSource(strings = {"-0.01", "-1", "-1000.50"})
        void deve_preservar_capital_social_anterior_quando_negativo(String valorNegativo) {
            verificarPreservacao(new BigDecimal("10.00"), empresa::setCapitalSocial, empresa::getCapitalSocial, new BigDecimal(valorNegativo), capitalSocialInvalido());
        }

        @Test
        void deve_preservar_capital_social_anterior_quando_nulo() {
            verificarPreservacao(ZERO, empresa::setCapitalSocial, empresa::getCapitalSocial, null, capitalSocialObrigatorio());
        }

        @Test
        void deve_preservar_data_fundacao_anterior_quando_nula() {
            verificarPreservacao(dataFundacaoExemplo, empresa::setDataFundacao, empresa::getDataFundacao, null, dataFundacaoObrigatoria());
        }

        @Test
        void deve_preservar_data_fundacao_anterior_quando_amanha() {
            verificarPreservacao(dataFundacaoExemplo, empresa::setDataFundacao, empresa::getDataFundacao, LocalDate.now().plusDays(1), dataFundacaoFutura());
        }

        @Test
        void deve_preservar_data_fundacao_anterior_quando_distante_no_futuro() {
            verificarPreservacao(dataFundacaoExemplo, empresa::setDataFundacao, empresa::getDataFundacao, LocalDate.now().plusYears(10), dataFundacaoFutura());
        }

        @Test
        void deve_preservar_situacao_anterior_quando_nula() {
            verificarPreservacao(Boolean.TRUE, empresa::setAtiva, empresa::getAtiva, null, situacaoObrigatoria());
        }

        @Test
        void deve_preservar_endereco_anterior_quando_nulo() {
            Endereco endereco = criarEnderecoValido();
            empresa.setEndereco(endereco);
            verificarPreservacao(endereco, empresa::setEndereco, empresa::getEndereco, null, enderecoObrigatorio());
        }

        @ParameterizedTest
        @NullSource
        void deve_preservar_telefones_anteriores_quando_lista_nula(List<Telefone> lista) {
            Telefone telefone = criarTelefoneValido("11", "999999999");
            verificarPreservacao(List.of(telefone), empresa::setTelefones, empresa::getTelefones, lista, telefonesObrigatorios());
        }

        @ParameterizedTest
        @EmptySource
        void deve_preservar_telefones_anteriores_quando_lista_vazia(List<Telefone> lista) {
            Telefone telefone = criarTelefoneValido("11", "999999999");
            verificarPreservacao(List.of(telefone), empresa::setTelefones, empresa::getTelefones, lista, telefonesVazios());
        }

        @Test
        void deve_preservar_telefones_anteriores_quando_nulo_no_inicio() {
            Telefone telefone = criarTelefoneValido("11", "999999999");
            verificarPreservacao(List.of(telefone), empresa::setTelefones, empresa::getTelefones, Arrays.asList(null, telefone), telefoneNulo());
        }

        @Test
        void deve_preservar_telefones_anteriores_quando_nulo_no_fim() {
            Telefone telefone = criarTelefoneValido("11", "999999999");
            verificarPreservacao(List.of(telefone), empresa::setTelefones, empresa::getTelefones, Arrays.asList(telefone, null), telefoneNulo());
        }

        @Test
        void deve_preservar_telefones_anteriores_quando_todos_nulos() {
            Telefone telefone = criarTelefoneValido("11", "999999999");
            verificarPreservacao(List.of(telefone), empresa::setTelefones, empresa::getTelefones, Arrays.asList(null, null), telefoneNulo());
        }

        @ParameterizedTest
        @NullAndEmptySource
        @ValueSource(strings = {" ", "\t", "\n"})
        void deve_preservar_atividades_anteriores_quando_invalida_ao_adicionar(String valor) {
            empresa.adicionarAtividade("Comércio");
            IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> empresa.adicionarAtividade(valor));
            assertAll(() -> assertEquals(atividadeObrigatoria(), erro.getMessage()), () -> assertEquals(Set.of("Comércio"), empresa.getAtividades()));
        }

        @ParameterizedTest
        @NullAndEmptySource
        @ValueSource(strings = {" ", "\t", "\n"})
        void deve_preservar_atividades_anteriores_quando_invalida_ao_remover(String valor) {
            empresa.adicionarAtividade("Comércio");
            IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> empresa.removerAtividade(valor));
            assertAll(() -> assertEquals(atividadeObrigatoria(), erro.getMessage()), () -> assertEquals(Set.of("Comércio"), empresa.getAtividades()));
        }
    }

    @Nested
    @DisplayName("Igualdade e ToString")
    class IgualdadeEToString {
        @Test
        void deve_igualar_empresas_com_mesmo_cnpj_normalizado() {
            Empresa a = new Empresa();
            a.setCnpj("12.ABC.345/01DE-35");
            a.setRazaoSocial("Original");
            a.setCapitalSocial(new BigDecimal("100.00"));
            a.setDataFundacao(dataFundacaoExemplo);
            a.setAtiva(true);
            a.setTelefones(List.of(criarTelefoneValido("11", "12345678")));
            a.adicionarAtividade("Comércio");
            a.setEndereco(criarEnderecoValido());
            a.setCriadoPor("Ana");
            Empresa b = new Empresa();
            b.setCnpj("12abc34501de35");
            b.setRazaoSocial("Diferente");
            b.setCapitalSocial(ZERO);
            b.setAtiva(false);
            b.adicionarAtividade("Serviços");
            b.setCriadoPor("Bia");
            Empresa c = new Empresa();
            c.setCnpj("12.abc.345/01de-35");
            assertAll(() -> assertTrue(a.equals(a)), () -> assertEquals(a, b), () -> assertEquals(b, a), () -> assertEquals(b, c), () -> assertEquals(a, c), () -> assertEquals(a.hashCode(), b.hashCode()), () -> assertEquals(b.hashCode(), c.hashCode()), () -> assertFalse(a.equals(null)), () -> assertNotEquals(a, new Telefone()));
        }

        @Test
        void deve_nao_igualar_empresas_sem_cnpj() {
            Empresa semCnpjA = new Empresa();
            Empresa semCnpjB = new Empresa();
            Empresa numerica = new Empresa();
            numerica.setCnpj("11222333000181");
            numerica.setRazaoSocial("Mesma Razão");
            assertAll(() -> assertTrue(semCnpjA.equals(semCnpjA)), () -> assertEquals(0, semCnpjA.hashCode()), () -> assertNotEquals(semCnpjA, semCnpjB), () -> assertNotEquals(semCnpjA, numerica), () -> assertNotEquals(numerica, semCnpjA));
        }

        @Test
        void deve_nao_igualar_empresas_com_cnpj_diferente() {
            Empresa numerica = new Empresa();
            numerica.setCnpj("11222333000181");
            numerica.setRazaoSocial("Mesma Razão");
            Empresa alfanumerica = new Empresa();
            alfanumerica.setCnpj("12ABC34501DE35");
            alfanumerica.setRazaoSocial("Mesma Razão");
            assertThat(numerica, is(not(alfanumerica)));
        }

        @Test
        void deve_gerar_to_string_completo_da_empresa() {
            assertTimeoutPreemptively(Duration.ofSeconds(1), () -> {
                empresa.setCnpj("11222333000181");
                empresa.setRazaoSocial("Padaria");
                empresa.setCapitalSocial(new BigDecimal("100.00"));
                empresa.setDataFundacao(dataFundacaoExemplo);
                empresa.setAtiva(true);
                empresa.setTelefones(List.of(criarTelefoneValido("11", "12345678")));
                empresa.adicionarAtividade("Comércio");
                empresa.setEndereco(criarEnderecoValido());
                empresa.setCriadoPor("Ana");
                empresa.setDataHoraCriacao(dataAuditoria);
                empresa.setAlteradoPor("Bia");
                empresa.setDataHoraAlteracao(dataAuditoria.plusHours(1));
                String texto = empresa.toString();
                assertNotNull(texto);
                assumingThat(!texto.isEmpty(), () -> assertLinesMatch(List.of("Empresa\\{.*cnpj=11222333000181.*\\}"), List.of(texto)));
                assertAll(() -> assertThat(texto, containsString("razaoSocial=Padaria")), () -> assertThat(texto, containsString("capitalSocial=100.00")), () -> assertThat(texto, containsString("dataFundacao=" + dataFundacaoExemplo)), () -> assertThat(texto, containsString("ativa=true")), () -> assertThat(texto, containsString("atividades=[Comércio]")), () -> assertThat(texto, containsString("criadoPor=Ana")), () -> assertThat(texto, containsString("alteradoPor=Bia")));
            });
        }
    }

    @Disabled("CPF com pontuação ainda não é aceito pelo validador")
    @Test
    @Order(99)
    void deve_aceitar_cpf_com_pontuacao_quando_suportado() {
        assertTrue(CpfUtil.ehCpfValido("529.982.247-25"));
    }
}
