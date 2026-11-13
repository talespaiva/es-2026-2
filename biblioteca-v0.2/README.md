# Atividade prática — MVC, parte 1: Visão e Controlador

Aplique a arquitetura Model-View-Controller ao sistema de biblioteca. O ponto de partida é a versão **v0.2**, resultado da atividade de princípios de projeto. Nela, `Biblioteca`, `Caixa`, `Livro`, `Usuario` (e subclasses) e `Emprestimo` já formam o **modelo**: guardam os dados e aplicam as regras sem fazer entrada/saída. A classe `Menu`, porém, acumula dois papéis: lê o teclado e imprime na tela (**visão**) e decide o que fazer com cada opção, chamando o modelo (**controlador**).

Entrega: o link do repositório com o código na lista abaixo:

- Integrante(s): Francisco e Noemi
  - Link do repositório: https://github.com/Noemi-Danfa/es-2026-2-main--3- 

- Integrante(s): Wesley, Marcelino
  - Link do repositório: https://github.com/srwesleyramos/es-2026-2-library

- Integrante(s): Janaina, João Gabriel
  - Link do repositório: https://github.com/janasoliv/es-git-2026-2-JanainaOliveira
  
# 11/11/2026

## Exercício 0 — Preparação e caracterização

1. Copie a pasta `biblioteca-v0.2` deste repositório para o seu repositório.

2. Em um prompt de comando nesta pasta, compile e rode o roteiro, guardando a saída:

   ```powershell
   $arquivosJava = @((Get-ChildItem src -Filter *.java).FullName)
   javac -encoding UTF-8 -d out $arquivosJava
   Get-Content entrada.txt | java -cp out Main > saida-antes.txt
   ```

3. Abra `saida-antes.txt` e confira se ela contém a linha `[ID 4] - Dora [servidor]` e a linha `Total de multas arrecadadas: R$ -1.0`.
4. Faça o primeiro commit (sem a pasta `out/`): `git add src entrada.txt saida-antes.txt` e `git commit -m "Ponto de partida v0.2"`.

**Como verificar cada exercício:** depois de cada mudança, compile e rode de novo, gerando `saida-depois.txt`, e compare:

```powershell
$arquivosJava = @((Get-ChildItem src -Filter *.java).FullName)
javac -encoding UTF-8 -d out $arquivosJava
Get-Content entrada.txt | java -cp out Main > saida-depois.txt
Compare-Object (Get-Content saida-antes.txt) (Get-Content saida-depois.txt)
```

Se `Compare-Object` não imprimir nada, as saídas são idênticas. Nesta parte, todos os exercícios mudam a estrutura do código, não o comportamento: a comparação deve ficar vazia em todos eles.

## Exercício 1 — Visão: saídas

**Problema na v0.2:** `Menu` imprime diretamente com `System.out` e também decide o que mostrar. No MVC, as classes de **visão** cuidam da interação com o usuário (exibir dados e ler entradas) e não decidem o fluxo do programa. Comece levando as saídas para uma classe de visão.

**Passos:**

1. Crie `src/ConsoleView.java` (com `import java.util.List;`) e os métodos públicos abaixo:
   - `mostrarOpcoes()`: recebe o corpo atual de `Menu.imprimirOpcoes()`, sem alterações;
   - `mostrarMensagem(String mensagem)`: imprime a mensagem com `System.out.println`;
   - `mostrarLivros(List<Livro> livros)`: recebe o laço `for` de `Menu.listarLivros()`, percorrendo o parâmetro `livros`;
   - `mostrarUsuarios(List<Usuario> usuarios)`: recebe o laço `for` de `Menu.listarUsuarios()`, percorrendo o parâmetro `usuarios`;
   - `mostrarTotalMultas(double total)`: imprime `"Total de multas arrecadadas: R$ " + total`.
