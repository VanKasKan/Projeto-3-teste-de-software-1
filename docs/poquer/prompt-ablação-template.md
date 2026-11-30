Você é especialista em testes unitários Java com JUnit 5. Use o material fornecido para projetar os casos de teste, escolher as entradas e determinar os resultados ou exceções esperados. Responda somente com o código Java completo da suíte JUnit 5, incluindo o pacote e os imports necessários. Entregue o código em texto puro, sem cercas de Markdown nem explicações.

# Classificação de mão de pôquer

## API pública

Classe `Mao` no pacote `br.com.poquer`.

```java
public Mao(java.util.List<ValorCarta> valores, java.util.List<Naipe> naipes)
public ClassificacaoMao classificar() // método de Mao
```

O enum `ValorCarta` contém `AS`, `DOIS`, `TRES`, `QUATRO`, `CINCO`, `SEIS`, `SETE`, `OITO`, `NOVE`, `DEZ`, `VALETE`, `DAMA` e `REI`. O enum `Naipe` contém `COPAS`, `OUROS`, `PAUS` e `ESPADAS`.

## Código

`src/main/java/br/com/poquer/ClassificacaoMao.java`

```java
package br.com.poquer;

public enum ClassificacaoMao {
    SEQUENCIA_REAL_DO_MESMO_NAIPE, SEQUENCIA_DO_MESMO_NAIPE, QUADRA, TRINCA_E_PAR, CINCO_DO_MESMO_NAIPE,
    SEQUENCIA, TRINCA, DOIS_PARES, UM_PAR, CARTA_ALTA
}
```

`src/main/java/br/com/poquer/Mao.java`

```java
package br.com.poquer;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Mao {
    private final List<ValorCarta> valores;
    private final List<Naipe> naipes;

    public Mao(List<ValorCarta> valores, List<Naipe> naipes) {
        this.valores = List.copyOf(valores);
        this.naipes = List.copyOf(naipes);
        if (this.valores.size() != 5 || this.naipes.size() != 5) {
            throw new IllegalArgumentException("Uma mão deve conter cinco valores e cinco naipes");
        }

        Set<Map.Entry<ValorCarta, Naipe>> cartasDistintas = new HashSet<>();
        for (int indice = 0; indice < this.valores.size(); indice++) {
            if (!cartasDistintas.add(Map.entry(this.valores.get(indice), this.naipes.get(indice)))) {
                throw new IllegalArgumentException("Uma mão deve conter cinco cartas distintas");
            }
        }
    }

    public ClassificacaoMao classificar() {
        List<Integer> valoresOrdenados = valores.stream()
                .map(ValorCarta::numero).distinct().sorted().toList();
        boolean sequenciaAltaComAs = valoresOrdenados.equals(List.of(1, 10, 11, 12, 13));
        boolean sequencia = sequenciaAltaComAs
                || (valoresOrdenados.size() == 5 && valoresOrdenados.get(4) - valoresOrdenados.get(0) == 4);
        boolean mesmoNaipe = naipes.stream().allMatch(naipe -> naipe == naipes.get(0));

        int[] frequencias = new int[14];
        for (ValorCarta valor : valores) {
            frequencias[valor.numero()]++;
        }
        int pares = 0;
        int maiorFrequencia = 0;
        for (int frequencia : frequencias) {
            if (frequencia == 2) {
                pares++;
            }
            maiorFrequencia = Math.max(maiorFrequencia, frequencia);
        }

        if (mesmoNaipe && sequenciaAltaComAs) {
            return ClassificacaoMao.SEQUENCIA_REAL_DO_MESMO_NAIPE;
        }
        if (mesmoNaipe && sequencia) {
            return ClassificacaoMao.SEQUENCIA_DO_MESMO_NAIPE;
        }
        if (maiorFrequencia == 4) {
            return ClassificacaoMao.QUADRA;
        }
        if (maiorFrequencia == 3 && pares == 1) {
            return ClassificacaoMao.TRINCA_E_PAR;
        }
        if (mesmoNaipe) {
            return ClassificacaoMao.CINCO_DO_MESMO_NAIPE;
        }
        if (sequencia) {
            return ClassificacaoMao.SEQUENCIA;
        }
        if (maiorFrequencia == 3) {
            return ClassificacaoMao.TRINCA;
        }
        if (pares == 2) {
            return ClassificacaoMao.DOIS_PARES;
        }
        if (pares == 1) {
            return ClassificacaoMao.UM_PAR;
        }
        return ClassificacaoMao.CARTA_ALTA;
    }
}
```

