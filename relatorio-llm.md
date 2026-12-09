# Relatório da atividade com LLMs

Substituam os campos entre colchetes. Preservem os títulos, os nomes dos perfis e as colunas. Usem `ND` para dado indisponível, com justificativa, e `0` para contagem efetivamente igual a zero.

## Identificação e ambiente

- Integrantes: Gustavo Fernando Nicacio da Silva, Ian Silva cruz de Medeiros e Joao Pereira da Costa Neto
- artifactId: GustavoFernando-IanSilva-JoaoPereira
- Java: 25
- Maven: Apache Maven 3.9.16
- Sistema operacional: Linux/Windows

## Reprodução das consultas por API

- Configuração oficial: Groq Free, `openai/gpt-oss-120b`
- Python: 3
- Plano congelado: [manifesto](plano-llm/manifesto.json)
- Ordem, tentativas e metadados: [log da API](evidencias/eventos.jsonl)
- Comando utilizado: `python3 scripts/gerar_testes_llm.py gerar`
- Instruções de acesso, validação e reprodução: [guia do projeto](docs/consulta-llm.md)
- Incidentes e desvios observados:
  - Todas as respostas finais foram HTTP 200, mas 11 dos 12 perfis passaram por HTTP 429 (limite de cota de token do Groq) antes de conseguir
  - 6 perfis tiveram teste com falha ou erro, e por isso o verify parou e JaCoCo, PIT e tsDetect não rodaram.
  
## Análises anteriores às consultas

Arquivos com as classes de equivalência, os valores-limite e as tabelas de decisão.

- [Aluguel](analises/aluguel.md)
- [Pôquer](analises/poquer.md)
- [Acadêmico](analises/academico.md)

## Execuções e evidências

| Perfil | Comando executado | Resultado da execução e justificativa, se necessário | Registro |
|---|---|---|---|
| aluguel-completa | `.\mvnw.cmd "-Paluguel-completa,medir,tsdetect" verify > evidencias\aluguel-completa\execucao.log 2>&1` | OK | [registro](evidencias/aluguel-completa/registro.md) |
| aluguel-sem-codigo | `.\mvnw.cmd "-Paluguel-sem-codigo,medir,tsdetect" verify > evidencias\aluguel-sem-codigo\execucao.log 2>&1` | OK | [registro](evidencias/aluguel-sem-codigo/registro.md) |
| aluguel-sem-especificacao | `.\mvnw.cmd "-Paluguel-sem-especificacao,medir,tsdetect" verify > evidencias\aluguel-sem-especificacao\execucao.log 2>&1` | OK | [registro](evidencias/aluguel-sem-especificacao/registro.md) |
| aluguel-sem-analise | `.\mvnw.cmd "-Paluguel-sem-analise,medir,tsdetect" verify > evidencias\aluguel-sem-analise\execucao.log 2>&1` | OK | [registro](evidencias/aluguel-sem-analise/registro.md) |
| poquer-completa | `.\mvnw.cmd "-Ppoquer-completa,medir,tsdetect" verify > evidencias\poquer-completa\execucao.log 2>&1` | OK | [registro](evidencias/poquer-completa/registro.md) |
| poquer-sem-codigo | `.\mvnw.cmd "-Ppoquer-sem-codigo,medir,tsdetect" verify > evidencias\poquer-sem-codigo\execucao.log 2>&1` | OK | [registro](evidencias/poquer-sem-codigo/registro.md) |
| poquer-sem-especificacao | `.\mvnw.cmd "-Ppoquer-sem-especificacao,medir,tsdetect" verify > evidencias\poquer-sem-especificacao\execucao.log 2>&1` | OK | [registro](evidencias/poquer-sem-especificacao/registro.md) |
| poquer-sem-analise | `.\mvnw.cmd "-Ppoquer-sem-analise,medir,tsdetect" verify > evidencias\poquer-sem-analise\execucao.log 2>&1` | OK | [registro](evidencias/poquer-sem-analise/registro.md) |
| academico-completa | `.\mvnw.cmd "-Pacademico-completa,medir,tsdetect" verify > evidencias\academico-completa\execucao.log 2>&1` | OK | [registro](evidencias/academico-completa/registro.md) |
| academico-sem-codigo | `.\mvnw.cmd "-Pacademico-sem-codigo,medir,tsdetect" verify > evidencias\academico-sem-codigo\execucao.log 2>&1` | OK | [registro](evidencias/academico-sem-codigo/registro.md) |
| academico-sem-especificacao | `.\mvnw.cmd "-Pacademico-sem-especificacao,medir,tsdetect" verify > evidencias\academico-sem-especificacao\execucao.log 2>&1` | OK | [registro](evidencias/academico-sem-especificacao/registro.md) |
| academico-sem-analise | `.\mvnw.cmd "-Pacademico-sem-analise,medir,tsdetect" verify > evidencias\academico-sem-analise\execucao.log 2>&1` | OK | [registro](evidencias/academico-sem-analise/registro.md) |

