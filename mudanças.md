Códigos do Academico:

Todos os testes vieram com os @Nested e o Suite Sem Codigo estava com um ".test" nos imports que apontava erro. Nenhum outro código teve esse .test. Todos foram retirados o @Nested e Inseridos um display name para cada teste, utilizando uma LLM para agilizar o processo, mas estritamente não mudando o código dos testes em si. Além disso foi retirado também o .test.

Códigos do Aluguel:

Todos os testes, exceto Suite Sem Especificação vieram com os @Nested. Todos foram retirados o @Nested e Inseridos um display name para cada teste, utilizando uma LLM para agilizar o processo, mas estritamente não mudando o código dos testes em si. Em Suite Sem Especificação, veio uma linha que fazia comparação com RoundingMode num Big Decimal, que não é possível realizar, então foi retirado do teste já que não agregava valor.

Códigos do Poquer:

Todos os testes vieram com os @Nested. Todos foram retirados o @Nested e Inseridos um display name para cada teste, utilizando uma LLM para agilizar o processo, mas estritamente não mudando o código dos testes em si.