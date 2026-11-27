package br.com.contmatic.prova.model;

import static br.com.contmatic.prova.constants.EmpresaConstants.atividadeObrigatoria;
import static br.com.contmatic.prova.constants.EmpresaConstants.capitalSocialInvalido;
import static br.com.contmatic.prova.constants.EmpresaConstants.capitalSocialObrigatorio;
import static br.com.contmatic.prova.constants.EmpresaConstants.cnpjInvalido;
import static br.com.contmatic.prova.constants.EmpresaConstants.cnpjObrigatorio;
import static br.com.contmatic.prova.constants.EmpresaConstants.dataFundacaoFutura;
import static br.com.contmatic.prova.constants.EmpresaConstants.dataFundacaoObrigatoria;
import static br.com.contmatic.prova.constants.EmpresaConstants.enderecoObrigatorio;
import static br.com.contmatic.prova.constants.EmpresaConstants.razaoSocialObrigatoria;
import static br.com.contmatic.prova.constants.EmpresaConstants.situacaoObrigatoria;
import static br.com.contmatic.prova.constants.EmpresaConstants.telefoneNulo;
import static br.com.contmatic.prova.constants.EmpresaConstants.telefonesObrigatorios;
import static br.com.contmatic.prova.constants.EmpresaConstants.telefonesVazios;
import static br.com.contmatic.prova.constants.EmpresaConstants.toStringAtiva;
import static br.com.contmatic.prova.constants.EmpresaConstants.toStringAtividades;
import static br.com.contmatic.prova.constants.EmpresaConstants.toStringCapitalSocial;
import static br.com.contmatic.prova.constants.EmpresaConstants.toStringCnpj;
import static br.com.contmatic.prova.constants.EmpresaConstants.toStringDataFundacao;
import static br.com.contmatic.prova.constants.EmpresaConstants.toStringEndereco;
import static br.com.contmatic.prova.constants.EmpresaConstants.toStringInicio;
import static br.com.contmatic.prova.constants.EmpresaConstants.toStringRazaoSocial;
import static br.com.contmatic.prova.constants.EmpresaConstants.toStringTelefones;
import static br.com.contmatic.prova.util.CnpjUtil.normalizarCnpjValido;
import static br.com.contmatic.prova.util.ValidacaoUtil.estaNulo;
import static br.com.contmatic.prova.util.ValidacaoUtil.naoEstaNulo;
import static br.com.contmatic.prova.util.ValidacaoUtil.saoIguais;
import static br.com.contmatic.prova.util.ValidacaoUtil.validarColecaoNaoVazia;
import static br.com.contmatic.prova.util.ValidacaoUtil.validarDataNaoFutura;
import static br.com.contmatic.prova.util.ValidacaoUtil.validarElementosNaoNulos;
import static br.com.contmatic.prova.util.ValidacaoUtil.validarMaiorOuIgualQue;
import static br.com.contmatic.prova.util.ValidacaoUtil.validarNaoNulo;
import static br.com.contmatic.prova.util.ValidacaoUtil.validarTextoObrigatorio;
import static java.math.BigDecimal.ZERO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

