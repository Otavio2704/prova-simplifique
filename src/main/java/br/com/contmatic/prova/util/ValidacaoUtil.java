package br.com.contmatic.prova.util;

import static br.com.contmatic.prova.constants.ValidacaoConstants.VALOR_ZERO;
import static java.util.Objects.isNull;
import static java.util.Objects.nonNull;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.Objects;

public final class ValidacaoUtil {
    private ValidacaoUtil() {}

    public static boolean estaNulo(Object valor) {
        return isNull(valor);
    }

    public static boolean naoEstaNulo(Object valor) {
        return nonNull(valor);
    }

    public static boolean saoIguais(Object primeiro, Object segundo) {
        return Objects.equals(primeiro, segundo);
    }

    public static boolean ehMaiorQue(BigDecimal valor, BigDecimal limite) {
        return naoEstaNulo(valor) && naoEstaNulo(limite) && valor.compareTo(limite) > VALOR_ZERO;
    }

    public static boolean ehMaiorOuIgualQue(BigDecimal valor, BigDecimal limite) {
        return ehMaiorQue(valor, limite) || (naoEstaNulo(valor) && naoEstaNulo(limite) && valor.compareTo(limite) == VALOR_ZERO);
    }

    public static boolean ehMaiorQue(int valor, int limite) {
        return valor > limite;
    }

    public static void validarNaoNulo(Object valor, String mensagem) {
        if (estaNulo(valor)) {
            throw new IllegalArgumentException(mensagem);
        }
    }

    public static void validarTextoNaoVazio(String valor, String mensagem) {
        validarNaoNulo(valor, mensagem);
        if (valor.isEmpty()) {
            throw new IllegalArgumentException(mensagem);
        }
    }

    public static void validarTextoNaoEmBranco(String valor, String mensagem) {
        validarTextoNaoVazio(valor, mensagem);
        if (valor.isBlank()) {
            throw new IllegalArgumentException(mensagem);
        }
    }

    public static void validarTextoObrigatorio(String valor, String mensagem) {
        validarTextoNaoEmBranco(valor, mensagem);
    }

    public static void validarColecaoNaoVazia(Collection<?> valores, String mensagem) {
        validarNaoNulo(valores, mensagem);
        if (valores.isEmpty()) {
            throw new IllegalArgumentException(mensagem);
        }
    }

    public static void validarElementosNaoNulos(Collection<?> valores, String mensagem) {
        validarNaoNulo(valores, mensagem);
        if (valores.stream().anyMatch(Objects::isNull)) {
            throw new IllegalArgumentException(mensagem);
        }
    }

    public static void validarMaiorQue(BigDecimal valor, BigDecimal limite, String mensagem) {
        validarNaoNulo(valor, mensagem);
        if (!ehMaiorQue(valor, limite)) {
            throw new IllegalArgumentException(mensagem);
        }
    }

    public static void validarMaiorOuIgualQue(BigDecimal valor, BigDecimal limite, String mensagem) {
        validarNaoNulo(valor, mensagem);
        if (!ehMaiorOuIgualQue(valor, limite)) {
            throw new IllegalArgumentException(mensagem);
        }
    }

    public static void validarMaiorQue(int valor, int limite, String mensagem) {
        if (!ehMaiorQue(valor, limite)) {
            throw new IllegalArgumentException(mensagem);
        }
    }

    public static void validarIguais(Object esperado, Object atual, String mensagem) {
        if (!saoIguais(esperado, atual)) {
            throw new IllegalArgumentException(mensagem);
        }
    }

    public static void validarFormato(String valor, String padrao, String mensagem) {
        validarTextoObrigatorio(valor, mensagem);
        if (!valor.matches(padrao)) {
            throw new IllegalArgumentException(mensagem);
        }
    }

    public static void validarDataNaoFutura(LocalDate data, LocalDate limite, String mensagem) {
        validarNaoNulo(data, mensagem);
        if (data.isAfter(limite)) {
            throw new IllegalArgumentException(mensagem);
        }
    }

    public static void validarDatasEmOrdem(LocalDateTime inicio, LocalDateTime fim, String mensagem) {
        if (naoEstaNulo(inicio) && naoEstaNulo(fim) && fim.isBefore(inicio)) {
            throw new IllegalArgumentException(mensagem);
        }
    }
}