## Métricas por perfil

Em testes executados, registrem o total do Surefire e informem falhas, erros e ignorados nas colunas próprias. Em exclusões, contem os testes removidos antes da execução. Para linhas e ramos, usem o contador da classe principal no XML JaCoCo. Para mutação, contem apenas `KILLED` como mortos e incluam todos os mutantes reportados no denominador. Em outros estados, discriminem os nomes e as contagens.

| Perfil | Testes no Surefire | Falhas | Erros | Ignorados | Exclusões | Linhas cobertas/total | Ramos cobertos/total | KILLED/total | SURVIVED | NO_COVERAGE | TIMED_OUT | Outros estados |
|---|---:|---:|---:|---:|---|---|---|--------------|---|--|---|---|
| aluguel-completa | 28 | 0 | 1 | 0 | 0 | ND | ND | ND           | ND | ND | ND | ND |
| aluguel-sem-codigo | 24 | 0 | 0 | 0 | 0 | 54/54 | 45/48 | 35/40        | 5 | 0 | 0 | 0 |
| aluguel-sem-especificacao | 22 | 0 | 0 | 0 | 0 | 54/54 | 46/48 | 34/40        | 6 | 0 | 0 | 0 |
| aluguel-sem-analise | 16 | 0 | 0 | 0 | 0 | 52/54 | 42/48 | 32/40        | 8 | 0 | 0 | 0 |
| poquer-completa | 18 | 0 | 2 | 0 | 0 | ND | ND | ND           | ND | ND | ND | ND |
| poquer-sem-codigo | 0 | 0 | 0 | 0 | 0 | 45/45 | 45/46 | 35/36        | 1 | 0 | 0 | 0 |
| poquer-sem-especificacao | 17 | 0 | 2 | 0 | 0 | ND | ND | ND           | ND | ND | ND | ND |
| poquer-sem-analise | 19 | 0 | 2 | 0 | 0 | ND | ND | ND           | ND | ND| ND | ND |
| academico-completa | 22 | 1 | 0 | 0 | 0 | ND | ND | ND           | ND | ND | ND | ND |
| academico-sem-codigo | 25 | 0 | 0 | 0 | 0 | 22/23 | 21/22 | 20/27        | 7 | 0| 0 | 0 |
| academico-sem-especificacao | 38 | 1 | 0 | 0 | 0 | 54/54 | 46/48 | ND           | ND | ND | ND | ND |
| academico-sem-analise | 18 | 0 | 0 | 0 | 0 | 22/23 | 21/22 | 18/27        | 9 | 0 | 0 | 0 |

Nota: a respeito da falta de dados nos perfis aluguel-completa, poquer-completa, poquer-sem-especificacao, poquer-sem-analise, academico-completa e academico-sem-especificacao o `verify` ocasionava por teste com falha ou erro, então JaCoCo e PIT não rodaram (motivos nos registros de cada perfil). Nos 6 perfis medidos o PIT reportou apenas mutantes `KILLED` e `SURVIVED`, por isso `NO_COVERAGE`, `TIMED_OUT` e outros estados valem 0.
## Test smells por perfil

Usem o `summary.json` do tsDetect para registrar os métodos reconhecidos e as contagens. Listem os tipos com ocorrência positiva e indiquem a evidência. Se a medição estiver indisponível, usem `ND` e expliquem o motivo.

