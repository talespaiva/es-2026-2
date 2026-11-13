import java.util.List;
import java.util.Scanner;

/* Nome: Janaina e João */

public class BibliotecaUpd {
    List<Usuario> usuarios;
    List<Livro> livros;
    List<Emprestimo> emprestimos;


    public BibliotecaUpd() {
        livros = new ArrayList<Livro>();
        livros.add(new Livro("Engenharia de Software Moderna", "Marco Tulio"));
        livros.add(new Livro("Clean Code", "Robert Martin"));
        livros.add(new Livro("Refactoring", "Martin Fowler"));
        livros.add(new Livro("O Cortico", "Aluisio Azevedo"));
        usuarios.add(new Aluno("Ana"));
        usuarios.add(new Professor("Prof. Bruno"));
        usuarios.add(new Comunidade("Carlos"));
        
    }
}

abstract class Usuario {
    private static int proximoId = 1;
    private int id;
    private String nome;
    private int multaPorDia;
    private int limite;

    protected Usuario (String nome) {
        this.id = proximoId++;
        this.nome = nome;
    }
    public void setLimite(int limite){
        this.limite = limite;
    }
}

class Aluno extends Usuario {
    public Aluno(int id, String nome) {
        super(id, nome);
        setLimite(3); 
    }
}

class Professor extends Usuario {
    public Professor(int id, String nome) {
        super(id, nome);
        setLimite(10);
    }
}

class Comunidade extends Usuario {
    public Comunidade(int id, String nome) {
        super(id, nome);
        setLimite(1);
    }
}

abstract class Livro {
    private int id;
    private String titulo;
    private String autor;

    protected Livro(int id, String titulo, String autor){
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
    }
}

class Emprestimo{
    private Usuario usuario;
    private Livro livro;

    public Emprestimo(Usuario u, Livro l){
        usuario = u;
        livro = l;
    }
}