2. Em `Menu`, crie o atributo `private final ConsoleView view = new ConsoleView();`.
3. Em `Menu`, faça as substituições:
   - a chamada `imprimirOpcoes()` por `view.mostrarOpcoes()`;
   - as chamadas `listarLivros()` e `listarUsuarios()` por `view.mostrarLivros(consulta.getLivros())` e `view.mostrarUsuarios(consulta.getUsuarios())`;
   - a impressão da opção 5 por `view.mostrarTotalMultas(consulta.getTotalMultasArrecadadas())`;
   - cada `System.out.println(...)` restante por `view.mostrarMensagem(...)`, mantendo o mesmo argumento.
4. Apague de `Menu` os métodos `imprimirOpcoes`, `listarLivros` e `listarUsuarios`, que ficaram sem uso.
5. Busque `System.out` em `Menu.java`. Resultado esperado: uma única ocorrência, `System.out.print(rotulo);`, dentro de `lerInteiro`. Ela pertence à leitura e será tratada no Exercício 2.

**Verificação:** compile, rode o roteiro e compare. Resultado esperado: nenhuma diferença.

**Commit:** `Ex1: saidas na ConsoleView`. Troque o driver.

## Exercício 2 — Visão: entradas

**Problema:** `Menu` ainda usa `Scanner` para ler o teclado. Ler a entrada do usuário também é papel da visão.

**Passos:**

1. Mova o atributo `private final Scanner sc = new Scanner(System.in);` de `Menu` para `ConsoleView`, junto com `import java.util.Scanner;`.
2. Mova o método `lerInteiro(String rotulo)` de `Menu` para `ConsoleView` e torne-o `public`.
3. Em `ConsoleView`, crie o método que lê a opção do menu. A leitura da linha fica fora do `try`, como no `Menu` original:

   ```java
   // Devolve null quando a linha nao e um numero inteiro.
   public Integer lerOpcao() {
       String linha = sc.nextLine();
       try {
           return Integer.parseInt(linha);
       } catch (Exception e) {
           return null;
       }
   }
   ```

4. Em `Menu.executar`, substitua o trecho entre `view.mostrarOpcoes();` e o primeiro `if (opcao == 1)` por:

   ```java
   Integer lida = view.lerOpcao();
   if (lida == null) {
       view.mostrarMensagem("Opcao invalida.");
       continue;
   }
   opcao = lida;
   ```

5. Em `Menu`, troque cada chamada `lerInteiro(` por `view.lerInteiro(` e remova `import java.util.Scanner;`.
6. Busque `System.out` e `Scanner` em `Menu.java`. Resultado esperado: nenhuma ocorrência.

**Verificação:** compile, rode o roteiro e compare. Resultado esperado: nenhuma diferença.

**Commit:** `Ex2: entradas na ConsoleView`. Troque o driver.

## Exercício 3 — Controlador

**Problema:** o que restou em `Menu` é o papel de **controlador**: recebe a opção lida pela visão, pede ao modelo a consulta ou a operação correspondente e entrega o resultado à visão. O nome `Menu` não descreve mais esse papel, e a classe ainda cria a própria visão, em vez de recebê-la de quem monta o sistema.

**Passos:**

1. Renomeie o arquivo preservando o histórico: `git mv src/Menu.java src/BibliotecaController.java`. Renomeie a classe para `BibliotecaController`.
2. Em `BibliotecaController`:
   - troque a declaração do atributo por `private final ConsoleView view;`;
   - troque o construtor por `public BibliotecaController(ConsultaBiblioteca consulta, OperacoesBiblioteca operacoes, ConsoleView view)`, guardando o novo parâmetro no atributo.
3. Em `Main.main`, troque a linha que cria o `Menu` por:

   ```java
   ConsoleView view = new ConsoleView();
   new BibliotecaController(biblioteca, biblioteca, view).executar();
   ```