| Perfil | Métodos reconhecidos | Total de ocorrências | Tipos e contagens | Evidência ou justificativa de ND |
|---|---|---|---|---|
| aluguel-completa | ND | ND | ND | tsDetect não executado: `verify` interrompido pelo erro de teste `grandeNumeroDeDiarias` (ver [registro](evidencias/aluguel-completa/registro.md)) |
| aluguel-sem-codigo | 24 | 41 | Lazy Test 24; Magic Number Test 17 | [summary.json](evidencias/aluguel-sem-codigo/tsdetect/summary.json) |
| aluguel-sem-especificacao | 22 | 23 | Lazy Test 22; Magic Number Test 1 | [summary.json](evidencias/aluguel-sem-especificacao/tsdetect/summary.json) |
| aluguel-sem-analise | 16 | 16 | Lazy Test 16 | [summary.json](evidencias/aluguel-sem-analise/tsdetect/summary.json) |
| poquer-completa | ND| ND| ND | tsDetect não executado: `verify` interrompido por 2 erros de teste (`NullPointerException` fora do `assertThrows`) (ver [registro](evidencias/poquer-completa/registro.md)) |
| poquer-sem-codigo | 8 | 13 | Lazy Test 13 | [test-smells.csv](evidencias/poquer-sem-codigo/tsdetect/test-smells.csv); `summary.json` não foi gerado, valores lidos do CSV (testes em classe `@Nested`) |
| poquer-sem-especificacao | ND | ND | ND | tsDetect não executado: `verify` interrompido por 2 erros de teste (`NullPointerException` fora do `assertThrows`) (ver [registro](evidencias/poquer-sem-especificacao/registro.md)) |
| poquer-sem-analise | ND | ND | ND | tsDetect não executado: `verify` interrompido por 2 erros de teste (`elementoNulo` e `quadraPrioridadeSobreSequenciaMesmoNaipe`) (ver [registro](evidencias/poquer-sem-analise/registro.md)) |
| academico-completa | ND | ND | ND | tsDetect não executado: `verify` interrompido pela falha de `testBoundaryFrequencies[2]` (ver [registro](evidencias/academico-completa/registro.md)) |
| academico-sem-codigo | 13 | 20 | Lazy Test 13; IgnoredTest 7 | [summary.json](evidencias/academico-sem-codigo/tsdetect/summary.json) |
| academico-sem-especificacao | ND | ND | ND | tsDetect não executado: `verify` interrompido pela falha de `mediaEntre3e5FrequenciaAcima75DeveRetornarREP` (ver [registro](evidencias/academico-sem-especificacao/registro.md)) |
| academico-sem-analise | 13| 17 | Lazy Test 13; Assertion Roulette 4 | [summary.json](evidencias/academico-sem-analise/tsdetect/summary.json) |

## Comparação entre condições

Calculem Completa menos cada ablação a partir das frações e arredondem apenas o resultado. Justifiquem `ND` quando a comparação estiver indisponível.

| Funcionalidade | Comparação | Δ linhas (pp) | Δ ramos (pp) | Δ mutação (pp) | Justificativa para ND |
|---|---|---|---|---|---|
| aluguel | Completa − Sem código | {ND} | {ND} | {ND} | aluguel-completa não foi medida (`verify` interrompido pelo erro de `grandeNumeroDeDiarias`) |
| aluguel | Completa − Sem especificação | {ND} | {ND} | {ND} | aluguel-completa não foi medida (`verify` interrompido pelo erro de `grandeNumeroDeDiarias`) |
| aluguel | Completa − Sem análise | {ND} | {ND} | {ND} | aluguel-completa não foi medida (`verify` interrompido pelo erro de `grandeNumeroDeDiarias`) |
| poquer | Completa − Sem código | {ND} | {ND} | {ND} | poquer-completa não foi medida (`verify` interrompido por 2 erros de teste) |
| poquer | Completa − Sem especificação | {ND} | {ND} | {ND} | poquer-completa e poquer-sem-especificacao não foram medidas (`verify` interrompido por erros de teste) |
| poquer | Completa − Sem análise | {ND} | {ND} | {ND} | poquer-completa e poquer-sem-analise não foram medidas (`verify` interrompido por erros de teste) |
| academico | Completa − Sem código | {ND} | {ND} | {ND} | academico-completa não foi medida (`verify` interrompido pela falha de `testBoundaryFrequencies[2]`) |
| academico | Completa − Sem especificação | {ND} | {ND} | {ND} | academico-complet e academico-sem-especificacao não foram medidas (`verify` interrompido por falha de teste) |
| academico | Completa − Sem análise | {ND} | {ND} | {ND} | academico-completa não foi medida (`verify` interrompido pela falha de `testBoundaryFrequencies[2]`) |


## Discussão

## Ponto de vista do grupo

A LLM conseguiu analisar os prompts gerados de forma consistente, mas parece ter falhado em criar uma suíte de testes que consiga ser verificado pelas ferramentas quando se tratatava da Suíte Completa. Isso pode mostrar que a LLM específica pode não ter conseguido lidar com o alto nível de contexto dos prompts que possuem todas as informações necessárias para criar a suíte, mas pôde inferir uma forma de fazer funcionar nos prompts com ablação.

Sobre os testes das suítes, um ponto interessante é que o único teste do Poquer que conseguiu passar pelas suítes foi o Sem código. Isso levanta a hipótese de que o exemplo base de código para essa funcionalidade interferiu o suficiente na análise da LLM para que ela criasse uma suítes de testes não otimizadas que não passaram pelas ferramentas.

No geral, a conclusão do grupo é que a LLM, apesar de ser capaz de realizar as análises, sofreu principalmente com o excesso de contexto necessário para poder gerar as suítes de forma que passassem nos testes das ferramentas que utilizamos.

## 0 - Discussão acerca das evidências

Rascunho com base nas 12 execuções de `evidencias.zip` (prompts, respostas do LLM, Surefire, JaCoCo, PIT, tsDetect e registros). Os oráculos contestados foram conferidos executando as classes da especificação, e as propostas de revisão passam nessa execução.

## 0.1 Ressalvas que condicionam a comparação

- Há **uma geração por perfil**, todas com `gpt-oss-120b`, `temperature 0`, `reasoning_effort low` e 4096 tokens (`plano.json`). Diferenças pequenas podem ser ruído.
- **6 dos 12 perfis não têm JaCoCo, PIT nem tsDetect.** Ao menos um teste falhou e o Maven parou em `BUILD FAILURE` no Surefire (`aluguel-completa/execucao.log`). As três suítes "completas" estão nesse grupo. Logo, as métricas não permitem afirmar que "completa" é a melhor.
- Os seis testes que falham são **defeitos do próprio teste**, não do código sob teste (seção 5).
- Onde falta métrica, a observação é leitura do código e não medição.

## 1. Quadro lado a lado

| Func. | Suíte | Execuções | Resultado | JaCoCo (instr./ramos) | PIT (mortos/total) | tsDetect |
|---|---|---|---|---|---|---|
| Aluguel | Completa | 28 | 1 erro (`grandeNumeroDeDiarias`) | n/d | n/d | n/d |
| | Sem código | 24 | verde | 100% / 93,8% | 35/40 (87,5%) | 41 (Magic Number 17) |
| | Sem especificação | 22 | verde | 100% / 95,8% | 34/40 (85,0%) | 23 (Magic Number 1) |
| | Sem análise | 16 | verde | 96,0% / 87,5% | 32/40 (80,0%) | 16 |
| Pôquer | Completa | 18 | 2 erros | n/d | n/d | n/d |
| | Sem código | 18 | verde | 100% / 97,8% | 35/36 (97,2%) | 13 (só Lazy Test) |
| | Sem especificação | 17 | 2 erros | n/d | n/d | n/d |
| | Sem análise | 19 | 2 erros | n/d | n/d | n/d |
| Acadêmico | Completa | 22 | 1 falha (`testBoundaryFrequencies[2]`) | n/d | n/d | n/d |
| | Sem código | 25 | verde | 97,4% / 95,5% | 20/27 (74,1%) | 20 (Lazy 13, Ignored 7) |
| | Sem especificação | 38 | 1 falha (`mediaEntre3e5FrequenciaAcima75DeveRetornarREP`) | n/d | n/d | n/d |
| | Sem análise | 18 | verde | 97,4% / 95,5% | 18/27 (66,7%) | 17 (Lazy 13, Assertion Roulette 4) |

