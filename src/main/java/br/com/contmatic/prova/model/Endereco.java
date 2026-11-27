package br.com.contmatic.prova.model;

import static br.com.contmatic.prova.constants.ComumConstants.numeroObrigatorio;
import static br.com.contmatic.prova.constants.ComumConstants.toStringNumero;
import static br.com.contmatic.prova.constants.EnderecoConstants.cepInvalido;
import static br.com.contmatic.prova.constants.EnderecoConstants.cepObrigatorio;
import static br.com.contmatic.prova.constants.EnderecoConstants.cidadeObrigatoria;
import static br.com.contmatic.prova.constants.EnderecoConstants.estadoInvalido;
import static br.com.contmatic.prova.constants.EnderecoConstants.estadoObrigatorio;
import static br.com.contmatic.prova.constants.EnderecoConstants.logradouroObrigatorio;
import static br.com.contmatic.prova.constants.EnderecoConstants.padraoCep;
import static br.com.contmatic.prova.constants.EnderecoConstants.padraoUf;
import static br.com.contmatic.prova.constants.EnderecoConstants.toStringCep;
import static br.com.contmatic.prova.constants.EnderecoConstants.toStringCidade;
import static br.com.contmatic.prova.constants.EnderecoConstants.toStringEstado;
import static br.com.contmatic.prova.constants.EnderecoConstants.toStringInicio;
import static br.com.contmatic.prova.constants.EnderecoConstants.toStringLogradouro;
import static br.com.contmatic.prova.util.ValidacaoUtil.estaNulo;
import static br.com.contmatic.prova.util.ValidacaoUtil.saoIguais;
import static br.com.contmatic.prova.util.ValidacaoUtil.validarFormato;
import static br.com.contmatic.prova.util.ValidacaoUtil.validarTextoObrigatorio;
import static java.util.Objects.hash;

import java.util.Locale;

public class Endereco extends Auditoria {
    private String logradouro;
    private String numero;
    private String cidade;
    private String estado;
    private String cep;

    public String getLogradouro() {
        return logradouro;
    }

    public void setLogradouro(String logradouro) {
        validarTextoObrigatorio(logradouro, logradouroObrigatorio());
        this.logradouro = logradouro;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        validarTextoObrigatorio(numero, numeroObrigatorio());
        this.numero = numero;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        validarTextoObrigatorio(cidade, cidadeObrigatoria());
        this.cidade = cidade;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        validarTextoObrigatorio(estado, estadoObrigatorio());
        String uf = normalizarUf(estado);
        validarEstado(uf);
        this.estado = uf;
    }

    private String normalizarUf(String estado) {
        return estado.toUpperCase(Locale.ROOT);
    }

    private void validarEstado(String uf) {
        validarFormato(uf, padraoUf(), estadoInvalido());
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        validarCep(cep);
        this.cep = cep;
    }

    private void validarCep(String cep) {
        validarTextoObrigatorio(cep, cepObrigatorio());
        validarFormato(cep, padraoCep(), cepInvalido());
    }

    @Override
    public boolean equals(Object objeto) {
        if (this == objeto) {
            return true;
        }
        if (estaNulo(objeto) || !saoIguais(getClass(), objeto.getClass())) {
            return false;
        }
        return possuiMesmosCamposEndereco((Endereco) objeto);
    }

    private boolean possuiMesmosCamposEndereco(Endereco outro) {
        return saoIguais(logradouro, outro.logradouro) && saoIguais(numero, outro.numero) && saoIguais(cidade, outro.cidade) && saoIguais(estado, outro.estado) && saoIguais(cep, outro.cep);
    }

    @Override
    public int hashCode() {
        return hash(logradouro, numero, cidade, estado, cep);
    }

    @Override
    public String toString() {
        StringBuilder texto = new StringBuilder(toStringInicio());
        anexarCamposEndereco(texto);
        return finalizarToStringComAuditoria(texto);
    }

    private void anexarCamposEndereco(StringBuilder texto) {
        anexarCampo(texto, toStringLogradouro(), logradouro);
        anexarCampo(texto, toStringNumero(), numero);
        anexarCampo(texto, toStringCidade(), cidade);
        anexarCampo(texto, toStringEstado(), estado);
        anexarCampo(texto, toStringCep(), cep);
    }
}
