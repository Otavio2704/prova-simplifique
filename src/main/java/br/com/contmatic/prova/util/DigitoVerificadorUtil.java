package br.com.contmatic.prova.util;

import br.com.contmatic.prova.constants.DocumentoConstants;

/** Cálculo compartilhado dos dígitos verificadores de CPF e CNPJ. */
final class DigitoVerificadorUtil {
    private DigitoVerificadorUtil() {}

    static boolean temDigitosValidos(String valor, int[] pesosPrimeiro, int[] pesosSegundo) {
        return digitoConfere(valor, pesosPrimeiro) && digitoConfere(valor, pesosSegundo);
    }

    private static boolean digitoConfere(String valor, int[] pesos) {
        int digitoCalculado = calcular(valor, pesos);
        int digitoInformado = valor.charAt(pesos.length) - DocumentoConstants.CARACTERE_ZERO;
        return digitoCalculado == digitoInformado;
    }

    static int calcular(String valor, int[] pesos) {
        int soma = DocumentoConstants.INDICE_INICIAL;
        for (int i = DocumentoConstants.INDICE_INICIAL; i < pesos.length; i++) {
            soma += (valor.charAt(i) - DocumentoConstants.CARACTERE_ZERO) * pesos[i];
        }
        return calcularDigito(soma);
    }

    private static int calcularDigito(int soma) {
        int resto = soma % DocumentoConstants.MODULO;
        return resto < DocumentoConstants.LIMITE_RESTO
                ? DocumentoConstants.DIGITO_ZERO
                : DocumentoConstants.MODULO - resto;
    }
}
