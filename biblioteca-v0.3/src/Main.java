import controller.BibliotecaController;
import model.Aluno;
import model.Biblioteca;
import model.Comunidade;
import model.Professor;
import model.Servidor;
import view.BibliotecaView;
import view.ConsoleView;
import view.ConsoleViewCompacta;

/*
 * VERSAO 0.3 - MVC (Cap. 7)
 * Main monta o sistema: cria o modelo, escolhe a visao e entrega
 * os dois ao controlador. "java -cp out Main compacta" usa a visao compacta.
 */
public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        seed(biblioteca);
        BibliotecaView view;
        if (args.length > 0 && args[0].equals("compacta")) {
            view = new ConsoleViewCompacta();
        } else {
            view = new ConsoleView();
        }
        new BibliotecaController(biblioteca, biblioteca, view).executar();
    }

    private static void seed(Biblioteca biblioteca) {
        biblioteca.cadastrarLivro("Engenharia de Software Moderna", "Marco Tulio");
        biblioteca.cadastrarLivro("Clean Code", "Robert Martin");
        biblioteca.cadastrarLivro("Refactoring", "Martin Fowler");
        biblioteca.cadastrarLivro("O Cortico", "Aluisio Azevedo");
        biblioteca.adicionarUsuario(new Aluno("Ana"));
        biblioteca.adicionarUsuario(new Professor("Prof. Bruno"));
        biblioteca.adicionarUsuario(new Comunidade("Carlos"));
        biblioteca.adicionarUsuario(new Servidor("Dora"));
    }
}
