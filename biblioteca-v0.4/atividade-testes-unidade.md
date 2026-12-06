# Atividade prática — Testes de unidade e cobertura

Escreva testes de unidade com JUnit para o modelo da biblioteca (seção 8.2 do livro) e meça a cobertura desses testes (seção 8.4). O ponto de partida é a **v0.3**, resultado da atividade de MVC. Nela, o pacote `model` não faz entrada nem saída, o que permite testá-lo sem teclado e sem tela. Ao final, o repositório conterá a **v0.4**.

**Regra geral:** a cada exercício, compile, rode os testes e faça um commit.

**Entrega:** o link do repositório com o código final e o relatório `docs/cap8-testes-unidade.md`.

## Exercício 0 — Preparação

1. No seu repositório, crie a pasta `biblioteca-v0.4`.
2. Copie a pasta `src` da atividade de MVC (v0.3) deste repositório e cole na pasta `biblioteca-v0.4` do seu repositório. 
3. Copie a pasta `lib/` deste repositório para a pasta `biblioteca-v0.4` do seu repositório. Ela contém os JARs necessários para compilar e executar os testes.
   - `junit-platform-console-standalone.jar` (obrigatório, JUnit 5, usado para compilar e executar os testes);
   - `jacocoagent.jar` e `jacococli.jar` (obrigatórios, usados para medir a cobertura a partir do Exercício 3).
4. Crie ou verfique o arquivo `.gitignore` na raiz, para que arquivos gerados e bibliotecas não entrem no repositório:

   ```text
   out/
   cobertura/
   ```

5. Crie o arquivo `testar.ps1` com o conteúdo abaixo. Ele compila o código de `src` em `out/main`, os testes de `test` em `out/test` e executa todos os testes JUnit:

   ```powershell
   if (Test-Path out) { Remove-Item -Recurse -Force out }
   $codigo = @((Get-ChildItem src -Recurse -Filter *.java).FullName)
   javac -encoding UTF-8 -d out/main $codigo
   $testes = @((Get-ChildItem test -Recurse -Filter *.java).FullName)
   javac -encoding UTF-8 -d out/test -cp "out/main;lib/junit-platform-console-standalone.jar" $testes
   java -jar lib/junit-platform-console-standalone.jar execute --class-path "out/main;out/test" --scan-class-path
   ```

6. Execute o script:

   ```powershell
   .\testar.ps1
   ```

   Se o Windows bloquear a execução de scripts, use `powershell -ExecutionPolicy Bypass -File testar.ps1`.

**Verificação:** o JUnit informa `0 tests found`, porque ainda não há testes JUnit.

**Commit:** `Ex0: preparacao do JUnit` (inclua `.gitignore` e `testar.ps1`; a pasta `out/` não deve aparecer no `git status`).

## Exercício 1 — Primeiro teste com JUnit

**Objetivo:** Um framework de testes como o JUnit executa cada teste separadamente, informa quais passaram e quais falharam e mostra o valor esperado e o obtido.

**Passos:**

1. Crie a pasta `test/model/` e, nela, `LivroTest.java`:

   ```java
   package model;

   import static org.junit.jupiter.api.Assertions.assertTrue;

   import org.junit.jupiter.api.Test;

   class LivroTest {

       @Test
       void livroNovoEstaDisponivel() {
           Livro livro = new Livro("Titulo de teste", "Autora de teste");

           assertTrue(livro.isDisponivel());
       }
   }
   ```

   O teste está no pacote `model`, o mesmo da classe testada, mas em outra pasta. Ele segue três partes separadas por linha em branco: preparar os objetos, executar a ação e verificar o resultado.
2. Execute `.\testar.ps1`. Resultado esperado: `1 tests successful` e `0 tests failed`.
3. Acrescente mais três testes em `LivroTest`, cada um criando o próprio `Livro`:
   - depois de `emprestar()`, o livro fica indisponível (use `assertFalse`);
     - Como você vai usar `assertFalse`, acrescente `import static org.junit.jupiter.api.Assertions.assertFalse;` no início do arquivo;
   - depois de `emprestar()` e `devolver()`, o livro volta a ficar disponível;
   - dois livros criados em sequência têm IDs diferentes (use `assertNotEquals` com `getId()`).
     - Lembre-se de importar `assertNotEquals` no início do arquivo: `import static org.junit.jupiter.api.Assertions.assertNotEquals;`.
4. Execute `.\testar.ps1`. Resultado esperado: `4 tests successful` e `0 tests failed`.
5. Troque temporariamente o `assertTrue` do primeiro teste por `assertFalse` e execute de novo. Confira que o JUnit aponta o teste `livroNovoEstaDisponivel` como falho e indica o arquivo e a linha do assert. Desfaça a troca.