public class Empresa extends Auditoria {
    private String cnpj;
    private String razaoSocial;
    private BigDecimal capitalSocial;
    private LocalDate dataFundacao;
    private Boolean ativa;
    private List<Telefone> telefones = new ArrayList<>();
    private final Set<String> atividades = new HashSet<>();
    private Endereco endereco;

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        validarCnpjInformado(cnpj);
        this.cnpj = normalizarCnpj(cnpj);
    }

    private void validarCnpjInformado(String cnpj) {
        validarTextoObrigatorio(cnpj, cnpjObrigatorio());
        validarNaoNulo(normalizarCnpjValido(cnpj), cnpjInvalido());
    }

    private String normalizarCnpj(String cnpj) {
        return normalizarCnpjValido(cnpj);
    }

    public String getRazaoSocial() {
        return razaoSocial;
    }

    public void setRazaoSocial(String razaoSocial) {
        validarTextoObrigatorio(razaoSocial, razaoSocialObrigatoria());
        this.razaoSocial = razaoSocial;
    }

    public BigDecimal getCapitalSocial() {
        return capitalSocial;
    }

    public void setCapitalSocial(BigDecimal capitalSocial) {
        validarCapitalSocial(capitalSocial);
        this.capitalSocial = capitalSocial;
    }

    private void validarCapitalSocial(BigDecimal capitalSocial) {
        validarNaoNulo(capitalSocial, capitalSocialObrigatorio());
        validarMaiorOuIgualQue(capitalSocial, ZERO, capitalSocialInvalido());
    }

    public LocalDate getDataFundacao() {
        return dataFundacao;
    }

    public void setDataFundacao(LocalDate dataFundacao) {
        validarDataFundacao(dataFundacao);
        this.dataFundacao = dataFundacao;
    }

    private void validarDataFundacao(LocalDate dataFundacao) {
        validarNaoNulo(dataFundacao, dataFundacaoObrigatoria());
        validarDataNaoFutura(dataFundacao, LocalDate.now(), dataFundacaoFutura());
    }

    public Boolean getAtiva() {
        return ativa;
    }

    public void setAtiva(Boolean ativa) {
        validarNaoNulo(ativa, situacaoObrigatoria());
        this.ativa = ativa;
    }

    public List<Telefone> getTelefones() {
        return List.copyOf(telefones);
    }

    public void setTelefones(List<Telefone> telefones) {
        validarTelefones(telefones);
        this.telefones = copiarTelefones(telefones);
    }

    private void validarTelefones(List<Telefone> telefones) {
        validarNaoNulo(telefones, telefonesObrigatorios());
        validarColecaoNaoVazia(telefones, telefonesVazios());
        validarElementosNaoNulos(telefones, telefoneNulo());
    }

    private List<Telefone> copiarTelefones(List<Telefone> telefones) {
        return new ArrayList<>(telefones);
    }

    public Set<String> getAtividades() {
        return Set.copyOf(atividades);
    }

    public boolean adicionarAtividade(String atividade) {
        validarTextoObrigatorio(atividade, atividadeObrigatoria());
        return atividades.add(atividade);
    }

    public boolean removerAtividade(String atividade) {
        validarTextoObrigatorio(atividade, atividadeObrigatoria());
        return atividades.remove(atividade);
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        validarNaoNulo(endereco, enderecoObrigatorio());
        this.endereco = endereco;
    }

    @Override
    public boolean equals(Object objeto) {
        if (this == objeto) {
            return true;
        }
        if (estaNulo(objeto) || !saoIguais(getClass(), objeto.getClass())) {
            return false;
        }
        return possuiMesmoCnpj((Empresa) objeto);
    }

    private boolean possuiMesmoCnpj(Empresa outro) {
        return naoEstaNulo(cnpj) && saoIguais(cnpj, outro.cnpj);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(cnpj);
    }

    @Override
    public String toString() {
        StringBuilder texto = new StringBuilder(toStringInicio());
        anexarCamposEmpresa(texto);
        return finalizarToStringComAuditoria(texto);
    }

    private void anexarCamposEmpresa(StringBuilder texto) {
        anexarCampo(texto, toStringCnpj(), cnpj);
        anexarCampo(texto, toStringRazaoSocial(), razaoSocial);
        anexarCampo(texto, toStringCapitalSocial(), capitalSocial);
        anexarCampo(texto, toStringDataFundacao(), dataFundacao);
        anexarCampo(texto, toStringAtiva(), ativa);
        anexarCampo(texto, toStringTelefones(), telefones);
        anexarCampo(texto, toStringAtividades(), atividades);
        anexarCampo(texto, toStringEndereco(), endereco);
    }
}