`src/main/java/br/com/poquer/Naipe.java`

```java
package br.com.poquer;

public enum Naipe {
    COPAS, OUROS, PAUS, ESPADAS
}
```

`src/main/java/br/com/poquer/ValorCarta.java`

```java
package br.com.poquer;

public enum ValorCarta {
    AS(1), DOIS(2), TRES(3), QUATRO(4), CINCO(5), SEIS(6), SETE(7),
    OITO(8), NOVE(9), DEZ(10), VALETE(11), DAMA(12), REI(13);

    private final int numero;

    ValorCarta(int numero) {
        this.numero = numero;
    }

    int numero() {
        return numero;
    }
}
```

## Especificação

### Entradas válidas

Passe duas listas com cinco elementos cada. `valores[i]` e `naipes[i]` formam uma carta. Os cinco pares devem ser distintos. A ordem da mão é livre, desde que valor e naipe de cada carta permaneçam juntos ao reordenar as listas.

### Resultados e exceções

Uma sequência tem cinco valores consecutivos distintos. O ás pode ocupar a primeira posição na sequência mais baixa ou a última na sequência mais alta. Em outras posições, a passagem de rei para ás quebra a sequência.

O método devolve a primeira classificação aplicável, nesta ordem de prioridade:

1. `SEQUENCIA_REAL_DO_MESMO_NAIPE` — 10–J–Q–K–A do mesmo naipe.
2. `SEQUENCIA_DO_MESMO_NAIPE` — sequência do mesmo naipe.
3. `QUADRA` — quatro cartas do mesmo valor.
4. `TRINCA_E_PAR` — três cartas de um valor e duas de outro.
5. `CINCO_DO_MESMO_NAIPE` — cinco cartas do mesmo naipe sem sequência.
6. `SEQUENCIA` — sequência com mais de um naipe.
7. `TRINCA` — três cartas do mesmo valor.
8. `DOIS_PARES` — dois pares de valores distintos.
9. `UM_PAR` — duas cartas do mesmo valor.
10. `CARTA_ALTA` — demais mãos.

Lista nula ou elemento nulo provoca `NullPointerException`. Lista com tamanho diferente de cinco ou par de valor e naipe repetido provoca `IllegalArgumentException`.

## Análise

# Critérios de teste — poquer

### Análise caixa-preta do grupo

#### Classes de equivalência

| Parâmetro ou regra | Classe de equivalência | Domínio ou condição |
|---|---|---|
| Lista com valores das cartas | Formato válido | Lista com exatamente 5 elementos do tipo ValorCarta|
| Lista com valores das cartas | Formato inválido gera IllegalArgumentException | Lista de tamanho diferente de 5 |
| Lista com valores das cartas | Formato inválido gera NullPointerException | Lista Nula ou com elemento Nulo |
| Lista com naipes das cartas | Formato válido | Lista com exatamente 5 elementos do tipo Naipe|
| Lista com naipes das cartas | Formato inválido gera IllegalArgumentException | Lista de tamanho diferente de 5 |
| Lista com naipes das cartas | Formato inválido gera NullPointerException | Lista Nula ou com elemento Nulo |
| Pares (valor, naipe) | Pares válidos | Cada par é único |
| Pares (valor, naipe) | Pares inválidos geram IllegalArgumentException | Existe ao menos 2 pares iguais |
| Sequência | É sequência | 5 cartas de valores consecutivos conforme a ordem `AS`, `DOIS`, `TRES`, `QUATRO`, `CINCO`, `SEIS`, `SETE`, `OITO`, `NOVE`, `DEZ`, `VALETE`, `DAMA` e `REI`|
| Sequência | É sequência | `DEZ`, `VALETE`, `DAMA`, `REI` e `AS` |
| Sequência | Não é sequência | Demais combinações de `AS`, `DOIS`, `TRES`, `QUATRO`, `CINCO`, `SEIS`, `SETE`, `OITO`, `NOVE`, `DEZ`, `VALETE`, `DAMA` e `REI` não inclusas em `É sequência` |
| Sequência de cartas |`SEQUENCIA_REAL_DO_MESMO_NAIPE` | mão possuí 10–J–Q–K–A do mesmo naipe |
| Sequência de cartas |`SEQUENCIA_DO_MESMO_NAIPE` | mão possuí sequência do mesmo naipe E NÃO É `SEQUENCIA_REAL_DO_MESMO_NAIPE` |
| Sequência de cartas |`QUADRA` |  mão possui quatro cartas do mesmo valor E NÃO É `SEQUENCIA_DO_MESMO_NAIPE` | 
| Sequência de cartas |`TRINCA_E_PAR` |  mão possui três cartas de um valor e duas de outro valor E NÃO É `QUADRA` |
| Sequência de cartas |`CINCO_DO_MESMO_NAIPE` |  mão possui cinco cartas do mesmo naipe sem sequência E NÃO É `TRINCA_E_PAR` |
| Sequência de cartas |`SEQUENCIA` | mão possui sequência com mais de um naipe E NÃO É`CINCO_DO_MESMO_NAIPE` |
| Sequência de cartas |`TRINCA` |  mão possui três cartas do mesmo valor E NÃO É`SEQUENCIA` |
| Sequência de cartas |`DOIS_PARES` |  mão possui dois pares de valores distintos E NÃO É`TRINCA` | 
| Sequência de cartas |`UM_PAR` | mão possui duas cartas do mesmo valor E NÃO É`DOIS_PARES` | 
| Sequência de cartas |`CARTA_ALTA` | se não for `UM_PAR` |

