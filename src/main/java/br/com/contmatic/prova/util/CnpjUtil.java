package br.com.contmatic.prova.util;

import static br.com.contmatic.prova.constants.DocumentoConstants.barra;
import static br.com.contmatic.prova.constants.DocumentoConstants.cnpjPesosPrimeiro;
import static br.com.contmatic.prova.constants.DocumentoConstants.cnpjPesosSegundo;
import static br.com.contmatic.prova.constants.DocumentoConstants.hifen;
import static br.com.contmatic.prova.constants.DocumentoConstants.padraoCnpj;
import static br.com.contmatic.prova.constants.DocumentoConstants.ponto;
import static br.com.contmatic.prova.constants.DocumentoConstants.vazio;
import static br.com.contmatic.prova.util.DigitoVerificadorUtil.temDigitosRepetidos;
import static br.com.contmatic.prova.util.DigitoVerificadorUtil.temDigitosValidos;
import static br.com.contmatic.prova.util.ValidacaoUtil.estaNulo;
import static br.com.contmatic.prova.util.ValidacaoUtil.naoEstaNulo;

import java.util.Locale;

public final class CnpjUtil {
    private CnpjUtil() {}

    public static String normalizarFormatoCnpj(String valor) {
        if (!temFormatoCnpjValido(valor)) {
            return null;
        }
        return removerPontuacaoCnpj(valor).toUpperCase(Locale.ROOT);
    }

    public static boolean ehCnpjValido(String valor) {
        return naoEstaNulo(normalizarCnpjValido(valor));
    }

    public static String normalizarCnpjValido(String valor) {
        String cnpj = normalizarFormatoCnpj(valor);
        if (estaNulo(cnpj) || temDigitosRepetidos(cnpj) || !temDigitosVerificadoresValidos(cnpj)) {
            return null;
        }
        return cnpj;
    }

    private static boolean temFormatoCnpjValido(String valor) {
        return naoEstaNulo(valor) && valor.matches(padraoCnpj());
    }

    private static String removerPontuacaoCnpj(String valor) {
        return valor.replace(ponto(), vazio()).replace(barra(), vazio()).replace(hifen(), vazio());
    }

    private static boolean temDigitosVerificadoresValidos(String cnpj) {
        return temDigitosValidos(cnpj, cnpjPesosPrimeiro(), cnpjPesosSegundo());
    }
}
