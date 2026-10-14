Autores: Janaina Sousa de Oliveira / Janaina Sousa de Oliveira

1. Analise o código-fonte e descreva problemas de integridade conceitual, ocultamento de informação, coesão e acoplamento encontrados.

    1. Integridade conceitual
        - As opções do menu não seguem um padrão, o que representa um problema de integridade conceitual.
        - 
    2. Ocultamento de informação
        - Não foi utilizado desenvolvimento em paralelo, pois a classe não oculta suas principais informações, nem modulariza funções. O que a classe usa são modificadores de acesso do tipo package private, que só é acessível pelo próprio pacote.
        -
    3. Coesão
        - No código existe apenas uma classe com multiplas funcionalidades/métodos, ou seja, não é um código modularizado.
        -
    4. Acoplamento
        - Não existe um problema claro de acoplamento, pois tem apenas uma classe. Logo, não é possível verificar dependências entre classes.
        -

2. Desenhe um diagrama de classes do código atual.

![diagram jana joão](images/biblioteca_JanaJoao.png)

3. Desenhe um outro diagrama de classes propondo uma modelagem que distribua as responsabilidades do sistema entre diferentes classes.
