package br.com.contmatic.prova.constants;

public final class ComumConstants {
    private static final String NUMERO_OBRIGATORIO = "Informe o número.";
    private static final String TOSTRING_FIM = "}";
    private static final String TOSTRING_SEPARADOR = ", ";
    private static final String TOSTRING_NUMERO = ", numero=";

    private ComumConstants() {}

    public static String numeroObrigatorio() {
        return NUMERO_OBRIGATORIO;
    }

    public static String toStringFim() {
        return TOSTRING_FIM;
    }

    public static String toStringSeparador() {
        return TOSTRING_SEPARADOR;
    }

    public static String toStringNumero() {
        return TOSTRING_NUMERO;
    }
}
