package br.com.contmatic.prova.constants;

public final class DocumentoConstants {
    private static final String PADRAO_CNPJ = "(?:[A-Za-z0-9]{12}[0-9]{2}|[A-Za-z0-9]{2}\\.[A-Za-z0-9]{3}\\.[A-Za-z0-9]{3}/[A-Za-z0-9]{4}-[0-9]{2})";
    private static final String PONTO = ".";
    private static final String BARRA = "/";
    private static final String HIFEN = "-";
    private static final String VAZIO = "";
    private static final String PADRAO_DIGITOS = "[0-9]+";
    private static final String PADRAO_DIGITOS_IGUAIS = "(\\d)\\1+";
    public static final int CPF_TAMANHO = 11;
    public static final int MODULO = 11;
    public static final int LIMITE_RESTO = 2;
    public static final int INDICE_INICIAL = 0;
    public static final int DIGITO_ZERO = 0;
    public static final char CARACTERE_ZERO = '0';
    private static final int[] CPF_PESOS_PRIMEIRO = {10, 9, 8, 7, 6, 5, 4, 3, 2};
    private static final int[] CPF_PESOS_SEGUNDO = {11, 10, 9, 8, 7, 6, 5, 4, 3, 2};
    private static final int[] CNPJ_PESOS_PRIMEIRO = {5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2};
    private static final int[] CNPJ_PESOS_SEGUNDO = {6, 5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2};

    private DocumentoConstants() {}

    public static String padraoCnpj() {
        return PADRAO_CNPJ;
    }

    public static String ponto() {
        return PONTO;
    }

    public static String barra() {
        return BARRA;
    }

    public static String hifen() {
        return HIFEN;
    }

    public static String vazio() {
        return VAZIO;
    }

    public static String padraoDigitos() {
        return PADRAO_DIGITOS;
    }

    public static String padraoDigitosIguais() {
        return PADRAO_DIGITOS_IGUAIS;
    }

    public static int[] cpfPesosPrimeiro() {
        return CPF_PESOS_PRIMEIRO.clone();
    }

    public static int[] cpfPesosSegundo() {
        return CPF_PESOS_SEGUNDO.clone();
    }

    public static int[] cnpjPesosPrimeiro() {
        return CNPJ_PESOS_PRIMEIRO.clone();
    }

    public static int[] cnpjPesosSegundo() {
        return CNPJ_PESOS_SEGUNDO.clone();
    }
}
