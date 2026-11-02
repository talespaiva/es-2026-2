import java.util.*;

public class Main {
    public static void main(String[] args) {
        new Biblioteca().menu();
    }
}

abstract class Usuario {
    private int id, limite;
    private String nome;
    private double multaPorDia;

    public Usuario(int id, String nome, double multa, int limite) {
        this.id = id; this.nome = nome;
        this.multaPorDia = multa; this.limite = limite;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public int getLimite() { return limite; }
    public double getMultaPorDia() { return multaPorDia; }
    public abstract String getTipo();
}

class Aluno extends Usuario {
    public Aluno(int id, String nome) { super(id, nome, 1.0, 3); }
    public String getTipo() { return "Aluno"; }
}

class Professor extends Usuario {
    public Professor(int id, String nome) { super(id, nome, 0.5, 10); }
    public String getTipo() { return "Professor"; }
}

class Comunidade extends Usuario {
    public Comunidade(int id, String nome) { super(id, nome, 2.0, 1); }
    public String getTipo() { return "Comunidade"; }
}

class Livro {
    private static int proximoId = 1;
    private int id;
    private String titulo, autor;
    private boolean disponivel = true;

    public Livro(String titulo, String autor) {
        this.id = proximoId++; this.titulo = titulo; this.autor = autor;
    }

    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public boolean isDisponivel() { return disponivel; }
    public void emprestar() { disponivel = false; }
    public void devolver() { disponivel = true; }
}

class Emprestimo {
    private Usuario usuario;
    private Livro livro;

    public Emprestimo(Usuario u, Livro l) { usuario = u; livro = l; }

    public Usuario getUsuario() { return usuario; }
    public Livro getLivro() { return livro; }

    public double calculaAtraso(int dias) {
        return Math.max(0, dias) * usuario.getMultaPorDia();
    }
}

class Biblioteca {
    private List<Livro> livros = new ArrayList<>();
    private List<Usuario> usuarios = new ArrayList<>();
    private List<Emprestimo> emprestarlivro = new ArrayList<>();
    private double totalMultasArrecadadas = 0;
    private int proximoIdUsuario = 1;
    private Scanner sc = new Scanner(System.in);

    private int lerInteiro(String msg) {
        while (true) {
            try { System.out.print(msg); return Integer.parseInt(sc.nextLine()); }
            catch (NumberFormatException e) { System.out.println("Valor invalido!"); }
        }
    }

    private Usuario procurarUsuario(int id) {
        for (Usuario u : usuarios) if (u.getId() == id) return u;
        return null;
    }

    private Livro procurarLivro(int id) {
        for (Livro l : livros) if (l.getId() == id) return l;
        return null;
    }

    private void cadastrarLivro() {
        System.out.print("Titulo: "); String titulo = sc.nextLine();
        System.out.print("Autor: "); String autor = sc.nextLine();
        Livro l = new Livro(titulo, autor); livros.add(l);
        System.out.println("Livro cadastrado! ID: " + l.getId());
    }

    private void cadastrarUsuario() {
        System.out.print("Nome: "); String nome = sc.nextLine();
        System.out.println("1.Aluno  2.Professor  3.Comunidade");
        int tipo = lerInteiro("Tipo: ");
        Usuario u;

        switch (tipo) {
            case 1: u = new Aluno(proximoIdUsuario++, nome); break;
            case 2: u = new Professor(proximoIdUsuario++, nome); break;
            case 3: u = new Comunidade(proximoIdUsuario++, nome); break;
            default: System.out.println("Tipo invalido!"); return;
        }

        usuarios.add(u);
        System.out.println("Usuario cadastrado! ID: " + u.getId());
    }

    private void listarLivros() {
        if (livros.isEmpty()) { System.out.println("Nenhum livro."); return; }
        for (Livro l : livros)
            System.out.println(l.getId() + " - " + l.getTitulo() + " (" +
                l.getAutor() + ") [" + (l.isDisponivel() ? "Disponivel" : "Emprestado") + "]");
    }

    private void listarUsuarios() {
        if (usuarios.isEmpty()) { System.out.println("Nenhum usuario."); return; }
        for (Usuario u : usuarios)
            System.out.println(u.getId() + " - " + u.getNome() + " [" +
                u.getTipo() + "] Limite: " + u.getLimite() +
                " Multa/dia: R$ " + u.getMultaPorDia());
    }

    private void emprestarLivro() {
        int idU = lerInteiro("ID usuario: "), idL = lerInteiro("ID livro: ");
        Usuario u = procurarUsuario(idU);
        Livro l = procurarLivro(idL);

        if (u == null) { System.out.println("Usuario nao encontrado!"); return; }
        if (l == null) { System.out.println("Livro nao encontrado!"); return; }
        if (!l.isDisponivel()) { System.out.println("Livro indisponivel!"); return; }

        int total = 0;
        for (Emprestimo e : emprestarlivro)
            if (e.getUsuario().getId() == idU) total++;

        if (total >= u.getLimite()) {
            System.out.println("Limite de emprestimos atingido!"); return;
        }

        l.emprestar();
        emprestarlivro.add(new Emprestimo(u, l));
        System.out.println("Emprestimo realizado com sucesso!");
    }

    private void devolverLivro() {
        int idU = lerInteiro("ID usuario: "), idL = lerInteiro("ID livro: ");
        int dias = lerInteiro("Dias de atraso: ");

        if (dias < 0) { System.out.println("Dias invalidos!"); return; }

        Emprestimo encontrado = null;
        for (Emprestimo e : emprestarlivro)
            if (e.getUsuario().getId() == idU && e.getLivro().getId() == idL) {
                encontrado = e; break;
            }

        if (encontrado == null) { System.out.println("Emprestimo nao encontrado!"); return; }

        double multa = encontrado.calculaAtraso(dias);
        encontrado.getLivro().devolver();
        emprestarlivro.remove(encontrado);
        totalMultasArrecadadas += multa;
        System.out.printf("Devolucao realizada! Multa: R$ %.2f%n", multa);
    }

    private void relatorioMultas() {
        System.out.printf("Total de multas: R$ %.2f%n", totalMultasArrecadadas);
    }

    public void menu() {
        int op;
        do {
            System.out.println("\n=== BIBLIOTECA ===");
            System.out.println("1.Listar livros");  
            System.out.println("2.Listar usuarios");
            System.out.println("3.Cadastrar livro");  
            System.out.println("4.Cadastrar usuario");
            System.out.println("5.Emprestar livro");  
            System.out.println("6.Devolver livro");
            System.out.println("7.Relatorio de multas");  
            System.out.println("0.Sair");

            op = lerInteiro("Opcao: ");

            switch (op) {
                case 1: listarLivros(); break;
                case 2: listarUsuarios(); break;
                case 3: cadastrarLivro(); break;
                case 4: cadastrarUsuario(); break;
                case 5: emprestarLivro(); break;
                case 6: devolverLivro(); break;
                case 7: relatorioMultas(); break;
                case 0: System.out.println("Ate logo!"); break;
                default: System.out.println("Opcao invalida!");
            }
        } while (op != 0);
    }
}