Um padrão que vale discutir, com cautela por causa do n=1:

- As três suítes **sem código** foram as únicas 3/3 verdes.
- As três **completas** foram 0/3.
- Com o código à vista, o modelo tentou casos mais sofisticados (estouro de `long`, reflexão, fronteiras) e errou neles.

## 2. Aluguel

**Completa.** Os `@DisplayName` seguem os IDs da análise: VAL-01…04, DUR-01…04, FID-02/04/05/06, KM-01…04, SEG-01…03, ATR-01…04 e TOT-01. Há também `combinacaoDuracaoEFidelidade` (FID-08: SUV, 6 diárias, OURO → R$ 1.436,40). O único erro tem **dois defeitos independentes**:

- `(int) km`, com `km = 100L * 30_000_000`, estoura e vira −1.294.967.296. O código lança `IllegalArgumentException` ("Quilometragem rodada não pode ser negativa", `SuiteCompleta.java:270`).
- O esperado é `180 * diárias`, ignorando o desconto de 15%. Com 21.474.837 diárias, o valor real é 3.285.650.061,00 e o oráculo exigiria 3.865.470.660,00. Corrigir só o estouro não bastaria.

A análise do grupo pedia justamente "quilometragem baixa" nesse caso. O modelo contrariou a instrução.

**Lacunas observadas na completa** (leitura do código, sem PIT):

- `INTERMEDIARIO` só aparece no teste que falha, então a diária de R$ 180 nunca é validada por teste verde.
- Nenhum atraso é combinado com desconto de duração, embora a análise peça isso para separar diária bruta de diária com desconto.
- Faltam FID-03 (PRATA com menos de 7 diárias) e FID-07 (OURO com atraso anterior).
- Os IDs derivam: no teste, `ATR-03` é "3 horas" e `ATR-04` é "≥4 h", mas na análise ATR-03 é "≥4 h" e ATR-04 não existe.

**Sem código.** Tem `casoComplexo` (SUV, OURO, 5 diárias, 620 km, 3 h, COMPLETO → 1.710,00), que distingue diária bruta de com desconto. O par `descontoDezPorCentoComFidelidadePrata` (718,20) × `fidelidadeAnuladaPorAtrasoAnterior` (756,00) varia uma condição por vez, como a análise pede. O teste `grandeNumeroDeDiariasSemOverflow` está correto: usa km 0 e esperado de 7.140.000.000,00.

**Sem especificação.** Herda os IDs da análise (por exemplo "DUR-03 + FID-02"). O teste `deveCalcularComNumeroDeDiariasMuitoGrande` usa 300.000 diárias, e 100 × 300.000 = 3×10⁷, que não estoura `int`. Esse teste não distingue `long` de `int`. O caso `retornoComEscalaCorreta` chama `resultado.roundingMode()`, método que **não existe** em `BigDecimal` (confirmado no JDK 21).

**Sem análise.** O JaCoCo mostra duas linhas sem cobertura: a **74** (desconto de 15%) e a **136** (seguro COMPLETO). As linhas 68, 83, 87 e 130 ficam parciais. O PIT ainda sobrevive em 141 e 145, porque só se testaram 2 h e 4 h de atraso, nunca 1 h nem 3 h.

**Efeito da análise.** Ela ampliou a cobertura de categorias. Os ramos caíram de 93,8–95,8% (com análise) para 87,5% (sem análise), e o PIT de 85–87,5% para 80%. Ela **não transferiu os pares de fronteira**. Os mutantes das linhas 64 (`≤6`), 68 (`≤14`), 103, 110 (`≤100`) e 114 (`≤300`) sobrevivem em todas as três suítes verdes, embora a análise liste esses pares. O mutante da linha 103 é equivalente: com excedente 0, o custo é 0 nos dois caminhos (240,00). Descontando-o, os escores seriam 89,7%, 87,2% e 82,1%. A análise deveria avisar que "excedente 0 e 1" não mata esse mutante.

