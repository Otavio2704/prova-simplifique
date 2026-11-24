package br.com.contmatic.prova.util;

import br.com.contmatic.prova.constants.DocumentoConstants;

import java.util.Locale;

public final class CnpjUtil {
    private CnpjUtil() {}

    /** Retorna o CNPJ sem pontuação, em maiúsculas; null indica formato inválido. */
    public static String normalizar(String valor) {
        if (valor == null || !valor.matches(DocumentoConstants.PADRAO_CNPJ)) {
            return null;
        }
        return removerPontuacao(valor).toUpperCase(Locale.ROOT);
    }

    private static String removerPontuacao(String valor) {
        return valor.replace(DocumentoConstants.PONTO, DocumentoConstants.VAZIO)
                .replace(DocumentoConstants.BARRA, DocumentoConstants.VAZIO)
                .replace(DocumentoConstants.HIFEN, DocumentoConstants.VAZIO);
    }

    public static boolean valido(String valor) {
        return normalizarSeValido(valor) != null;
    }

    /** Retorna o CNPJ normalizado apenas se formato e dígitos forem válidos. */
    public static String normalizarSeValido(String valor) {
        String cnpj = normalizar(valor);
        if (cnpj == null
                || cnpj.matches(DocumentoConstants.PADRAO_DIGITOS_IGUAIS)
                || !temDigitosValidos(cnpj)) {
            return null;
        }
        return cnpj;
    }

    private static boolean temDigitosValidos(String cnpj) {
        return DigitoVerificadorUtil.temDigitosValidos(
                cnpj, DocumentoConstants.cnpjPesosPrimeiro(), DocumentoConstants.cnpjPesosSegundo());
    }
}
