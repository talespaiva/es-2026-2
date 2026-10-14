import java.util.ArrayList;
import java.util.Scanner;

public class Biblioteca {

    static ArrayList<String[]> livros = new ArrayList<String[]>();
    static ArrayList<String[]> usuarios = new ArrayList<String[]>();
    static ArrayList<String[]> emprestimos = new ArrayList<String[]>();

    static double totalMultasArrecadadas = 0.0;

    static int proximoIdLivro = 1;
    static int proximoIdUsuario = 1;

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        seed();
        menu();
    }

    static void seed() {
        livros.add(novoLivro("Engenharia de Software Moderna", "Marco Tulio"));
        livros.add(novoLivro("Clean Code", "Robert Martin"));
        livros.add(novoLivro("Refactoring", "Martin Fowler"));
        livros.add(novoLivro("O Cortico", "Aluisio Azevedo"));
        usuarios.add(novoUsuario("Ana", "aluno"));
        usuarios.add(novoUsuario("Prof. Bruno", "professor"));
        usuarios.add(novoUsuario("Carlos", "comunidade"));
    }

    static String[] novoLivro(String titulo, String autor) {
        String id = String.valueOf(proximoIdLivro++);
        return new String[] { id, titulo, autor, "sim" };
    }

    static String[] novoUsuario(String nome, String tipo) {
        String id = String.valueOf(proximoIdUsuario++);
        return new String[] { id, nome, tipo };
    }

    static void menu() {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println();
            System.out.println("=== BIBLIOTECA ===");
            System.out.println("1. Listar Livros");
            System.out.println("2. Listar Usuarios");
            System.out.println("3. Emprestar Livro");
            System.out.println("4 - Devolver livro");
            System.out.println("5 - Relatorio de multas");
            System.out.println("0 - Sair");
            System.out.print("Opcao: ");
            String linha = sc.nextLine();
            try {
                opcao = Integer.parseInt(linha);
            } catch (Exception e) {
                System.out.println("Opcao invalida.");
                continue;
            }
            if (opcao == 1) {
                for (int i = 0; i < livros.size(); i++) {
                    String[] l = livros.get(i);
                    System.out.println("[ID " + l[0] + "] - " + l[1] + " (" + l[2] + ") ["
                            + (l[3].equals("sim") ? "disponivel" : "emprestado") + "]");
                }
            } else if (opcao == 2) {
                for (int i = 0; i < usuarios.size(); i++) {
                    String[] u = usuarios.get(i);
                    System.out.println("[ID " + u[0] + "] - " + u[1] + " [" + u[2] + "]");
                }
            } else if (opcao == 3) {
                emprestar();
            } else if (opcao == 4) {
                devolver();
            } else if (opcao == 5) {
                System.out.println("Total de multas arrecadadas: R$ " + totalMultasArrecadadas);
            } else if (opcao == 0) {
                System.out.println("Ate logo.");
            } else {
                System.out.println("Opcao invalida.");
            }
        }
    }

    static void emprestar() {
        System.out.print("ID do usuario: ");
        int idUsuario;
        try {
            idUsuario = Integer.parseInt(sc.nextLine());
        } catch (Exception e) {
            System.out.println("ID invalido.");
            return;
        }

        int idxUsuario = -1;
        for (int i = 0; i < usuarios.size(); i++) {
            if (Integer.parseInt(usuarios.get(i)[0]) == idUsuario) {
                idxUsuario = i;
                break;
            }
        }
        if (idxUsuario == -1) {
            System.out.println("Usuario nao encontrado.");
            return;
        }

        System.out.print("ID do livro: ");
        int idLivro;
        try {
            idLivro = Integer.parseInt(sc.nextLine());
        } catch (Exception e) {
            System.out.println("ID invalido.");
            return;
        }

        int idxLivro = -1;
        for (int i = 0; i < livros.size(); i++) {
            if (Integer.parseInt(livros.get(i)[0]) == idLivro) {
                idxLivro = i;
                break;
            }
        }
        if (idxLivro == -1) {
            System.out.println("Livro nao encontrado.");
            return;
        }
        if (!livros.get(idxLivro)[3].equals("sim")) {
            System.out.println("Livro indisponivel.");
            return;
        }

        String tipo = usuarios.get(idxUsuario)[2];
        int limite;
        if (tipo.equals("aluno")) {
            limite = 3;
        } else if (tipo.equals("professor")) {
            limite = 10;
        } else if (tipo.equals("comunidade")) {
            limite = 1;
        } else {
            limite = 0;
        }

        String idUsuarioStr = usuarios.get(idxUsuario)[0];
        int emprestimosDoUsuario = 0;
        for (int i = 0; i < emprestimos.size(); i++) {
            if (emprestimos.get(i)[0].equals(idUsuarioStr)) {
                emprestimosDoUsuario++;
            }
        }
        if (emprestimosDoUsuario >= limite) {
            System.out.println("Limite de emprestimos atingido para o tipo " + tipo + ".");
            return;
        }

        livros.get(idxLivro)[3] = "nao";
        emprestimos.add(new String[] { idUsuarioStr, livros.get(idxLivro)[0], "0" });
        System.out.println("Emprestimo realizado.");
    }

    static void devolver() {
        System.out.print("ID do usuario: ");
        int idUsuario;
        try {
            idUsuario = Integer.parseInt(sc.nextLine());
        } catch (Exception e) {
            System.out.println("ID invalido.");
            return;
        }

        System.out.print("ID do livro: ");
        int idLivro;
        try {
            idLivro = Integer.parseInt(sc.nextLine());
        } catch (Exception e) {
            System.out.println("ID invalido.");
            return;
        }

        System.out.print("Dias em atraso: ");
        int diasAtraso = 0;
        try {
            diasAtraso = Integer.parseInt(sc.nextLine());
        } catch (Exception e) {
            diasAtraso = 0;
        }

        int idxUsuario = -1;
        for (int i = 0; i < usuarios.size(); i++) {
            if (Integer.parseInt(usuarios.get(i)[0]) == idUsuario) {
                idxUsuario = i;
                break;
            }
        }
        if (idxUsuario == -1) {
            System.out.println("Usuario nao encontrado.");
            return;
        }

        String idUsuarioStr = String.valueOf(idUsuario);
        String idLivroStr = String.valueOf(idLivro);
        int idxEmp = -1;
        for (int i = 0; i < emprestimos.size(); i++) {
            if (emprestimos.get(i)[0].equals(idUsuarioStr)
                    && emprestimos.get(i)[1].equals(idLivroStr)) {
                idxEmp = i;
                break;
            }
        }
        if (idxEmp == -1) {
            System.out.println("Emprestimo nao encontrado.");
            return;
        }

        String tipo = usuarios.get(idxUsuario)[2];
        double multaPorDia;
        if (tipo.equals("aluno")) {
            multaPorDia = 1.0;
        } else if (tipo.equals("professor")) {
            multaPorDia = 0.5;
        } else if (tipo.equals("comunidade")) {
            multaPorDia = 2.0;
        } else {
            multaPorDia = 0.0;
        }
        double multa = diasAtraso * multaPorDia;

        for (int i = 0; i < livros.size(); i++) {
            if (livros.get(i)[0].equals(idLivroStr)) {
                livros.get(i)[3] = "sim";
                break;
            }
        }
        emprestimos.remove(idxEmp);
        totalMultasArrecadadas += multa;

        System.out.println("Devolucao realizada. Multa: R$ " + multa);
    }
}