Sem código e sem especificação ficaram próximos. Isso sugere que a análise carrega as regras da especificação e é parcialmente redundante com ela (hipótese).

## 3. Pôquer

**Defeito comum.** Cinco testes de três suítes constroem a lista com `List.of(..., null, ...)` **fora** do lambda do `assertThrows`. O NPE nasce na montagem do teste e o JUnit registra *erro*, não sucesso. Os casos são:

- `deveLancarNullPointerExceptionQuandoAlgumValorEhNulo` e `…AlgumNaipeEhNulo` (completa, `SuiteCompleta.java:38` e `:48`);
- os mesmos dois na sem especificação (`:35` e `:44`);
- `elementoNulo` na sem análise (`:142`).

A suíte sem código usou `Arrays.asList`, que aceita `null`, e ficou verde. O idioma de construção não está na especificação nem na análise. Por isso o efeito da análise aqui não é separável.

**Sem análise.** Tem um segundo erro, `quadraPrioridadeSobreSequenciaMesmoNaipe`. Ele monta quatro ÁS de COPAS, o que repete cartas (`Mao.java:22`). Uma quadra com sequência do mesmo naipe é **combinação infactível**, e a análise deveria registrá-la como tal.

**Sem código (única verde).** Tem JaCoCo 100% das instruções e PIT com 1 sobrevivente. O mutante da linha 15 (`RemoveConditional_EQUAL_ELSE`) mostra que `naipes.size() != 5` nunca é a única condição verdadeira, porque o teste usa listas de tamanho 3 nas duas. É também a única suíte com a quebra Rei→Ás, em `deveNaoClassificarSequenciaComAsNoMeio` (Q‑K‑A‑2‑3 com naipes mistos → `CARTA_ALTA`).

**Ás baixo (A‑2‑3‑4‑5).** O caso aparece em `sequenciaBaixaComAsNoInicio` (completa), `sequenciaBaixaA2345` (sem análise) e `deveClassificarSequenciaBaixaComAs` (sem código). Ele **não** aparece na sem especificação. Isso mostra que o texto da especificação teve efeito, e não a análise, que não menciona o Ás baixo.

**Lacunas comuns a todas as suítes** (validadas executando `Mao`):

- A‑2‑3‑4‑5 do mesmo naipe → `SEQUENCIA_DO_MESMO_NAIPE`.
- Q‑K‑A‑2‑3 do mesmo naipe → `CINCO_DO_MESMO_NAIPE` (não `CARTA_ALTA`).
- 10‑J‑Q‑K‑A com naipes mistos → `SEQUENCIA`. Só a completa tem esse caso (`sequenciaAltaComAsNoFimMasNaipeDiferente`).

## 4. Acadêmico

**Falhas de oráculo.**

- Na completa, `testBoundaryFrequencies[2]` usa a linha `"75, 3.0,3.0,3.0, REP"` e o resultado é `REC`. A média 3,0 não é menor que 3, e a especificação manda `REC` para "demais casos com média ≥ 3". O comentário do próprio teste ("média =3, não >=7 nem >=5") já implica `REC`.
- Na sem especificação, `mediaEntre3e5FrequenciaAcima75DeveRetornarREP` (3, 4, 4, freq 80 → média 3,7) espera `REP` e obtém `REC`. A confusão REP/REC é a mesma nos dois casos.

**Fronteiras e PIT.** A sem análise (18 testes) tem PIT de 66,7%. A sem código (25 testes) tem 74,1%.

- As duas sobrevivem nas linhas 24 e 52, ou seja, nunca testam freq 0 e 100 nem nota 0 e 10.
- A sem análise sobrevive também em 35, 37 e 40, porque só usa freq 70 e 80 e nunca média 7,0 exata.
- A sem código mata 37 e 40 com as linhas `…,74,REPF` / `…,75,REP` e `7.0,7.0,7.0,80,APR`.

**Ramo `menorNota`.** O JaCoCo marca a linha 44 como parcial nas duas suítes. O ramo `média ≥ 5 && menorNota < 3` nunca é exercitado, apesar dos nomes:

