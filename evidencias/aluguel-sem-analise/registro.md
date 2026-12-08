# Registro de execução

Copiem este modelo como `evidencias/<perfil>/registro.md` para cada perfil. Substituam os campos entre colchetes. Usem `não exposto` para informação que a ferramenta não apresenta e `não se aplica` quando o campo não couber.

- Perfil: aluguel-sem-analise
- Consulta e tentativas: [tentativas/001](tentativas/001), [tentativas/002](tentativas/002), [tentativas/003](tentativas/003), [tentativas/004](tentativas/004)
- Estado final da geração: ok
- Ocorrências e decisões do grupo: [descrição, ou nenhuma]

## Arquivos do perfil

| Evidência | Caminho relativo a este registro                                                                         |
|---|----------------------------------------------------------------------------------------------------------|
| Prompt enviado | [prompt.md](prompt.md)                                                                                   |
| Corpo completo da requisição enviada, com instruções de sistema quando usadas e sem credenciais | [requisicao.json ](requisicao.json)                                                                      |
| Respostas e metadados por tentativa | [tentativas/001/](tentativas/001), [tentativas/002/](tentativas/002), [tentativas/003](tentativas/003), [tentativas/004](tentativas/004) |
| Saída da execução Maven | [execucao.log](execucao.log)                                                                             |
| Surefire | [surefire](surefire-reports/)                                                                            |
| JaCoCo | [jaCoCo](site/jacoco)                                                                                    |
| PIT | [pit-reports](pit-reports/)                                                                              |
| tsDetect | [tsdetect/test-smells.csv](tsdetect/summary.json) e [tsdetect/summary.json](tsdetect/test-smells.csv)    |


Copiem os relatórios gerados mantendo os nomes originais. Listem abaixo os arquivos ou relatórios indisponíveis e os motivos.

[Arquivos indisponíveis e motivos, ou nenhum.]

## Histórico de ajustes

| Caso ou método | Situação original | Alteração ou exclusão | Motivo e regra da especificação, se aplicável |
|---|---|---|---|
| [identificação] | [o que a IA gerou] | [o que mudou] | [justificativa] |

Se não houve ajustes, escrevam `Nenhum ajuste`.