4. Compile, rode o roteiro e compare. Resultado esperado: nenhuma diferença.
5. Crie `fluxo-mvc.md` na raiz do repositório com a tabela abaixo preenchida. Ela descreve o que acontece, em ordem, quando o roteiro escolhe a opção 3 e informa um usuário e um livro válidos. Cada linha deve citar um método que existe no código.

   | Passo | O que acontece | Classe e método | Camada (Model, View ou Controller) |
   |---|---|---|---|
   | 1 | A opção digitada é lida | | |
   | 2 | A opção 3 é encaminhada para o tratamento do empréstimo | | |
   | 3 | O ID do usuário é lido | | |
   | 4 | A existência do usuário é verificada | | |
   | 5 | O ID do livro é lido | | |
   | 6 | As regras do empréstimo são aplicadas | | |
   | 7 | O resultado é exibido | | |

**Verificação:** a comparação está vazia e cada linha da tabela cita um método existente.

**Commit:** `Ex3: Menu vira BibliotecaController`.

## Verificação final e entrega

1. Compile e rode o roteiro uma última vez. A comparação com `saida-antes.txt` deve ser vazia.
2. Confira os critérios abaixo.
3. Envie o código com `git push` e informe o link do repositório.

# Atividade prática — MVC, parte 2

Continue no mesmo repositório da parte 1. Nesta parte, as três camadas do MVC passam a ser **pacotes** (`model`, `view` e `controller`), e as dependências entre eles passam a ser verificáveis. Em seguida, o mesmo modelo é exibido por duas visões diferentes e verificado sem nenhuma visão.

## Exercício 0 — Retomada

1. Atualize o repositório com `git pull`.
2. Compile, rode o roteiro e compare com `saida-antes.txt`, como na parte 1. Resultado esperado: nenhuma diferença.
3. Confira se o último commit é `Ex3: Menu vira BibliotecaController` (`git log --oneline -1`).

## Exercício 4 — Pacotes por camada e dependências

**Problema:** as camadas existem apenas na cabeça de quem leu o código: todas as classes estão na mesma pasta e no mesmo pacote. Uma arquitetura trabalha com unidades maiores que classes, como pacotes, e com as relações permitidas entre elas. No MVC, a visão conhece o modelo para exibi-lo, o controlador conhece o modelo e a visão, e o modelo não conhece nenhum dos dois.

**Passos:**

1. Crie as pastas e mova os arquivos, preservando o histórico:

   ```powershell
   New-Item -ItemType Directory src/model, src/view, src/controller
   foreach ($classe in "Aluno", "Biblioteca", "Caixa", "Comunidade", "ConsultaBiblioteca", "Emprestimo", "Livro", "OperacoesBiblioteca", "Professor", "Servidor", "Usuario") {
       git mv "src/$classe.java" src/model/
   }
   git mv src/ConsoleView.java src/view/
   git mv src/BibliotecaController.java src/controller/
   ```

   `Main.java` permanece em `src/`, fora das camadas, porque é o ponto de montagem do sistema.
2. Na primeira linha de cada arquivo, declare o pacote correspondente à pasta: `package model;`, `package view;` ou `package controller;`. A declaração vem antes dos `import`.
3. Acrescente os `import` necessários:
   - em `ConsoleView`: `import model.Livro;` e `import model.Usuario;`;
   - em `BibliotecaController`: `import model.ConsultaBiblioteca;`, `import model.OperacoesBiblioteca;` e `import view.ConsoleView;`;
   - em `Main`: `import controller.BibliotecaController;`, `import view.ConsoleView;` e um `import model.X;` para cada classe do modelo usada (`Biblioteca`, `Aluno`, `Professor`, `Comunidade` e `Servidor`).