**Verificação:** quatro testes passam e a falha provocada no passo 4 foi desfeita.

**Commit:** `Ex1: testes de Livro`. Troque o driver.

## Exercício 2 — Testes de `Emprestimo` e `Caixa`

**Problema:** a multa depende do tipo de usuário e dos dias de atraso. São regras com valores precisos, adequadas para testes de unidade: cada teste cria um `Emprestimo`, chama `calcularMulta` e compara o resultado. Como a multa é um `double`, a comparação usa uma tolerância, o terceiro argumento de `assertEquals`.

**Passos:**

1. Crie `test/model/EmprestimoTest.java` com o teste abaixo:

   ```java
   package model;

   import static org.junit.jupiter.api.Assertions.assertEquals;

   import org.junit.jupiter.api.Test;

   class EmprestimoTest {
       private static final double TOLERANCIA = 0.001;

       @Test
       void alunoPagaUmRealPorDia() {
           Emprestimo emprestimo = new Emprestimo(new Aluno("Aluno"), new Livro("Titulo", "Autora"));

           assertEquals(5.0, emprestimo.calcularMulta(5), TOLERANCIA);
       }
   }
   ```

2. Acrescente testes para os casos abaixo. Os valores por dia estão nas subclasses de `Usuario`.

   | Usuário | Dias de atraso | Multa esperada |
   |---|---|---|
   | `Aluno` | 0 | 0.0 |
   | `Aluno` | 1 | 1.0 |
   | `Aluno` | -1 | -1.0 |
   | `Professor` | 5 | 2.5 |
   | `Comunidade` | 5 | 10.0 |
   | `Servidor` | 4 | 3.0 |

   O caso de -1 dia registra o comportamento atual, herdado da v0: atraso negativo produz multa negativa. Escreva um comentário no teste indicando que ele descreve o comportamento atual e que deve mudar se a regra for corrigida.
3. Acrescente um teste de `encerrar`: crie um `Livro`. Depois, crie um `Emprestimo` com um `Aluno` e o livro criado. Chame `emprestimo.encerrar(2)` e verifique que o livro voltou a ficar disponível e que a multa devolvida é 2.0.
4. Crie `test/model/CaixaTest.java` com dois testes: um `Caixa` novo tem total 0.0; depois de `registrar(2.0)` e `registrar(0.5)`, o total é 2.5.
5. Execute `.\testar.ps1`.

**Verificação:** todos os testes passam (`14 tests successful`). Nenhum teste depende de outro: cada um cria os próprios objetos.

**Commit:** `Ex2: testes de Emprestimo e Caixa`. Troque o driver.

## Exercício 3 — Primeira medição de cobertura

**Problema:** cobertura de testes é a proporção de comandos (linhas) e de desvios (ramos de `if`, `while`, `for`) do programa executados pelos testes. O relatório de cobertura mostra, em cada arquivo, as linhas executadas (verde), parcialmente executadas (amarelo) e não executadas (vermelho).

**Passos:**

1. Crie `cobertura.ps1` na raiz. Ele executa os testes com o agente do JaCoCo, que registra as linhas executadas, gera um relatório HTML em `cobertura/html` e o abre no navegador:

   ```powershell
   .\testar.ps1
   java -javaagent:lib/jacocoagent.jar=destfile=cobertura/jacoco.exec,append=false -jar lib/junit-platform-console-standalone.jar execute --class-path "out/main;out/test" --scan-class-path
   java -jar lib/jacococli.jar report cobertura/jacoco.exec --classfiles out/main --sourcefiles src --html cobertura/html
   Start-Process cobertura/html/index.html
   ```

2. Execute `.\cobertura.ps1`. A pasta `cobertura/` não vai para o repositório.
3. No relatório, clique no pacote `model`. A tabela mostra uma linha por classe; a coluna *Cov.* ao lado de *Missed Instructions* é o percentual de instruções executadas. Tire um screenshot dessa tabela e salve como `docs/cobertura-1.png`.
4. Clique em `Biblioteca` e depois no nome de um método, como `emprestar(int, int)`: o relatório abre `Biblioteca.java` com as linhas coloridas. Localize as linhas vermelhas.

**Verificação:** `docs/cobertura-1.png` mostra `Livro`, `Emprestimo` e `Caixa` com cobertura e `Biblioteca` sem cobertura. Não há percentual mínimo a atingir.

**Commit:** `Ex3: primeira medicao de cobertura` (inclua o screenshot e `cobertura.ps1`). Troque o driver.

