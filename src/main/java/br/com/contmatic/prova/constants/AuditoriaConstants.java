package br.com.contmatic.prova.constants;

public final class AuditoriaConstants {
    private static final String CRIADOPOR_OBRIGATORIO = "Informe quem criou o registro.";
    private static final String ALTERADOPOR_OBRIGATORIO = "Informe quem alterou o registro.";
    private static final String DATAHORACRIACAO_OBRIGATORIA = "Informe a data e hora de criação.";
    private static final String DATAHORAALTERACAO_OBRIGATORIA = "Informe a data e hora de alteração.";
    private static final String DATAS_INVALIDAS = "Informe uma data de alteração igual ou posterior à criação.";
    private static final String TOSTRING_INICIO = "Auditoria{";
    private static final String TOSTRING_CRIADOPOR = "criadoPor=";
    private static final String TOSTRING_DATAHORACRIACAO = ", dataHoraCriacao=";
    private static final String TOSTRING_ALTERADOPOR = ", alteradoPor=";
    private static final String TOSTRING_DATAHORAALTERACAO = ", dataHoraAlteracao=";

    private AuditoriaConstants() {}

    public static String criadoPorObrigatorio() {
        return CRIADOPOR_OBRIGATORIO;
    }

    public static String alteradoPorObrigatorio() {
        return ALTERADOPOR_OBRIGATORIO;
    }

    public static String dataHoraCriacaoObrigatoria() {
        return DATAHORACRIACAO_OBRIGATORIA;
    }

    public static String dataHoraAlteracaoObrigatoria() {
        return DATAHORAALTERACAO_OBRIGATORIA;
    }

    public static String datasInvalidas() {
        return DATAS_INVALIDAS;
    }

    public static String toStringInicio() {
        return TOSTRING_INICIO;
    }

    public static String toStringCriadoPor() {
        return TOSTRING_CRIADOPOR;
    }

    public static String toStringDataHoraCriacao() {
        return TOSTRING_DATAHORACRIACAO;
    }

    public static String toStringAlteradoPor() {
        return TOSTRING_ALTERADOPOR;
    }

    public static String toStringDataHoraAlteracao() {
        return TOSTRING_DATAHORAALTERACAO;
    }
}