4. Apague a pasta `out/` antiga e compile com a busca recursiva, que passa a ser o comando de compilação daqui em diante:

   ```powershell
   Remove-Item -Recurse -Force out
   $arquivosJava = @((Get-ChildItem src -Recurse -Filter *.java).FullName)
   javac -encoding UTF-8 -d out $arquivosJava
   Get-Content entrada.txt | java -cp out Main > saida-depois.txt
   Compare-Object (Get-Content saida-antes.txt) (Get-Content saida-depois.txt)
   ```

   Se o compilador acusar que um método ou classe não é visível fora do pacote, acrescente `public` ao elemento indicado.
5. Verifique as dependências entre camadas. Cada comando abaixo deve terminar sem imprimir nada:

   ```powershell
   Select-String -Path src/model/*.java -Pattern "import view", "import controller", "System\.out", "Scanner"
   Select-String -Path src/controller/*.java -Pattern "System\.out", "Scanner"
   Select-String -Path src/view/*.java -Pattern "import controller"
   ```

**Verificação:** a comparação está vazia e os três comandos de dependência não imprimem nada.

**Commit:** `Ex4: pacotes model, view e controller`. Troque o driver.

## Exercício 5 — Duas visões para o mesmo modelo

**Problema:** uma vantagem do MVC é permitir que o mesmo modelo seja exibido por visões diferentes. Hoje, porém, `BibliotecaController` depende da classe concreta `ConsoleView`: trocar a visão exige alterar o controlador. A solução é o controlador depender de uma interface de visão, como `Menu` já dependia de interfaces do modelo desde a v0.2.

**Passos:**

1. Crie `src/view/BibliotecaView.java`, uma interface do pacote `view` com as assinaturas dos sete métodos públicos de `ConsoleView`: `mostrarOpcoes`, `lerOpcao`, `lerInteiro`, `mostrarMensagem`, `mostrarLivros`, `mostrarUsuarios` e `mostrarTotalMultas`. Inclua os `import` de `java.util.List`, `model.Livro` e `model.Usuario`.
2. Altere a declaração para `public class ConsoleView implements BibliotecaView` e acrescente `@Override` nos sete métodos.
3. Em `BibliotecaController`, troque o tipo do atributo e do parâmetro do construtor para `BibliotecaView`, e o `import view.ConsoleView;` por `import view.BibliotecaView;`.
4. Em `Main`, declare a variável como `BibliotecaView view = new ConsoleView();` e acrescente `import view.BibliotecaView;`.
5. Compile, rode o roteiro e compare. Resultado esperado: nenhuma diferença. Busque `ConsoleView` em `BibliotecaController.java`: nenhuma ocorrência. Faça o commit `Ex5a: controlador depende de BibliotecaView`.
6. Crie `src/view/ConsoleViewCompacta.java`, com `public class ConsoleViewCompacta extends ConsoleView`. Sobrescreva apenas `mostrarLivros` e `mostrarUsuarios`, imprimindo uma linha por item nos formatos:
   - livro: `1 | Engenharia de Software Moderna | disponivel` (ID, título e situação, sem o autor);
   - usuário: `1 | Ana | aluno` (ID, nome e tipo).
7. Em `Main.main`, escolha a visão pelo argumento da linha de comando:

   ```java
   BibliotecaView view;
   if (args.length > 0 && args[0].equals("compacta")) {
       view = new ConsoleViewCompacta();
   } else {
       view = new ConsoleView();
   }
   ```

8. Compile e rode o roteiro nas duas visões:

   ```powershell
   Get-Content entrada.txt | java -cp out Main > saida-depois.txt
   Compare-Object (Get-Content saida-antes.txt) (Get-Content saida-depois.txt)
   Get-Content entrada.txt | java -cp out Main compacta > saida-compacta.txt
   Compare-Object (Get-Content saida-antes.txt) (Get-Content saida-compacta.txt)
   ```

**Verificação:**

- A primeira comparação está vazia.
- A segunda comparação mostra apenas linhas de listagem: 12 linhas de `saida-antes.txt` (`<=`) e 12 de `saida-compacta.txt` (`=>`), correspondentes às três listagens do roteiro. Mensagens de empréstimo, devolução e multas não aparecem na comparação.
- Antes do commit, `git status -- src` mostra apenas `src/Main.java` (alterado) e `src/view/ConsoleViewCompacta.java` (novo): a segunda visão não exigiu mudanças no modelo nem no controlador.

