# Modelagem de Empresa - Academia Simplifique

Projeto Java com Maven que modela o domínio de empresa e valida suas regras por meio de testes unitários em memória.

## Tecnologias

* **Java 25**
* **Maven**
* **JUnit 5** e **Hamcrest**
* **JaCoCo** (relatório de cobertura)

## Organização

```text
src/main/java/br/com/contmatic/prova
├── constants   Métodos estáticos de textos, padrões e mensagens
├── util        Validações com java.util.Objects, CPF e CNPJ
└── model       Auditoria, Empresa, Endereco e Telefone

src/test/java/br/com/contmatic/prova
├── SuiteCompleta.java
└── model
    ├── AuditoriaTest.java
    ├── EmpresaTest.java
    ├── EnderecoTest.java
    └── TelefoneTest.java
```

## Modelagem e Herança

* **`Auditoria`**: classe base herdada (`extends Auditoria`) por `Empresa`, `Endereco` e `Telefone`. Armazena `criadoPor`, `dataHoraCriacao`, `alteradoPor` e `dataHoraAlteracao`.
* **`Empresa`**: CNPJ, razão social, capital social, data de fundação, situação (`ativa`), telefones (`List<Telefone>`), atividades (`Set<String>`) e endereço (`Endereco`).
* **`Endereco`**: logradouro, número, cidade, estado (UF) e CEP.
* **`Telefone`**: DDD e número.

O campo `atividades` (`Set<String>`) não possui setter para preservar o encapsulamento da coleção: o acesso ocorre via `getAtividades()` (cópia imutável) e a alteração via `adicionarAtividade` e `removerAtividade`. O campo `telefones` faz cópia defensiva na entrada e retorna lista imutável na saída.

## Validações

* **`ValidacaoUtil`**: centraliza verificações com `java.util.Objects` (`isNull`, `nonNull`, `equals`), validações de `null`, vazio (`isEmpty`), branco (`isBlank`), maior/maior ou igual (`isGreaterThan`), igualdade, formato, datas e coleções.
* **`CnpjUtil` / `CpfUtil` / `DigitoVerificadorUtil`**: validam formato, dígitos repetidos e dígitos verificadores. CNPJ numérico ou alfanumérico é normalizado sem pontuação e em maiúsculas.
* **Regras nas models**: todos os campos obrigatórios rejeitam `null`, vazio ou em branco com `IllegalArgumentException`, preservando o valor anterior em caso de erro.
  * **Fundação**: não nula e não futura.
  * **Auditoria**: datas não nulas e alteração igual ou posterior à criação (em qualquer ordem de preenchimento).
  * **Capital social**: não nulo e maior ou igual a zero.
  * **Telefones**: lista não nula, não vazia e sem elementos nulos.
  * **Estado / CEP / DDD / Telefone**: UF brasileira (convertida para maiúsculas), CEP com 8 dígitos (com ou sem hífen), DDD com 2 dígitos e telefone com 8 ou 9 dígitos (com ou sem hífen).

## Igualdade e `toString`

* **`Empresa`**: `equals` e `hashCode` usam apenas o CNPJ normalizado; empresas sem CNPJ não são consideradas iguais entre si.
* **`Endereco` e `Telefone`**: `equals` e `hashCode` comparam apenas os próprios atributos, ignorando os campos herdados de `Auditoria`.
* **`Auditoria`**: compara os 4 campos de auditoria.
* **`toString`**: implementado com `StringBuilder`, reaproveitando métodos auxiliares da classe base `Auditoria` para incluir os dados de auditoria nas subclasses.

## Testes e Execução

Os testes estão centralizados em 5 arquivos (1 para cada model e `SuiteCompleta`), cobrindo regras de negócio, contratos de igualdade, utilitários e recursos do JUnit 5 (`@Nested`, `@ParameterizedTest`, `@TestFactory`, `@RepeatedTest`, `@Timeout`, `@Disabled`, `Assumptions`, entre outros).

Para compilar, rodar os testes e gerar a cobertura com JDK 25+ e Maven:

```bash
mvn clean verify
```

O relatório do JaCoCo é gerado em `target/site/jacoco/index.html`.
