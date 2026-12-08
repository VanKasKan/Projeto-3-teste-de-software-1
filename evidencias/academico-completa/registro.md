# Registro de execução

Copiem este modelo como `evidencias/<perfil>/registro.md` para cada perfil. Substituam os campos entre colchetes. Usem `não exposto` para informação que a ferramenta não apresenta e `não se aplica` quando o campo não couber.

- Perfil: academico-completa
- Consulta e tentativas: [tentativas/001](tentativas/001/), [tentativas/002](tentativas/002/) e [tentativas/003/metadados.json](tentativas/003/metadados.json)
- Estado final da geração: `ok` (tentativa 003, HTTP 200, motivo de término `stop`, modelo retornado `openai/gpt-oss-120b`, 2114 tokens de prompt e 2042 de conclusão)
- Ocorrências e decisões do grupo: as tentativas 001 e 002 retornaram HTTP 429 (limite de cota da Groq), com espera de 27 s e 3 s, e o script repetiu automaticamente até a resposta 200 da tentativa 003. A execução original da suíte teve 22 testes e 1 falha (`testBoundaryFrequencies`, caso `[2]`). Por causa dela, o `verify` foi interrompido e os relatórios de JaCoCo, PIT e tsDetect não foram gerados naquela execução.

## Arquivos do perfil

| Evidência | Caminho relativo a este registro |
|---|---|
| Prompt enviado | [prompt.md](prompt.md) |
| Corpo completo da requisição enviada, com instruções de sistema quando usadas e sem credenciais | [requisicao.json](requisicao.json) |
| Respostas e metadados por tentativa | [tentativas/001/](tentativas/001), [tentativas/002/](tentativas/002), [tentativas/003/](tentativas/003) |
| Saída da execução Maven | [execucao.log](execucao.log) |
| Surefire | [surefire-reports](surefire-reports) |
| JaCoCo | `jacoco/` |
| PIT | `pit/` |
| tsDetect | `tsdetect/test-smells.csv` e `tsdetect/summary.json` |

Copiem os relatórios gerados mantendo os nomes originais. Listem abaixo os arquivos ou relatórios indisponíveis e os motivos.


## Histórico de ajustes

| Caso ou método | Situação original | Alteração ou exclusão | Motivo e regra da especificação, se aplicável |
|---|---|---|---|
| `testBoundaryFrequencies`, caso `[2]` (`75, 3.0, 3.0, 3.0`) | A IA esperava `REP` (comentário no código: "freq >=75, média =3"). A execução retornou `REC`. | Valor esperado alterado de `REP` para `REC` nesse caso. | Pela especificação, `REP` exige frequência de pelo menos 75% e média **menor que 3**. Com média igual a 3 e frequência de 75%, aplica-se "demais casos com média de pelo menos 3", que resulta em `REC`. O erro estava no oráculo da IA, e não no código de produção. |
 