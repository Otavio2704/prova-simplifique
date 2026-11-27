package br.com.contmatic.prova.constants;

public final class EnderecoConstants {
    private static final String LOGRADOURO_OBRIGATORIO = "Informe o nome da rua, avenida ou outro local.";
    private static final String CIDADE_OBRIGATORIO = "Informe a cidade.";
    private static final String ESTADO_OBRIGATORIO = "Informe o estado.";
    private static final String CEP_OBRIGATORIO = "Informe o CEP.";
    private static final String ESTADO_INVALIDO = "Informe uma sigla de estado brasileira válida.";
    private static final String CEP_INVALIDO = "Informe o CEP com 8 dígitos, com ou sem hífen.";
    private static final String PADRAO_UF = "(?:AC|AL|AP|AM|BA|CE|DF|ES|GO|MA|MT|MS|MG|PA|PB|PR|PE|PI|RJ|RN|RS|RO|RR|SC|SP|SE|TO)";
    private static final String PADRAO_CEP = "[0-9]{5}-?[0-9]{3}";
    private static final String TOSTRING_INICIO = "Endereco{";
    private static final String TOSTRING_LOGRADOURO = "logradouro=";
    private static final String TOSTRING_CIDADE = ", cidade=";
    private static final String TOSTRING_ESTADO = ", estado=";
    private static final String TOSTRING_CEP = ", cep=";

    private EnderecoConstants() {}

    public static String logradouroObrigatorio() {
        return LOGRADOURO_OBRIGATORIO;
    }

    public static String cidadeObrigatoria() {
        return CIDADE_OBRIGATORIO;
    }

    public static String estadoObrigatorio() {
        return ESTADO_OBRIGATORIO;
    }

    public static String cepObrigatorio() {
        return CEP_OBRIGATORIO;
    }

    public static String estadoInvalido() {
        return ESTADO_INVALIDO;
    }

    public static String cepInvalido() {
        return CEP_INVALIDO;
    }

    public static String padraoUf() {
        return PADRAO_UF;
    }

    public static String padraoCep() {
        return PADRAO_CEP;
    }

    public static String toStringInicio() {
        return TOSTRING_INICIO;
    }

    public static String toStringLogradouro() {
        return TOSTRING_LOGRADOURO;
    }

    public static String toStringCidade() {
        return TOSTRING_CIDADE;
    }

    public static String toStringEstado() {
        return TOSTRING_ESTADO;
    }

    public static String toStringCep() {
        return TOSTRING_CEP;
    }
}
