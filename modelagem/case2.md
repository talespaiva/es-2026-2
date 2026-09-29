# Questão 01

Modele os cenários descritos a seguir usando Diagramas de Classe UML. Veja que as classes são grafadas em uma fonte diferente.

a. `ContaBancaria` possui exatamente um `Cliente`. Um `Cliente`, por sua vez, pode ter várias `ContaBancaria`. Existe navegabilidade em ambos os sentidos.

b. `ContaPoupanca` e `ContaSalario` são subclasses de `ContaBancaria`.

c. No código de `ContaBancaria` declara-se uma variável local do tipo `BancoDados`.

d. Um `ItemPedido` se refere a um único `Produto` (sem navegabilidade). Um `Produto` pode ter vários `ItemPedido` (com navegabilidade).

e. A classe `Aluno` possui atributos *nome*, *matricula*, *curso* (todos privados); e métodos *getCurso()* e *cancelaMatricula()*, ambos públicos.

![Questão 1](images/case2-questao1.png)

# Questão 02

(ENADE 2014, Tec. e Análise de Sistemas) Construa um diagrama de classes para representar as seguintes classes e associações:

Uma revista científica possui título, ISSN e periodicidade;

Essa revista publica diversas edições com os seguintes atributos: número da edição, volume da edição e data da edição. Importante destacar que cada instância da classe edição relaciona-se única e exclusivamente a uma instância da classe revista científica, não podendo relacionar-se com nenhuma outra;

Um artigo possui título e nome do autor. Um artigo é um conteúdo exclusivo de uma edição. E uma edição obrigatoriamente tem que possuir no mínimo 10 e no máximo 15 artigos.

![Questão 2](images/case2-questao2.png)

# Questão 03

Crie diagramas de classes para os seguintes trechos de código:

(a)

```java
public class HelloWorldSwing { 

   public static void main(String[] args) {
     JFrame frame = new JFrame("Hello world!");
     frame.setVisible(true);
   }

}
```

(b)

```java
class HelloWorldSwing extends JFrame {

   public HelloWorldSwing() {
     super("Hello world!");
   }

   public static void main(String[] args) {
     HelloWorldSwing frame = new HelloWorldSwing();
     frame.setVisible(true);
   }

}
```
![Questão 3](images/case2-questao3.png)

# Questão 04

Considerando as histórias de usuário e casos de uso da pasta [`..\requisitos`](..\requisitos), crie um diagrama de classes de acordo com o sistema concebido pelo **seu** grupo.

![Questão 4](images/case2-questao4.png)