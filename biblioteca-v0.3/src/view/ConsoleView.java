package view;

import java.util.List;
import java.util.Scanner;

import model.Livro;
import model.Usuario;

/*
 * VERSAO 0.3 - MVC (Cap. 7)
 * Visao de console: unica classe que usa Scanner e System.out.
 * Recebe objetos do modelo e sabe como exibi-los, mas nao decide
 * o que fazer com a entrada nem aplica regras de negocio.
 */
public class ConsoleView implements BibliotecaView {
    private final Scanner sc = new Scanner(System.in);

    @Override
    public void mostrarOpcoes() {
        System.out.println();
        System.out.println("=== BIBLIOTECA ===");
        System.out.println("1 - Listar livros");
        System.out.println("2 - Listar usuarios");
        System.out.println("3 - Emprestar livro");
        System.out.println("4 - Devolver livro");
        System.out.println("5 - Relatorio de multas");
        System.out.println("0 - Sair");
        System.out.print("Opcao: ");
    }

    // Devolve null quando a linha nao e um numero inteiro.
    @Override
    public Integer lerOpcao() {
        String linha = sc.nextLine();
        try {
            return Integer.parseInt(linha);
        } catch (Exception e) {
            return null;
        }
    }

    // Devolve null quando a entrada nao e um numero inteiro.
    @Override
    public Integer lerInteiro(String rotulo) {
        System.out.print(rotulo);
        try {
            return Integer.parseInt(sc.nextLine());
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public void mostrarMensagem(String mensagem) {
        System.out.println(mensagem);
    }

    @Override
    public void mostrarLivros(List<Livro> livros) {
        for (Livro livro : livros) {
            System.out.println("[ID " + livro.getId() + "] - " + livro.getTitulo() + " (" + livro.getAutor() + ") ["
                    + (livro.isDisponivel() ? "disponivel" : "emprestado") + "]");
        }
    }

    @Override
    public void mostrarUsuarios(List<Usuario> usuarios) {
        for (Usuario usuario : usuarios) {
            System.out.println("[ID " + usuario.getId() + "] - " + usuario.getNome() + " [" + usuario.getTipo() + "]");
        }
    }

    @Override
    public void mostrarTotalMultas(double total) {
        System.out.println("Total de multas arrecadadas: R$ " + total);
    }
}
