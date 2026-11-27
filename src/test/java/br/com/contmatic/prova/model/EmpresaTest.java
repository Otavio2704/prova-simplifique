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

    @Nested
    @DisplayName("Cenários Válidos e Coleções")
    class CenariosValidosEColecoes {
        @Test
        @Order(1)
        @Tag("model")
        @Timeout(2)
        void deve_armazenar_todos_os_atributos_e_auditoria_herdada() {
            Telefone telefone = criarTelefoneValido("11", "999999999");
            Endereco endereco = criarEnderecoValido();
            empresa.setCnpj("11.222.333/0001-81");
            empresa.setRazaoSocial("Padaria Pão Bom");
            empresa.setCapitalSocial(new BigDecimal("5000.00"));
            empresa.setDataFundacao(dataFundacaoExemplo);
            empresa.setAtiva(true);
            empresa.setTelefones(List.of(telefone));
            empresa.adicionarAtividade("Comércio");
            empresa.setEndereco(endereco);
            empresa.setCriadoPor("Ana");
            empresa.setDataHoraCriacao(dataAuditoria);
            empresa.setAlteradoPor("Bia");
            empresa.setDataHoraAlteracao(dataAuditoria.plusHours(1));
            assertAll(() -> assertThat(empresa, instanceOf(Auditoria.class)), () -> assertEquals("11222333000181", empresa.getCnpj()), () -> assertThat(empresa.getRazaoSocial(), is("Padaria Pão Bom")), () -> assertEquals(new BigDecimal("5000.00"), empresa.getCapitalSocial()), () -> assertEquals(dataFundacaoExemplo, empresa.getDataFundacao()), () -> assertEquals(Boolean.TRUE, empresa.getAtiva()), () -> assertIterableEquals(List.of(telefone), empresa.getTelefones()), () -> assertThat(empresa.getAtividades(), hasItem("Comércio")), () -> assertSame(endereco, empresa.getEndereco()), () -> assertEquals("Ana", empresa.getCriadoPor()), () -> assertEquals("Bia", empresa.getAlteradoPor()));
        }

        @Test
        @Order(2)
        void deve_aceitar_empresa_inativa_e_multiplos_telefones_e_substituicao_de_lista() {
            Telefone fixo = criarTelefoneValido("11", "47471234");
            Telefone celular = criarTelefoneValido("11", "98888-7777");
            empresa.setAtiva(false);
            empresa.setTelefones(List.of(fixo, celular));
            assertAll(() -> assertEquals(Boolean.FALSE, empresa.getAtiva()), () -> assertIterableEquals(List.of(fixo, celular), empresa.getTelefones()));
            empresa.setTelefones(List.of(celular));
            assertIterableEquals(List.of(celular), empresa.getTelefones());
        }

        @Test
        @Order(3)
        void deve_gerenciar_atividades_sem_setter_e_proteger_copias() {
            assertThat(empresa.getAtividades(), is(empty()));
            assertTrue(empresa.adicionarAtividade("Comércio"));
            assertFalse(empresa.adicionarAtividade("Comércio"));
            assertTrue(empresa.adicionarAtividade("Serviços"));
            assertThat(empresa.getAtividades(), hasSize(2));
            assertThrows(UnsupportedOperationException.class, () -> empresa.getAtividades().add("Indústria"));
            assertTrue(empresa.removerAtividade("Serviços"));
            assertFalse(empresa.removerAtividade("Inexistente"));
            assertTrue(empresa.removerAtividade("Comércio"));
            assertThat(empresa.getAtividades(), is(empty()));
            assertTrue(empresa.adicionarAtividade("Comércio"));
            assertEquals(Set.of("Comércio"), empresa.getAtividades());
            assertThrowsExactly(NoSuchMethodException.class, () -> Empresa.class.getMethod("setAtividades", Set.class));
        }

        @Test
        @Order(4)
        void deve_fazer_copia_defensiva_na_entrada_e_imutavel_na_saida_dos_telefones() {
            Telefone telefone = criarTelefoneValido("11", "999999999");
            List<Telefone> original = new ArrayList<>(List.of(telefone));
            empresa.setTelefones(original);
            original.clear();
            assertIterableEquals(List.of(telefone), empresa.getTelefones());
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
        void deve_aceitar_e_normalizar_cnpjs_validos(String cnpj) {
            empresa.setCnpj(cnpj);
            assertEquals(cnpj.replace(".", "").replace("/", "").replace("-", "").toUpperCase(), empresa.getCnpj());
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
        void deve_aceitar_data_fundacao_no_passado_distante_ontem_e_hoje() {
            LocalDate antiga = LocalDate.of(1900, 1, 1);
            LocalDate ontem = LocalDate.now().minusDays(1);
            LocalDate hoje = LocalDate.now();
            empresa.setDataFundacao(antiga);
            assertEquals(antiga, empresa.getDataFundacao());
            empresa.setDataFundacao(ontem);
            assertEquals(ontem, empresa.getDataFundacao());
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
        void nao_deve_aceitar_razao_social_invalida(String valor) {
            empresa.setRazaoSocial("Padaria Original");
            IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> empresa.setRazaoSocial(valor));
            assertAll(() -> assertEquals(razaoSocialObrigatoria(), erro.getMessage()), () -> assertEquals("Padaria Original", empresa.getRazaoSocial()));
        }

        @ParameterizedTest
        @NullAndEmptySource
        @ValueSource(strings = {" ", "  ", "\t", "\n"})
        void nao_deve_aceitar_cnpj_vazio(String valor) {
            empresa.setCnpj("11222333000181");
            IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> empresa.setCnpj(valor));
            assertAll(() -> assertEquals(cnpjObrigatorio(), erro.getMessage()), () -> assertEquals("11222333000181", empresa.getCnpj()));
        }

        @ParameterizedTest
        @ValueSource(strings = {"123", "1122233300018", "112223330001810", "11.222.333000181", "11.222.333-0001/81", "11222333/0001-81", " 11222333000181", "11222333000181 ", "11222333000180", "11222333000191", "12ABC34501DE34", "12ABC34501DEA5", "11.222.333/0001-8!", "00000000000000", "11111111111111", "99999999999999"})
        void nao_deve_aceitar_cnpj_invalido(String valor) {
            empresa.setCnpj("11222333000181");
            IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> empresa.setCnpj(valor));
            assertAll(() -> assertEquals(cnpjInvalido(), erro.getMessage()), () -> assertEquals("11222333000181", empresa.getCnpj()));
        }

        @ParameterizedTest
        @ValueSource(strings = {"-0.01", "-1", "-1000.50"})
        void nao_deve_aceitar_capital_social_negativo(String valorNegativo) {
            empresa.setCapitalSocial(new BigDecimal("10.00"));
            IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> empresa.setCapitalSocial(new BigDecimal(valorNegativo)));
            assertAll(() -> assertEquals(capitalSocialInvalido(), erro.getMessage()), () -> assertEquals(new BigDecimal("10.00"), empresa.getCapitalSocial()));
        }

        @Test
        void nao_deve_aceitar_capital_social_nulo() {
            empresa.setCapitalSocial(ZERO);
            IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> empresa.setCapitalSocial(null));
            assertAll(() -> assertEquals(capitalSocialObrigatorio(), erro.getMessage()), () -> assertEquals(ZERO, empresa.getCapitalSocial()));
        }

        @Test
        void nao_deve_aceitar_data_fundacao_nula_ou_futura() {
            empresa.setDataFundacao(dataFundacaoExemplo);
            IllegalArgumentException erroNula = assertThrows(IllegalArgumentException.class, () -> empresa.setDataFundacao(null));
            IllegalArgumentException erroAmanha = assertThrows(IllegalArgumentException.class, () -> empresa.setDataFundacao(LocalDate.now().plusDays(1)));
            IllegalArgumentException erroFuturoDistante = assertThrows(IllegalArgumentException.class, () -> empresa.setDataFundacao(LocalDate.now().plusYears(10)));
            assertAll(() -> assertEquals(dataFundacaoObrigatoria(), erroNula.getMessage()), () -> assertEquals(dataFundacaoFutura(), erroAmanha.getMessage()), () -> assertEquals(dataFundacaoFutura(), erroFuturoDistante.getMessage()), () -> assertEquals(dataFundacaoExemplo, empresa.getDataFundacao()));
        }

        @Test
        void nao_deve_aceitar_situacao_ou_endereco_nulo() {
            Endereco endereco = criarEnderecoValido();
            empresa.setAtiva(true);
            empresa.setEndereco(endereco);
            IllegalArgumentException erroAtiva = assertThrows(IllegalArgumentException.class, () -> empresa.setAtiva(null));
            IllegalArgumentException erroEndereco = assertThrows(IllegalArgumentException.class, () -> empresa.setEndereco(null));
            assertAll(() -> assertEquals(situacaoObrigatoria(), erroAtiva.getMessage()), () -> assertEquals(enderecoObrigatorio(), erroEndereco.getMessage()), () -> assertEquals(Boolean.TRUE, empresa.getAtiva()), () -> assertSame(endereco, empresa.getEndereco()));
        }

        @ParameterizedTest
        @NullSource
        void nao_deve_aceitar_lista_telefones_nula(List<Telefone> lista) {
            Telefone telefone = criarTelefoneValido("11", "999999999");
            empresa.setTelefones(List.of(telefone));
            IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> empresa.setTelefones(lista));
            assertAll(() -> assertEquals(telefonesObrigatorios(), erro.getMessage()), () -> assertIterableEquals(List.of(telefone), empresa.getTelefones()));
        }

        @ParameterizedTest
        @EmptySource
        void nao_deve_aceitar_lista_telefones_vazia(List<Telefone> lista) {
            Telefone telefone = criarTelefoneValido("11", "999999999");
            empresa.setTelefones(List.of(telefone));
            IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> empresa.setTelefones(lista));
            assertAll(() -> assertEquals(telefonesVazios(), erro.getMessage()), () -> assertIterableEquals(List.of(telefone), empresa.getTelefones()));
        }

        @Test
        void nao_deve_aceitar_elemento_nulo_na_lista_de_telefones() {
            Telefone telefone = criarTelefoneValido("11", "999999999");
            empresa.setTelefones(List.of(telefone));
            List<Telefone> nuloNoInicio = Arrays.asList(null, telefone);
            List<Telefone> comNulo = Arrays.asList(telefone, null);
            List<Telefone> todosNulos = Arrays.asList(null, null);
            IllegalArgumentException erroInicio = assertThrows(IllegalArgumentException.class, () -> empresa.setTelefones(nuloNoInicio));
            IllegalArgumentException erroMisto = assertThrows(IllegalArgumentException.class, () -> empresa.setTelefones(comNulo));
            IllegalArgumentException erroTodos = assertThrows(IllegalArgumentException.class, () -> empresa.setTelefones(todosNulos));
            assertAll(() -> assertEquals(telefoneNulo(), erroInicio.getMessage()), () -> assertEquals(telefoneNulo(), erroMisto.getMessage()), () -> assertEquals(telefoneNulo(), erroTodos.getMessage()), () -> assertIterableEquals(List.of(telefone), empresa.getTelefones()));
        }

        @ParameterizedTest
        @NullAndEmptySource
        @ValueSource(strings = {" ", "\t", "\n"})
        void nao_deve_aceitar_atividade_invalida_ao_adicionar_ou_remover(String valor) {
            empresa.adicionarAtividade("Comércio");
            IllegalArgumentException erroAdd = assertThrows(IllegalArgumentException.class, () -> empresa.adicionarAtividade(valor));
            IllegalArgumentException erroRem = assertThrows(IllegalArgumentException.class, () -> empresa.removerAtividade(valor));
            assertAll(() -> assertEquals(atividadeObrigatoria(), erroAdd.getMessage()), () -> assertEquals(atividadeObrigatoria(), erroRem.getMessage()), () -> assertEquals(Set.of("Comércio"), empresa.getAtividades()));
        }
    }

    @Nested
    @DisplayName("Igualdade e ToString")
    class IgualdadeEToString {
        @Test
        void deve_igualar_empresas_com_mesmo_cnpj_normalizado_e_ignorar_demais_campos() {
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
        void nao_deve_igualar_empresas_sem_cnpj_ou_com_cnpj_diferente() {
            Empresa semCnpjA = new Empresa();
            Empresa semCnpjB = new Empresa();
            Empresa numerica = new Empresa();
            numerica.setCnpj("11222333000181");
            numerica.setRazaoSocial("Mesma Razão");
            Empresa alfanumerica = new Empresa();
            alfanumerica.setCnpj("12ABC34501DE35");
            alfanumerica.setRazaoSocial("Mesma Razão");
            assertAll(() -> assertTrue(semCnpjA.equals(semCnpjA)), () -> assertEquals(0, semCnpjA.hashCode()), () -> assertNotEquals(semCnpjA, semCnpjB), () -> assertNotEquals(semCnpjA, numerica), () -> assertNotEquals(numerica, semCnpjA), () -> assertThat(numerica, is(not(alfanumerica))));
        }

        @Test
        void deve_gerar_to_string_com_todos_os_campos_da_empresa_e_auditoria() {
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
