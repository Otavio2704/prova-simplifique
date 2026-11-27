package br.com.contmatic.prova.model;

import static br.com.contmatic.prova.constants.AuditoriaConstants.alteradoPorObrigatorio;
import static br.com.contmatic.prova.constants.AuditoriaConstants.criadoPorObrigatorio;
import static br.com.contmatic.prova.constants.AuditoriaConstants.dataHoraAlteracaoObrigatoria;
import static br.com.contmatic.prova.constants.AuditoriaConstants.dataHoraCriacaoObrigatoria;
import static br.com.contmatic.prova.constants.AuditoriaConstants.datasInvalidas;
import static br.com.contmatic.prova.constants.AuditoriaConstants.toStringAlteradoPor;
import static br.com.contmatic.prova.constants.AuditoriaConstants.toStringCriadoPor;
import static br.com.contmatic.prova.constants.AuditoriaConstants.toStringDataHoraAlteracao;
import static br.com.contmatic.prova.constants.AuditoriaConstants.toStringDataHoraCriacao;
import static br.com.contmatic.prova.constants.AuditoriaConstants.toStringInicio;
import static br.com.contmatic.prova.constants.ComumConstants.toStringFim;
import static br.com.contmatic.prova.constants.ComumConstants.toStringSeparador;
import static br.com.contmatic.prova.util.ValidacaoUtil.estaNulo;
import static br.com.contmatic.prova.util.ValidacaoUtil.saoIguais;
import static br.com.contmatic.prova.util.ValidacaoUtil.validarDatasEmOrdem;
import static br.com.contmatic.prova.util.ValidacaoUtil.validarNaoNulo;
import static br.com.contmatic.prova.util.ValidacaoUtil.validarTextoObrigatorio;
import static java.util.Objects.hash;

import java.time.LocalDateTime;

public class Auditoria {
    private String criadoPor;
    private LocalDateTime dataHoraCriacao;
    private String alteradoPor;
    private LocalDateTime dataHoraAlteracao;

    public String getCriadoPor() {
        return criadoPor;
    }

    public void setCriadoPor(String criadoPor) {
        validarTextoObrigatorio(criadoPor, criadoPorObrigatorio());
        this.criadoPor = criadoPor;
    }

    public LocalDateTime getDataHoraCriacao() {
        return dataHoraCriacao;
    }

    public void setDataHoraCriacao(LocalDateTime dataHoraCriacao) {
        validarDataHoraCriacao(dataHoraCriacao);
        this.dataHoraCriacao = dataHoraCriacao;
    }

    private void validarDataHoraCriacao(LocalDateTime dataHoraCriacao) {
        validarNaoNulo(dataHoraCriacao, dataHoraCriacaoObrigatoria());
        validarDatasEmOrdem(dataHoraCriacao, dataHoraAlteracao, datasInvalidas());
    }

    public String getAlteradoPor() {
        return alteradoPor;
    }

    public void setAlteradoPor(String alteradoPor) {
        validarTextoObrigatorio(alteradoPor, alteradoPorObrigatorio());
        this.alteradoPor = alteradoPor;
    }

    public LocalDateTime getDataHoraAlteracao() {
        return dataHoraAlteracao;
    }

    public void setDataHoraAlteracao(LocalDateTime dataHoraAlteracao) {
        validarDataHoraAlteracao(dataHoraAlteracao);
        this.dataHoraAlteracao = dataHoraAlteracao;
    }

    private void validarDataHoraAlteracao(LocalDateTime dataHoraAlteracao) {
        validarNaoNulo(dataHoraAlteracao, dataHoraAlteracaoObrigatoria());
        validarDatasEmOrdem(dataHoraCriacao, dataHoraAlteracao, datasInvalidas());
    }

    protected void anexarCampo(StringBuilder texto, String rotulo, Object valor) {
        texto.append(rotulo).append(valor);
    }

    protected String finalizarToStringComAuditoria(StringBuilder texto) {
        texto.append(toStringSeparador());
        anexarCamposAuditoria(texto);
        return texto.append(toStringFim()).toString();
    }

    private void anexarCamposAuditoria(StringBuilder texto) {
        anexarCampo(texto, toStringCriadoPor(), criadoPor);
        anexarCampo(texto, toStringDataHoraCriacao(), dataHoraCriacao);
        anexarCampo(texto, toStringAlteradoPor(), alteradoPor);
        anexarCampo(texto, toStringDataHoraAlteracao(), dataHoraAlteracao);
    }

    @Override
    public boolean equals(Object objeto) {
        if (this == objeto) {
            return true;
        }
        if (estaNulo(objeto) || !saoIguais(getClass(), objeto.getClass())) {
            return false;
        }
        return possuiMesmosCamposAuditoria((Auditoria) objeto);
    }

    private boolean possuiMesmosCamposAuditoria(Auditoria outro) {
        return saoIguais(criadoPor, outro.criadoPor) && saoIguais(dataHoraCriacao, outro.dataHoraCriacao) && saoIguais(alteradoPor, outro.alteradoPor) && saoIguais(dataHoraAlteracao, outro.dataHoraAlteracao);
    }

    @Override
    public int hashCode() {
        return hash(criadoPor, dataHoraCriacao, alteradoPor, dataHoraAlteracao);
    }

    @Override
    public String toString() {
        StringBuilder texto = new StringBuilder(toStringInicio());
        anexarCamposAuditoria(texto);
        return texto.append(toStringFim()).toString();
    }
}
