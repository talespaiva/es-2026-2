package view;

import java.util.List;

import model.Livro;
import model.Usuario;

/*
 * VERSAO 0.3 - MVC (Cap. 7)
 * Segunda visao para o mesmo modelo: muda apenas a forma de exibir
 * as listagens. Modelo e controlador nao foram alterados para cria-la.
 */
public class ConsoleViewCompacta extends ConsoleView {
    @Override
    public void mostrarLivros(List<Livro> livros) {
        for (Livro livro : livros) {
            System.out.println(livro.getId() + " | " + livro.getTitulo() + " | "
                    + (livro.isDisponivel() ? "disponivel" : "emprestado"));
        }
    }

    @Override
    public void mostrarUsuarios(List<Usuario> usuarios) {
        for (Usuario usuario : usuarios) {
            System.out.println(usuario.getId() + " | " + usuario.getNome() + " | " + usuario.getTipo());
        }
    }
}
