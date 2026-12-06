package model;

import java.util.List;

/*
 * VERSAO 0.3 - MVC (Cap. 7): pacote model, sem E/S. Codigo herdado da v0.2 (Cap. 5, secao 5.6)
 * Interface pequena so com consultas (Segregacao de Interfaces).
 */
public interface ConsultaBiblioteca {
    List<Livro> getLivros();

    List<Usuario> getUsuarios();

    double getTotalMultasArrecadadas();

    boolean existeUsuario(int id);
}
