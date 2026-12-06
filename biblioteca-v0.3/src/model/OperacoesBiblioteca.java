package model;

/*
 * VERSAO 0.3 - MVC (Cap. 7): pacote model, sem E/S. Codigo herdado da v0.2 (Cap. 5, secao 5.6)
 * Interface pequena so com as operacoes que alteram o estado (Segregacao de Interfaces).
 */
public interface OperacoesBiblioteca {
    String emprestar(int idUsuario, int idLivro);

    String devolver(int idUsuario, int idLivro, int diasAtraso);
}
