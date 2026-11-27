package br.com.contmatic.prova.model;

import static br.com.contmatic.prova.constants.ComumConstants.numeroObrigatorio;
import static br.com.contmatic.prova.constants.ComumConstants.toStringNumero;
import static br.com.contmatic.prova.constants.TelefoneConstants.dddInvalido;
import static br.com.contmatic.prova.constants.TelefoneConstants.dddObrigatorio;
import static br.com.contmatic.prova.constants.TelefoneConstants.numeroInvalido;
import static br.com.contmatic.prova.constants.TelefoneConstants.padraoDdd;
import static br.com.contmatic.prova.constants.TelefoneConstants.padraoNumero;
import static br.com.contmatic.prova.constants.TelefoneConstants.toStringDdd;
import static br.com.contmatic.prova.constants.TelefoneConstants.toStringInicio;
import static br.com.contmatic.prova.util.ValidacaoUtil.estaNulo;
import static br.com.contmatic.prova.util.ValidacaoUtil.saoIguais;
import static br.com.contmatic.prova.util.ValidacaoUtil.validarFormato;
import static br.com.contmatic.prova.util.ValidacaoUtil.validarTextoObrigatorio;
import static java.util.Objects.hash;


public class Telefone extends Auditoria {
    private String ddd;
    private String numero;

    public String getDdd() {
        return ddd;
    }

    public void setDdd(String ddd) {
        validarDdd(ddd);
        this.ddd = ddd;
    }

    private void validarDdd(String ddd) {
        validarTextoObrigatorio(ddd, dddObrigatorio());
        validarFormato(ddd, padraoDdd(), dddInvalido());
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        validarNumero(numero);
        this.numero = numero;
    }

    private void validarNumero(String numero) {
        validarTextoObrigatorio(numero, numeroObrigatorio());
        validarFormato(numero, padraoNumero(), numeroInvalido());
    }

    @Override
    public boolean equals(Object objeto) {
        if (this == objeto) {
            return true;
        }
        if (estaNulo(objeto) || !saoIguais(getClass(), objeto.getClass())) {
            return false;
        }
        return possuiMesmosCamposTelefone((Telefone) objeto);
    }

    private boolean possuiMesmosCamposTelefone(Telefone outro) {
        return saoIguais(ddd, outro.ddd) && saoIguais(numero, outro.numero);
    }

    @Override
    public int hashCode() {
        return hash(ddd, numero);
    }

    @Override
    public String toString() {
        StringBuilder texto = new StringBuilder(toStringInicio());
        anexarCamposTelefone(texto);
        return finalizarToStringComAuditoria(texto);
    }

    private void anexarCamposTelefone(StringBuilder texto) {
        anexarCampo(texto, toStringDdd(), ddd);
        anexarCampo(texto, toStringNumero(), numero);
    }
}