- `rec_quandoMediaEntre5E7MasAlgumaNotaMenorQue3` usa (5, 5, 2,9), com média 4,3.
- `testRecNotaMenor3` (completa) usa (2,9, 5,5, 6,0), com média 4,8.

O `REC` ocorre porque a média é menor que 5, não por causa da nota. Só a sem especificação acerta, por acaso, com (2,9, 6, 6): a média arredonda de 4,9667 para 5,0.

**Efeito da análise.** Entre as suítes com análise, a completa (`testNotaLimits`, freq 0/100) e a sem especificação (`limiteInferior/SuperiorNotaValido`) trazem os limites de nota e frequência. A sem código não os traz. Sem PIT para as duas primeiras, isso é só leitura do código.

## 5. A análise do grupo também tem imprecisões que o LLM pode herdar

| Análise | Problema | Correção |
|---|---|---|
| Acadêmico, caixa-branca | Diz "média > 5 e menor nota > 3"; o código usa `>= 5` e `>= 3` | Usar `≥` e acrescentar as fronteiras 4,9/5,0 e 2,9/3,0 |
| Acadêmico, tabela de decisão | Colunas "REP-02/REP-03" designam REPF/REMF; "APMN" | Renomear para os valores do enum |
| Acadêmico, classes | Nulos ficam fora das classes de equivalência | Incluir `null` para nota e frequência |
| Acadêmico, arredondamento | Descrito como "mais de duas casas… para cima" | `HALF_UP` a uma casa; incluir empates (2,95; 7,05) |
| Pôquer, REG-01 | "Entrada é 10‑J‑Q‑K‑A", sem "mesmo naipe" | Acrescentar "do mesmo naipe" |
| Pôquer, sequências | Sem Ás baixo nem quebra Rei→Ás | Criar as classes e os casos A‑2‑3‑4‑5 e Q‑K‑A‑2‑3 |
| Pôquer, caixa-branca | Não cobre o construtor (linhas 15 e 21) | Incluir os dois operandos do `||` da linha 15 |
| Pôquer, combinações | Não lista as infactíveis | Registrar quadra com mesmo naipe como infactível |
| Aluguel, linha 103 | "Excedente 0 e 1" não mata o mutante | Marcar como equivalente |

## 6. Test smells mais relevantes

| Smell | Onde | Exemplo | Efeito / correção |
|---|---|---|---|
| Setup que lança antes do assert | Pôquer, 3 suítes | `List.of(AS, null, …)` fora do lambda | Vira erro. Usar `Arrays.asList` e construir dentro do lambda |
| Assertion Roulette | Acadêmico sem análise (4 métodos) | `assertThrows` + `assertEquals(msg)` sem mensagem | Remover a checagem de texto de exceção (não está na especificação) ou documentá-la |
| Magic Number Test | Aluguel sem código (17) | `assertEquals(bd(841.50), total)` | Sem análise e completa usam `new BigDecimal("…")`, igualmente "mágico", mas não é contado. O detector mede sintaxe de literal, não legibilidade |
| Lazy Test | Todas as suítes (100% dos métodos) | — | Efeito da API de método único; não discrimina suítes |
| IgnoredTest 7 | Acadêmico sem código | — | Nenhuma resposta bruta tem `@Disabled`/`@Ignore`; provável artefato do detector |
| Reflexão + `try/catch` + `fail(e)` | Acadêmico sem especificação | `getDeclaredMethod("arredondarNota")` | Acopla ao privado; testar pela API pública |
| Oráculo espelhado e código morto | Completa, sem análise e sem especificação | Helpers `rounded`/`average` nunca usados; `mediaRounded` copia o algoritmo | Remover ou derivar o esperado da especificação |
| Comentário "pensando alto" | Acadêmico sem especificação; aluguel sem especificação | 12 linhas em `caminhoDefaultDeveRetornarREC`; "`= 1964? wait compute:`" | Limpar antes de entregar |

## 7. Regras omitidas, redundâncias, oráculos fracos e revisão proposta

