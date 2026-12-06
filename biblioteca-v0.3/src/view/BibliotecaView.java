package view;

import java.util.List;

import model.Livro;
import model.Usuario;

/*
 * VERSAO 0.3 - MVC (Cap. 7)
 * Contrato da visao: tudo o que o controlador precisa para ler a entrada
 * do usuario e exibir resultados. O controlador depende desta interface,
 * e nao de uma visao concreta.
 */
public interface BibliotecaView {
    void mostrarOpcoes();

    Integer lerOpcao();

    Integer lerInteiro(String rotulo);

    void mostrarMensagem(String mensagem);

    void mostrarLivros(List<Livro> livros);

    void mostrarUsuarios(List<Usuario> usuarios);

    void mostrarTotalMultas(double total);
}