**Commit:** `Ex5b: visao compacta` (inclua `saida-compacta.txt`). Troque o driver.

## Exercício 6 — Modelo verificado sem visão

**Problema:** outra vantagem do MVC é a testabilidade: objetos que não são visuais podem ser verificados sem tela, sem teclado e sem roteiro de entrada. Comprove isso com um programa que usa apenas o pacote `model`.

**Passos:**

1. Crie a pasta `test/` na raiz do repositório e, nela, `VerificacaoModelo.java`:

   ```java
   import model.Aluno;
   import model.Biblioteca;
   import model.Livro;

   public class VerificacaoModelo {
       private static int falhas = 0;

       public static void main(String[] args) {
           Biblioteca biblioteca = new Biblioteca();
           Livro livro = biblioteca.cadastrarLivro("Livro de teste", "Autora de teste");
           Aluno aluno = new Aluno("Aluno de teste");
           biblioteca.adicionarUsuario(aluno);

           verificar("emprestimo de livro disponivel", "Emprestimo realizado.",
                   biblioteca.emprestar(aluno.getId(), livro.getId()));

           System.out.println(falhas == 0 ? "Modelo verificado: OK" : "Falhas: " + falhas);
       }

       private static void verificar(String caso, String esperado, String obtido) {
           if (esperado.equals(obtido)) {
               System.out.println("OK - " + caso);
           } else {
               falhas++;
               System.out.println("FALHOU - " + caso + ": esperado [" + esperado + "], obtido [" + obtido + "]");
           }
       }
   }
   ```

   Os IDs são obtidos dos objetos criados (`aluno.getId()`, `livro.getId()`), sem presumir que valem 1.
2. Acrescente, antes da linha que imprime o resultado, três chamadas a `verificar`:
   - emprestar de novo o mesmo livro ao mesmo aluno: esperado `Livro indisponivel.`;
   - devolver o livro com 2 dias de atraso: esperado `Devolucao realizada. Multa: R$ 2.0`;
   - o total de multas: esperado `2.0`, obtido `String.valueOf(biblioteca.getTotalMultasArrecadadas())`.
3. Compile `src` e `test` juntos e execute a verificação:

   ```powershell
   $arquivosJava = @((Get-ChildItem src,test -Recurse -Filter *.java).FullName)
   javac -encoding UTF-8 -d out $arquivosJava
   java -cp out VerificacaoModelo
   ```

4. Para conferir que a verificação detecta erros, altere temporariamente o valor esperado da devolução para `R$ 3.0`, execute e confirme a linha `FALHOU`. Desfaça a alteração.

**Verificação:** a saída tem quatro linhas `OK - ...` seguidas de `Modelo verificado: OK`. `VerificacaoModelo` não importa nada de `view` nem de `controller`.

**Commit:** `Ex6: verificacao do modelo sem visao`.

## Exercício 7 — Diagrama de classes com pacotes 

1. Desenhe os pacotes `model`, `view` e `controller` com as classes que participam de dependências entre pacotes: `ConsultaBiblioteca`, `OperacoesBiblioteca`, `Biblioteca`, `Livro`, `Usuario`, `BibliotecaView`, `ConsoleView`, `ConsoleViewCompacta` e `BibliotecaController`. 

2. Desenhe `Main` fora dos pacotes. Omita atributos, métodos e as subclasses de `Usuario`. Represente implementação de interface, herança e dependências. 
   
3. Confira dois pontos: cada seta que cruza a fronteira de um pacote corresponde a um `import` real, e nenhuma seta sai do pacote `model`.

4. Salve o diagrama como `diagrama-mvc.png` na raiz do repositório.
