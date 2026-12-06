package controller;

import model.ConsultaBiblioteca;
import model.OperacoesBiblioteca;
import view.BibliotecaView;

/*
 * VERSAO 0.3 - MVC (Cap. 7)
 * Controlador: trata a entrada do usuario (obtida pela visao), pede ao
 * modelo as consultas e operacoes e entrega os resultados a visao.
 * Nao faz E/S de console e depende apenas de interfaces.
 */
public class BibliotecaController {
    private final ConsultaBiblioteca consulta;
    private final OperacoesBiblioteca operacoes;
    private final BibliotecaView view;

    public BibliotecaController(ConsultaBiblioteca consulta, OperacoesBiblioteca operacoes, BibliotecaView view) {
        this.consulta = consulta;
        this.operacoes = operacoes;
        this.view = view;
    }

    public void executar() {
        int opcao = -1;
        while (opcao != 0) {
            view.mostrarOpcoes();
            Integer lida = view.lerOpcao();
            if (lida == null) {
                view.mostrarMensagem("Opcao invalida.");
                continue;
            }
            opcao = lida;
            if (opcao == 1) {
                view.mostrarLivros(consulta.getLivros());
            } else if (opcao == 2) {
                view.mostrarUsuarios(consulta.getUsuarios());
            } else if (opcao == 3) {
                emprestar();
            } else if (opcao == 4) {
                devolver();
            } else if (opcao == 5) {
                view.mostrarTotalMultas(consulta.getTotalMultasArrecadadas());
            } else if (opcao == 0) {
                view.mostrarMensagem("Ate logo.");
            } else {
                view.mostrarMensagem("Opcao invalida.");
            }
        }
    }

    private void emprestar() {
        Integer idUsuario = view.lerInteiro("ID do usuario: ");
        if (idUsuario == null) {
            view.mostrarMensagem("ID invalido.");
            return;
        }
        // Como na v0, o ID do livro so e pedido se o usuario existir.
        if (!consulta.existeUsuario(idUsuario)) {
            view.mostrarMensagem("Usuario nao encontrado.");
            return;
        }
        Integer idLivro = view.lerInteiro("ID do livro: ");
        if (idLivro == null) {
            view.mostrarMensagem("ID invalido.");
            return;
        }
        view.mostrarMensagem(operacoes.emprestar(idUsuario, idLivro));
    }

    private void devolver() {
        Integer idUsuario = view.lerInteiro("ID do usuario: ");
        if (idUsuario == null) {
            view.mostrarMensagem("ID invalido.");
            return;
        }
        Integer idLivro = view.lerInteiro("ID do livro: ");
        if (idLivro == null) {
            view.mostrarMensagem("ID invalido.");
            return;
        }
        Integer diasAtraso = view.lerInteiro("Dias em atraso: ");
        if (diasAtraso == null) {
            diasAtraso = 0;
        }
        view.mostrarMensagem(operacoes.devolver(idUsuario, idLivro, diasAtraso));
    }
}