| Achado | Evidência | Como revisaríamos |
|---|---|---|
| Duplicatas exatas | Aluguel completa: `dur01`, `semSeguro`, `isentoZero` (mesma chamada → 120,00) | Manter uma e variar o que cada ID isola |
| Duplicatas | Pôquer sem análise: `sequenciaRealPrioridade` ≡ `sequenciaRealMesmoNaipe` | Remover |
| Duplicatas | Acadêmico sem especificação: `caminhoDefaultDeveRetornarREC` ≡ `mediaEntre5e7ComNotaMenorQue3DeveRetornarREC` | Remover |
| Sobreposição | Acadêmico sem código: 6 métodos repetem 6 das 7 linhas da matriz | Manter só a matriz |
| Oráculo fraco | Completa `testRoundingHalfUp` (2,34/2,35/2,36 → REMF); sem análise `mediaDeveSerArredondadaComHalfUp` (6,24 → APRN) e `mediaComHalfUpQuandoSomaExata` (7,05 → APR) | Passam com qualquer modo de arredondamento. Usar (2,95; 6; 6) → APRN versus (2,94; 6; 6) → REC |
| Oráculo fraco | Acadêmico: `testMultipleInvalidInputs` | A precedência entre argumentos inválidos não está na especificação (`null,5,5,101` → IAE). Remover |
| Fronteiras ausentes | Aluguel: 2/3, 6/7, 14/15 (1.512,00 × 1.530,00), 100/101, 300/301 | Um par por limite |
| Regra omitida | Aluguel: precedência NPE sobre IAE (VAL-01) | Teste com `categoria null` e diárias 0 |
| Regras omitidas | Acadêmico: média 3,0 e 7,0; 74/75; nota 0/10; freq 0/100 | Linhas abaixo |
| Regras omitidas | Pôquer: casos da seção 3 | Acrescentar e registrar infactíveis |

Revisões concretas, todas conferidas contra o código:

```java
// Pôquer: nulo dentro do lambda, lista que tolera null
List<ValorCarta> v = Arrays.asList(AS, null, TRES, QUATRO, CINCO);
assertThrows(NullPointerException.class, () -> new Mao(v, naipes));

// Aluguel: o menor estouro de int em 100*d é d = 21_474_837 (km 0); esperado = 180*d*0,85
// → 3285650061.00

// Acadêmico: freq, n1, n2, n3, esperado
// 74,3,3,3→REPF | 75,3,3,3→REC | 74,2.9,2.9,2.9→REMF | 75,2.9,2.9,2.9→REP
// 80,2.9,3,3→REC | 80,7,7,6.9→APR | 80,6.9,6.9,7→APRN
// 80,3,6,6→APRN | 80,2.9,6,6→REC | 80,2.95,6,6→APRN | 80,2.94,6,6→REC
// 0,5,5,5→REPF  | 100,7,7,7→APR | 0,0,0,0→REMF | 100,10,10,10→APR
```

## 8. Pendências nas evidências

- **Registros incompletos.** Em todos os 12 `registro.md`, o campo "Arquivos indisponíveis e motivos" ficou com o texto-modelo. Nenhum cita o teste que falhou nem a causa. Os caminhos de JaCoCo, PIT e tsDetect dos seis perfis com falha apontam para pastas inexistentes.
- **Ajustes não registrados.** Só a troca do nome da classe consta no "Histórico de ajustes". A versão executada difere da resposta bruta em pelo menos dois pontos:
  - `aluguel-sem-especificacao`: o `roundingMode()` não compila, mas o Surefire rodou os 22 testes sem erro.
  - `academico-sem-codigo`: a resposta traz `package br.com.academico.test`, mas executou como `br.com.academico`.
- **Campo "Perfil" errado.** Os registros de `poquer-sem-codigo` e `poquer-sem-especificacao` dizem "poquer-sem-analise". No de `academico-sem-analise`, o link da segunda tentativa aponta para a `001`.
- **tsDetect inconsistente em `poquer-sem-codigo`.** Reporta 8 métodos e 13 ocorrências de Lazy Test, e não há `summary.json`.
- **Decisão em aberto.** O modelo de registro prevê ajustes com justificativa. Se o protocolo permitir, corrigir os seis testes e reexecutar fecharia o buraco das métricas das suítes completas. Se não permitir, a Discussão deve assumir explicitamente que elas ficaram sem métricas.
