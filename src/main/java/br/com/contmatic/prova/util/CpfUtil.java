package br.com.contmatic.prova.util;

import br.com.contmatic.prova.constants.DocumentoConstants;

public final class CpfUtil {
    private CpfUtil() {}

    public static boolean valido(String valor) {
        return temFormatoValido(valor) && temDigitosValidos(valor);
    }

    private static boolean temFormatoValido(String valor) {
        return valor != null
                && valor.length() == DocumentoConstants.CPF_TAMANHO
                && valor.matches(DocumentoConstants.PADRAO_DIGITOS)
                && !valor.matches(DocumentoConstants.PADRAO_DIGITOS_IGUAIS);
    }

    private static boolean temDigitosValidos(String valor) {
        return DigitoVerificadorUtil.temDigitosValidos(
                valor, DocumentoConstants.cpfPesosPrimeiro(), DocumentoConstants.cpfPesosSegundo());
    }
}
