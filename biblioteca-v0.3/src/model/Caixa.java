package model;

/*
 * VERSAO 0.3 - MVC (Cap. 7): pacote model, sem E/S. Codigo herdado da v0.2 (Cap. 5, secao 5.6)
 * Caixa tem um unico motivo para mudar: a forma de registrar multas
 * (Responsabilidade Unica). Biblioteca usa um Caixa por composicao.
 */
public class Caixa {
    private double total = 0.0;

    public void registrar(double multa) {
        total += multa;
    }

    public double getTotal() {
        return total;
    }
}