## Exercício 4 — Testes de `Biblioteca` guiados pela cobertura

**Problema:** `Biblioteca.emprestar` e `Biblioteca.devolver` concentram as regras do sistema e têm vários `if`. Cada `if` que devolve uma mensagem de erro é um caminho diferente, e cada caminho precisa de um teste.

**Passos:**

1. Crie `test/model/BibliotecaTest.java`. Use `@BeforeEach` para preparar, antes de cada teste, uma biblioteca nova com um livro e um aluno:

   ```java
   package model;

   import static org.junit.jupiter.api.Assertions.assertEquals;

   import org.junit.jupiter.api.BeforeEach;
   import org.junit.jupiter.api.Test;

   class BibliotecaTest {
       private static final int ID_INEXISTENTE = -1;

       private Biblioteca biblioteca;
       private Livro livro;
       private Aluno aluno;

       @BeforeEach
       void criarBiblioteca() {
           biblioteca = new Biblioteca();
           livro = biblioteca.cadastrarLivro("Titulo de teste", "Autora de teste");
           aluno = new Aluno("Aluno de teste");
           biblioteca.adicionarUsuario(aluno);
       }

       @Test
       void emprestarLivroDisponivel() {
           String resultado = biblioteca.emprestar(aluno.getId(), livro.getId());

           assertEquals("Emprestimo realizado.", resultado);
       }
   }
   ```

   Os IDs são obtidos dos objetos (`aluno.getId()`, `livro.getId()`). Os contadores de ID são estáticos e continuam crescendo entre os testes, então não presuma que o primeiro livro tem ID 1. O valor -1 nunca é atribuído e serve como ID inexistente.
2. Acrescente um teste para cada mensagem de `emprestar`:
   - usuário inexistente: `Usuario nao encontrado.`;
   - livro inexistente: `Livro nao encontrado.`;
   - livro já emprestado: `Livro indisponivel.`;
   - limite atingido: crie e adicione um `Comunidade` (limite de 1 livro) e um segundo livro, empreste um e tente emprestar o outro. Esperado: `Limite de emprestimos atingido para o tipo comunidade.`
3. Acrescente um teste para cada mensagem de `devolver`:
   - devolução com 2 dias de atraso de um livro emprestado: `Devolucao realizada. Multa: R$ 2.0`. No mesmo teste, verifique que o livro voltou a ficar disponível e que `getTotalMultasArrecadadas()` vale 2.0;
   - usuário inexistente: `Usuario nao encontrado.`;
   - livro que não foi emprestado: `Emprestimo nao encontrado.`
4. Execute `.\testar.ps1`.

**Verificação:** todos os testes passam (`22 tests successful`), e nenhum teste usa um número fixo como ID de livro ou de usuário cadastrado.

**Commit:** `Ex4: testes de Biblioteca`. Troque o driver.

## Exercício 5 — Segunda medição de cobertura

**Passos:**

1. Execute `.\cobertura.ps1` de novo. Salve o screenshot da tabela do pacote `model` como `docs/cobertura-2.png`.
2. Abra `Biblioteca` no relatório e confira que os `if` de `emprestar` e `devolver` estão verdes.
3. Em `BibliotecaTest`, comente temporariamente **todos** os `assertEquals` do teste do limite de empréstimos, deixando apenas as chamadas a `emprestar`. Execute `.\cobertura.ps1` de novo e compare com o screenshot do passo 1. Desfaça a alteração.

**Verificação:** no passo 3, a cobertura de `Biblioteca` não muda, embora o teste não verifique mais nada. Cobertura mostra o que foi executado pelos testes, não o que foi verificado por eles.

**Commit:** `Ex5: segunda medicao de cobertura`.

## Relatório e entrega

Crie `docs/cap8-testes-unidade.md` com:

- os dois screenshots, inseridos com `![Cobertura antes](cobertura-1.png)` e `![Cobertura depois](cobertura-2.png)`;
- uma ou duas frases sobre o que aconteceu com a cobertura no passo 3 do Exercício 5.

Faça o commit `Relatorio de testes de unidade`, envie com `git push` e informe o link do repositório.

## Extensão opcional

1. **Testes de `getLivros`.** `getLivros()` devolve uma cópia que não pode ser alterada. Escreva um teste que tenta adicionar um livro à lista devolvida e verifica a exceção com `assertThrows(UnsupportedOperationException.class, () -> ...)`.
2. **Ramos amarelos.** O relatório pode mostrar linhas amarelas em métodos privados de `Biblioteca`, como `contarEmprestimos`. Identifique qual ramo do `if` não foi executado e escreva um teste que o execute.
