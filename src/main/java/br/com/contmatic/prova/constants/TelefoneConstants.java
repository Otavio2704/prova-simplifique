package br.com.contmatic.prova.constants;

public final class TelefoneConstants {
    private static final String DDD_OBRIGATORIO = "Informe o DDD.";
    private static final String DDD_INVALIDO = "Informe o DDD com 2 dígitos.";
    private static final String NUMERO_INVALIDO = "Informe o telefone com 8 ou 9 dígitos, com ou sem hífen.";
    private static final String PADRAO_DDD = "[0-9]{2}";
    private static final String PADRAO_NUMERO = "[0-9]{4,5}-?[0-9]{4}";
    private static final String TOSTRING_INICIO = "Telefone{";
    private static final String TOSTRING_DDD = "ddd=";

    private TelefoneConstants() {}

    public static String dddObrigatorio() {
        return DDD_OBRIGATORIO;
    }

    public static String dddInvalido() {
        return DDD_INVALIDO;
    }

    public static String numeroInvalido() {
        return NUMERO_INVALIDO;
    }

    public static String padraoDdd() {
        return PADRAO_DDD;
    }

    public static String padraoNumero() {
        return PADRAO_NUMERO;
    }

    public static String toStringInicio() {
        return TOSTRING_INICIO;
    }

    public static String toStringDdd() {
        return TOSTRING_DDD;
    }
}