#### Valores-limite

| Parâmetro ou regra | Valor-limite | Classes separadas e inclusão do limite |
|---|---|---|
| Lista com valores das cartas | 5 | exatamente 5 é válido, diferente de 5 é inválido|
| Lista com naipes das cartas | 5 | exatamente 5 é válido, diferente de 5 é inválido|
| Pares (valor, naipe) distintos | 5 | exatamente 5 pares únicos é válido, menos de 5 pares únicos é inválido |
| Sequência | 5 | 5 cartas de valores consecutivos é sequência, menos de 5 não é sequência|
| Sequência de cartas :`SEQUENCIA_REAL_DO_MESMO_NAIPE` | 10–J–Q–K–A | mão com 10–J–Q–K–A é `SEQUENCIA_REAL_DO_MESMO_NAIPE`, mão sem 10–J–Q–K–A não é |
| Sequência de cartas :`SEQUENCIA_DO_MESMO_NAIPE` | sequência de 5 cartas de mesmo naipe, 10–J–Q–K–A | sequência de menos de 5 cartas do mesmo naipe não é `SEQUENCIA_DO_MESMO_NAIPE`, sequência de exatamente 5 cartas do mesmo naipe é `SEQUENCIA_DO_MESMO_NAIPE`, 10–J–Q–K–A de mesmo naipe não é `SEQUENCIA_DO_MESMO_NAIPE`|
| Sequência de cartas :`QUADRA` | 4 cartas do mesmo valor | mão possuí menos de 4 cartas do mesmo valor não é `QUADRA`, mão possui 4 caras do mesmo valor é `QUADRA`| 
| Sequência de cartas :`TRINCA_E_PAR` | A-A-B-B-B | Seja A, B valores de cartas distintos, A-A-B-B-B é `TRINCA_E_PAR`, A-B-B-B-B, A-C-B-B-B, A-A-C-B-B não é `TRINCA_E_PAR`|
| Sequência de cartas :`CINCO_DO_MESMO_NAIPE` | 5 cartas do mesmo naipe | 5 cartas do mesmo naipe sem sequência e que não é `TRINCA_E_PAR` é `CINCO_DO_MESMO_NAIPE`, menos de 5 cartas do mesmo naipe não é `CINCO_DO_MESMO_NAIPE`  |
| Sequência de cartas :`SEQUENCIA` | 5 cartas consecutivas, 2 naipes | menos de 5 cartas consecutivas com 2 ou mais naipes distintos não é `SEQUENCIA`, exatamente 5 cartas com 2 ou mais naipes distintos é `SEQUENCIA`, exatamente 5 cartas com 1 único naipe não é `SEQUENCIA`|
| Sequência de cartas :`TRINCA` | A-B-C-C-C | Seja A,B,C valores distintos, A-A-C-C-C não é `TRINCA`, A-B-C-C-C é `TRINCA`, A-B-B-C-C não é `TRINCA` |
| Sequência de cartas :`DOIS_PARES` | A-A-B-B-C | Seja A, B, C, D valores distintos A-A-B-B-B não é `DOIS_PARES`, A-A-B-B-C é `DOIS_PARES`, A-A-B-C-D não é `DOIS_PARES`| 
| Sequência de cartas :`UM_PAR` | A-A-B-C-D | Seja A,B,C,D,E valores distintos A-B-C-D-E não é `UM_PAR`, A-A-B-C-D é `UM_PAR`, A-A-B-B-C não é `UM_PAR` | 

