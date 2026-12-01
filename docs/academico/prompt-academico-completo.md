Você é especialista em testes unitários Java com JUnit 5. Use o material fornecido para projetar os casos de teste, escolher as entradas e determinar os resultados ou exceções esperados. Responda somente com o código Java completo da suíte JUnit 5, incluindo o pacote e os imports necessários. Entregue o código em texto puro, sem cercas de Markdown nem explicações.

# Consolidação parcial acadêmica

## API pública

Classe `ConsolidacaoParcial` no pacote `br.com.academico`.

```java
public static SituacaoAcademica consolidarParcialmente(
    Float nota1, Float nota2, Float nota3, Integer frequencia)
```

O enum de retorno `SituacaoAcademica` contém `REMF`, `REPF`, `REP`, `APR`, `APRN` e `REC`.

## Código

`src/main/java/br/com/academico/ConsolidacaoParcial.java`

```java
package br.com.academico;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public class ConsolidacaoParcial {
    public static SituacaoAcademica consolidarParcialmente(
            Float nota1, Float nota2, Float nota3, Integer frequencia) {
        Objects.requireNonNull(frequencia, "frequencia");
        if (frequencia < 0 || frequencia > 100) {
            throw new IllegalArgumentException("Frequência deve estar entre 0 e 100");
        }

        BigDecimal primeira = arredondarNota(nota1);
        BigDecimal segunda = arredondarNota(nota2);
        BigDecimal terceira = arredondarNota(nota3);
        BigDecimal media = primeira.add(segunda).add(terceira)
                .divide(BigDecimal.valueOf(3), 1, RoundingMode.HALF_UP);

        if (media.compareTo(BigDecimal.valueOf(3)) < 0) {
            return frequencia < 75 ? SituacaoAcademica.REMF : SituacaoAcademica.REP;
        }
        if (frequencia < 75) {
            return SituacaoAcademica.REPF;
        }
        if (media.compareTo(BigDecimal.valueOf(7)) >= 0) {
            return SituacaoAcademica.APR;
        }
        BigDecimal menorNota = primeira.min(segunda).min(terceira);
        if (media.compareTo(BigDecimal.valueOf(5)) >= 0 && menorNota.compareTo(BigDecimal.valueOf(3)) >= 0) {
            return SituacaoAcademica.APRN;
        }
        return SituacaoAcademica.REC;
    }

    private static BigDecimal arredondarNota(Float nota) {
        Objects.requireNonNull(nota, "nota");
        if (!Float.isFinite(nota) || nota < 0 || nota > 10) {
            throw new IllegalArgumentException("Nota deve ser finita e estar entre 0 e 10");
        }
        return new BigDecimal(nota.toString()).setScale(1, RoundingMode.HALF_UP);
    }
}
```

`src/main/java/br/com/academico/SituacaoAcademica.java`

```java
package br.com.academico;

public enum SituacaoAcademica {
    REPF, REP, REC, APR, APRN, REMF
}
```

## Especificação

### Entradas válidas

As três notas devem ser finitas e pertencer a [0, 10]. A frequência, em porcentagem inteira já calculada sobre a base aplicável, deve pertencer a [0, 100].

### Resultados e exceções

Cada nota é arredondada para uma casa decimal com `HALF_UP`. A média aritmética dessas três notas também é arredondada para uma casa decimal com `HALF_UP`. As decisões usam os valores arredondados.

| Condição | `SituacaoAcademica` |
|---|---|
| Frequência abaixo de 75% e média menor que 3 | `REMF` — reprovado por média e faltas |
| Frequência abaixo de 75% e média de pelo menos 3 | `REPF` — reprovado por faltas |
| Frequência de pelo menos 75% e média menor que 3 | `REP` — reprovado por média |
| Frequência de pelo menos 75% e média de pelo menos 7 | `APR` — aprovado por média |
| Frequência de pelo menos 75%, média de 5 até abaixo de 7 e todas as notas de pelo menos 3 | `APRN` — aprovado por notas |
| Frequência de pelo menos 75% e demais casos com média de pelo menos 3 | `REC` — em recuperação |

