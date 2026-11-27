package br.com.contmatic.prova.util;

import static br.com.contmatic.prova.constants.DocumentoConstants.CARACTERE_ZERO;
import static br.com.contmatic.prova.constants.DocumentoConstants.DIGITO_ZERO;
import static br.com.contmatic.prova.constants.DocumentoConstants.INDICE_INICIAL;
import static br.com.contmatic.prova.constants.DocumentoConstants.LIMITE_RESTO;
import static br.com.contmatic.prova.constants.DocumentoConstants.MODULO;
import static br.com.contmatic.prova.constants.DocumentoConstants.padraoDigitosIguais;
import static br.com.contmatic.prova.util.ValidacaoUtil.saoIguais;

final class DigitoVerificadorUtil {
    private DigitoVerificadorUtil() {}

    static boolean temDigitosValidos(String valor, int[] pesosPrimeiro, int[] pesosSegundo) {
        return digitoConfere(valor, pesosPrimeiro) && digitoConfere(valor, pesosSegundo);
    }

    static boolean temDigitosRepetidos(String valor) {
        return valor.matches(padraoDigitosIguais());
    }

    private static boolean digitoConfere(String valor, int[] pesos) {
        int digitoCalculado = calcularDigitoVerificador(valor, pesos);
        int digitoInformado = valor.charAt(pesos.length) - CARACTERE_ZERO;
        return saoIguais(digitoCalculado, digitoInformado);
    }

    static int calcularDigitoVerificador(String valor, int[] pesos) {
        int soma = somarProdutos(valor, pesos);
        return calcularDigito(soma);
    }

    private static int somarProdutos(String valor, int[] pesos) {
        int soma = INDICE_INICIAL;
        for (int i = INDICE_INICIAL; i < pesos.length; i++) {
            soma += converterParaValorNumerico(valor.charAt(i)) * pesos[i];
        }
        return soma;
    }

    private static int converterParaValorNumerico(char caractere) {
        return caractere - CARACTERE_ZERO;
    }

    private static int calcularDigito(int soma) {
        int resto = soma % MODULO;
        return resto < LIMITE_RESTO ? DIGITO_ZERO : MODULO - resto;
    }
}
