package br.com.contmatic.prova;

import br.com.contmatic.prova.model.AuditoriaTest;
import br.com.contmatic.prova.model.EmpresaTest;
import br.com.contmatic.prova.model.EnderecoTest;
import br.com.contmatic.prova.model.TelefoneTest;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;
import org.junit.platform.suite.api.SuiteDisplayName;

@Suite
@SuiteDisplayName("Suíte Completa de Testes das Models e Validações")
@SelectClasses({AuditoriaTest.class, EmpresaTest.class, EnderecoTest.class, TelefoneTest.class})
public class SuiteCompleta {}