Para entradas com um único argumento inválido, nulos provocam `NullPointerException` e valores fora do domínio, incluindo notas não finitas, provocam `IllegalArgumentException`.

## Análise

# Critérios de teste — academico

### Análise caixa-preta do grupo

#### Classes de equivalência

| Parâmetro ou regra | Classe de equivalência | Domínio ou condição |
|---|---|---|
| Frequência| faixa válida | Inteiros de 0 a 100|
| Frequencia| faixa inválida| Inteiros menores que 0 e maiores que 100|
| Notas| Faixa Válida | Float entre 0 e 10 |
| Notas| Faixa Inválida| Float menores que 0 e maiores que 10|
| Notas| Faixa Inválido| Números não finitos|

#### Valores-limite

| Parâmetro ou regra | Valor-limite | Classes separadas e inclusão do limite |
|---|---|---|
| Frequência| 0 | Inteiros até 0 é válido. Abaixo de 0 é inválido|
| Frequência| 100 | Inteiros até 100 é válido. Acima de 100 é inválido|
| Nota| 0 | Float até 0 é válido. Menor que 0 é inválido|
| Nota| 10 | Float até 10.0 é válido. Maior que 10.0 é inválido|

#### Tabela de decisão

|CONDIÇÕES/AÇÕES | APR-01 | APR-02 | REP-01 | REP-02 | REP-03 | REC-01 | REC-02 |
|---|---|---|---|---|---|---|---|
|FREQUÊNCIA >= 75%? | Sim | Sim | Sim | Não | Não | Sim | Sim|
|FREQUÊNCIA<75%? | Não | Não | Não | Sim | Sim | Não | Não|
|MÉDIA >= 7? | Sim | Não | Não | Não | Não | Não | Não|
|MÉDIA >= 5 e<7? | Não | Sim | Não | Não | Não | Sim | Não|
|MÉDIA >= 3 e<5? | Não | Não | Não | Sim | Não | Não | Sim|
|MÉDIA<3? | Não | Não | Sim | Não | Sim | Não | Não|
|Pelo menos uma nota<3? | Não | Não | Não garantido | Não garantido | Não garantido | Sim | Não garantido|
|Atribuído APR | X | --- | --- | --- | --- | --- | ---|
|Atribuído APMN | --- | X | --- | --- | --- | --- | ---|
|Atribuído REP | --- | --- | X | --- | --- | --- | ---|
|Atribuído REPF | --- | --- | --- | X | --- | --- | ---|
|Atribuído REMF | --- | --- | --- | --- | X | --- | ---|
|Atribuído REC | --- | --- | --- | --- | --- | X | X|

### Análise caixa-branca do grupo

| Método ou trecho | Decisão, condição ou caminho | Obrigação de cobertura |
|---|---|---|
| consolidarParcialmente, linha 24| Verifica se o valor da frequÊncia é inválido| Se for inválido, ThrowIllegalArgument. Se não, ignora. |
| consolidarParcialmente, linha 34| Verifica se a média for menor que 3, e se for, verifica se é reprovado por média ou por média e falta| Retorna REMF se por média e falta, REP se por média Se não for menor que 3, ignora.|
| consolidarParcialmente, linha 37| Verifica se a frequencia é menor que 75| Se for menor, retorna REPF, se for maior, ignora|
| consolidarParcialmente, linha 40| Verifica se a média é maior ou igual a 7| Se verdadeiro, retorna APR, se não, ignora|
| consolidarParcialmente, linha 44| Verifica se a média está > 5 e a menor nota é > 3| Se verdadeiro, retorna APRN, se falso, ignora. |
| consolidarParcialmente | Todas as condicionais foram ignoradas | Retorna REC.
| arredondarNota | Verifica se a nota ou média possuem mais que duas casas decimais após a vírgula | Arredonda para cima  para a primeira casa decimal após a vírgula|
| arredondarNota, linha 52| Verifica a validade da nota, no caso se ela é um número finito e entre 0 e 10| Se for inválido, ThrowIllegalArgument, se não, ignora.|