#### Tabela de decisão

| Regra | Combinação de condições | Ação prevista na especificação |
|---|---|---|
| EXC-01 | Lista nula ou elemento nulo | retorna NullPointerException |
| EXC-02 | Lista de valores ou naipes tem tamanho diferente de 5 | retorna IllegalArgumentException |
| EXC-03 | Entrada tem 01 par valor,naipe repetido | gera exceção |
| REG-01 | Entrada é 10–J–Q–K–A | classifica como `SEQUENCIA_REAL_DO_MESMO_NAIPE`|
| REG-02 |  mão possuí sequência do mesmo naipe E NÃO É `SEQUENCIA_REAL_DO_MESMO_NAIPE`| classifica como `SEQUENCIA_DO_MESMO_NAIPE` |
| REG-03 | mão possui quatro cartas do mesmo valor E NÃO É `SEQUENCIA_DO_MESMO_NAIPE` | classifica como `QUADRA` |
| REG-04 | mão possui três cartas de um valor e duas de outro valor E NÃO É `QUADRA` | classifica como `TRINCA_E_PAR` |
| REG-05 | mão possui cinco cartas do mesmo naipe sem sequência E NÃO É `TRINCA_E_PAR` | classifica como `CINCO_DO_MESMO_NAIPE` |
| REG-06 | mão possui sequência com mais de um naipe E NÃO É`CINCO_DO_MESMO_NAIPE` | classifica como `SEQUENCIA` |
| REG-07 | mão possui três cartas do mesmo valor E NÃO É`SEQUENCIA`| classifica como `TRINCA` |
| REG-08 | mão possui dois pares de valores distintos E NÃO É`TRINCA` | classifica como `DOIS_PARES` |
| REG-09 | mão possui duas cartas do mesmo valor E NÃO É`DOIS_PARES` | classifica como `UM_PAR`|
| REG-10 | mão não é `UM_PAR` | classifica como `CARTA_ALTA`| 

### Análise caixa-branca do grupo

| Método ou trecho | Decisão, condição ou caminho | Obrigação de cobertura |
|---|---|---|
|classificar, linha55| Verifica se cartas tem o mesmo naipe e se formam uma sequência alta com Às | Se verdadeiro, classifica como `SEQUENCIA_REAL_DO_MESMO_NAIPE`, se falso ignora |
|classificar, linha58| Verifica se cartas tem o mesmo naipe e se formam uma sequência | Se verdadeiro classifica como `SEQUENCIA_DO_MESMO_NAIPE`, se falso ignora |
|classificar, linha61| Verifica se algum valor de carta se repete exatamente 4 vezes | Se verdadeiro classifica como `QUADRA`, se falso ignora |
|classificar, linha64| Verifica se algum valor de carta se repete exatamente 3 vezes e se algum outro valor se repete exatamente 2 vezes | Se verdadeiro classifica como `TRINCA_E_PAR`, se falso ignora |
|classificar, linha67| Verifica se as 5 cartas são do mesmo naipe | Se verdadeiro classifica como `CINCO_DO_MESMO_NAIPE` , se falso ignora |
|classificar, linha70| Verifica se as cartas formam uma sequência | Se verdadeiro classifica como `SEQUENCIA`, se falso ignora |
|classificar, linha73| Verifica se algum valor de carta se repete exatamente 3 vezes | Se verdadeiro classifica como `TRINCA`, se falso ignora |
|classificar, linha76| Verifica se há 02 valores distintos, os quais se cada um se repete exatamente 2 vezes nas cartas | Se verdadeiro classifica como `DOIS_PARES`, se falso ignora |
|classificar, linha79| Verifica se algum valor de carta se repete exatamente 2 vezes | Se verdadeiro classifica como `UM_PARES`, se falso classifica como `CARTA_ALTA` |

| Método ou trecho | Decisão, condição ou caminho | Obrigação de cobertura |
|---|---|---|
| [método ou referência ao trecho] | [descrição estrutural] | [resultados, ramos ou caminhos a exercitar] |
