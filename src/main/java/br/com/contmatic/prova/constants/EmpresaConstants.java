package br.com.contmatic.prova.constants;

public final class EmpresaConstants {
    private static final String CNPJ_OBRIGATORIO = "Informe o CNPJ.";
    private static final String RAZAOSOCIAL_OBRIGATORIO = "Informe a razão social.";
    private static final String CNPJ_INVALIDO = "Informe um CNPJ válido, com ou sem pontuação.";
    private static final String CAPITAL_OBRIGATORIO = "Informe o capital social.";
    private static final String CAPITAL_INVALIDO = "Informe um capital social igual ou maior que zero.";
    private static final String DATA_FUNDACAO_OBRIGATORIA = "Informe a data de fundação.";
    private static final String DATA_FUNDACAO_FUTURA = "Informe uma data de fundação que não seja futura.";
    private static final String SITUACAO_OBRIGATORIA = "Informe se a empresa está ativa.";
    private static final String TELEFONES_OBRIGATORIOS = "Informe a lista de telefones.";
    private static final String TELEFONES_VAZIOS = "Informe ao menos um telefone.";
    private static final String TELEFONE_NULO = "Todos os telefones da lista devem ser informados.";
    private static final String ATIVIDADE_OBRIGATORIA = "Informe a atividade.";
    private static final String ENDERECO_OBRIGATORIO = "Informe o endereço.";
    private static final String TOSTRING_INICIO = "Empresa{";
    private static final String TOSTRING_CNPJ = "cnpj=";
    private static final String TOSTRING_RAZAOSOCIAL = ", razaoSocial=";
    private static final String TOSTRING_CAPITALSOCIAL = ", capitalSocial=";
    private static final String TOSTRING_DATAFUNDACAO = ", dataFundacao=";
    private static final String TOSTRING_ATIVA = ", ativa=";
    private static final String TOSTRING_TELEFONES = ", telefones=";
    private static final String TOSTRING_ATIVIDADES = ", atividades=";
    private static final String TOSTRING_ENDERECO = ", endereco=";

    private EmpresaConstants() {}

    public static String cnpjObrigatorio() {
        return CNPJ_OBRIGATORIO;
    }

    public static String razaoSocialObrigatoria() {
        return RAZAOSOCIAL_OBRIGATORIO;
    }

    public static String cnpjInvalido() {
        return CNPJ_INVALIDO;
    }

    public static String capitalSocialObrigatorio() {
        return CAPITAL_OBRIGATORIO;
    }

    public static String capitalSocialInvalido() {
        return CAPITAL_INVALIDO;
    }

    public static String dataFundacaoObrigatoria() {
        return DATA_FUNDACAO_OBRIGATORIA;
    }

    public static String dataFundacaoFutura() {
        return DATA_FUNDACAO_FUTURA;
    }

    public static String situacaoObrigatoria() {
        return SITUACAO_OBRIGATORIA;
    }

    public static String telefonesObrigatorios() {
        return TELEFONES_OBRIGATORIOS;
    }

    public static String telefonesVazios() {
        return TELEFONES_VAZIOS;
    }

    public static String telefoneNulo() {
        return TELEFONE_NULO;
    }

    public static String atividadeObrigatoria() {
        return ATIVIDADE_OBRIGATORIA;
    }

    public static String enderecoObrigatorio() {
        return ENDERECO_OBRIGATORIO;
    }

    public static String toStringInicio() {
        return TOSTRING_INICIO;
    }

    public static String toStringCnpj() {
        return TOSTRING_CNPJ;
    }

    public static String toStringRazaoSocial() {
        return TOSTRING_RAZAOSOCIAL;
    }

    public static String toStringCapitalSocial() {
        return TOSTRING_CAPITALSOCIAL;
    }

    public static String toStringDataFundacao() {
        return TOSTRING_DATAFUNDACAO;
    }

    public static String toStringAtiva() {
        return TOSTRING_ATIVA;
    }

    public static String toStringTelefones() {
        return TOSTRING_TELEFONES;
    }

    public static String toStringAtividades() {
        return TOSTRING_ATIVIDADES;
    }

    public static String toStringEndereco() {
        return TOSTRING_ENDERECO;
    }
}
