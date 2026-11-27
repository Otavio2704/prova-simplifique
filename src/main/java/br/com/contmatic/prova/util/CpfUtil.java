package br.com.contmatic.prova.util;

import static br.com.contmatic.prova.constants.DocumentoConstants.CPF_TAMANHO;
import static br.com.contmatic.prova.constants.DocumentoConstants.cpfPesosPrimeiro;
import static br.com.contmatic.prova.constants.DocumentoConstants.cpfPesosSegundo;
import static br.com.contmatic.prova.constants.DocumentoConstants.padraoDigitos;
import static br.com.contmatic.prova.util.DigitoVerificadorUtil.temDigitosRepetidos;
import static br.com.contmatic.prova.util.DigitoVerificadorUtil.temDigitosValidos;
import static br.com.contmatic.prova.util.ValidacaoUtil.naoEstaNulo;
import static br.com.contmatic.prova.util.ValidacaoUtil.saoIguais;

public final class CpfUtil {
    private CpfUtil() {}

    public static boolean ehCpfValido(String valor) {
        return temFormatoCpfValido(valor) && !temDigitosRepetidos(valor) && temDigitosVerificadoresValidos(valor);
    }

    private static boolean temFormatoCpfValido(String valor) {
        return naoEstaNulo(valor) && saoIguais(valor.length(), CPF_TAMANHO) && valor.matches(padraoDigitos());
    }

    private static boolean temDigitosVerificadoresValidos(String valor) {
        return temDigitosValidos(valor, cpfPesosPrimeiro(), cpfPesosSegundo());
    }
}
