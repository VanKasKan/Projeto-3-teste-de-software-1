# Registro de execução

Copiem este modelo como `evidencias/<perfil>/registro.md` para cada perfil. Substituam os campos entre colchetes. Usem `não exposto` para informação que a ferramenta não apresenta e `não se aplica` quando o campo não couber.

- Perfil: academico-completa
- Consulta e tentativas: [tentativas/001](tentativas/001/), [tentativas/002](tentativas/002/) e [tentativas/003/metadados.json](tentativas/003/metadados.json)
- Estado final da geração: `ok` (tentativa 003, HTTP 200, motivo de término `stop`, modelo retornado `openai/gpt-oss-120b`, 2114 tokens de prompt e 2042 de conclusão)
- Ocorrências e decisões do grupo: Testes ou ferramentas que não rodaram corretamente não geraram arquivos de evidencia, e o caminho no .md não leva a local nenhum.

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
| Classe principal | A classe principal era diferente do nome do arquivo | Modificado o nome da classe principal para o nome do arquivo | O Java exige que a classe principal tenha o mesmo nome que o arquivo |
