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

o [comando] executado para executar os prompts foi:

`python3 scripts/gerar_testes_llm.py preparar`

`python3 scripts/gerar_testes_llm.py verificar`

`python3 scripts/gerar_testes_llm.py gerar`

*NÃO TENHO CERTEZA SOBRE A PARTE DE COMANDO EXECUTADO PQ SE FOSSE O DE GERAR, SERIA O MESMO COMANDO EM TODAS AS LINHAS*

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

Nota: a respeito da falta de dados nos perfis aluguel-completa, poquer-completa, poquer-sem-especificacao, poquer-sem-analise, academico-completa e academico-sem-especificacao o `verify` ocasionav por teste com falha ou erro, então JaCoCo e PIT não rodaram (motivos nos registros de cada perfil(FALTA ESSA PARTE)). Nos 6 perfis medidos o PIT reportou apenas mutantes `KILLED` e `SURVIVED`, por isso `NO_COVERAGE`, `TIMED_OUT` e outros estados valem 0.}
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
| aluguel | Completa − Sem código | {ND} | {ND} | {ND} | aluguel-completa nã foi medida (`verify` interrompido pelo erro de `grandeNumeroDeDiarias`) |
| aluguel | Completa − Sem especificação | {ND} | {ND} | {ND} | aluguel-completa não foi medida (`verify` interrompido pelo erro de `grandeNumeroDeDiarias`) |
| aluguel | Completa − Sem análise | {ND} | {ND} | {ND} | aluguel-completa não foi medida (`verify` interrompido pelo erro de `grandeNumeroDeDiarias`) |
| poquer | Completa − Sem código | {ND} | {ND} | {ND} | poquer-completa não foi medida (`verify` interrompido por 2 erros de teste) |
| poquer | Completa − Sem especificação | {ND} | {ND} | {ND} | poquer-completa e poquer-sem-especificacao não foram medidas (`verify` interrompido por erros de teste) |
| poquer | Completa − Sem análise | {ND} | {ND} | {ND} | poquer-completa e poquer-sem-analise não foram medidas (`verify` interrompido por erros de teste) |
| academico | Completa − Sem código | {ND} | {ND} | {ND} | academico-completa não foi medida (`verify` interrompido pela falha de `testBoundaryFrequencies[2]`) |
| academico | Completa − Sem especificação | {ND} | {ND} | {ND} | academico-complet e academico-sem-especificacao não foram medidas (`verify` interrompido por falha de teste) |
| academico | Completa − Sem análise | {ND} | {ND} | {ND} | academico-completa não foi medida (`verify` interrompido pela falha de `testBoundaryFrequencies[2]`) |


## Discussão

Para cada funcionalidade, citem IDs dos casos, métodos JUnit ou trechos das evidências. Comparem as quatro suítes lado a lado e expliquem as diferenças e o efeito da análise do grupo. Expliquem os test smells mais relevantes com exemplos das suítes. Identifiquem regras omitidas, redundâncias ou oráculos fracos quando observados e indiquem como revisariam os testes.

FALTA SINTETIZAR A DISCUSSAO,

-Academico:
-Poquer:
-Aluguel: