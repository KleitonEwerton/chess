package org.example.classes;

import org.example.enumerate.Cor;
import org.example.interfaces.Jogo;
import org.example.interfaces.Peca;
import org.example.interfaces.Tabuleiro;

import java.util.List;

public class JogoXadrez implements Jogo {

    private final Tabuleiro tabuleiro;
    private Cor jogadorAtual;
    private boolean jogoTerminou;

    public JogoXadrez() {
        this.tabuleiro = new TabuleiroXadrez();
        this.jogadorAtual = Cor.BRANCA; // Brancas sempre começam
        this.jogoTerminou = false;
        iniciarJogo();
    }

    @Override
    public void iniciarJogo() {
        ((TabuleiroXadrez) tabuleiro).setupInicial();
        this.jogadorAtual = Cor.BRANCA;
        this.jogoTerminou = false;
    }

    @Override
    public boolean realizarJogada(Posicao origem, Posicao destino) {
        if (jogoTerminou) return false;

        Peca pecaMovida = tabuleiro.getPeca(origem);

        // 1. Validação básica
        if (pecaMovida == null || pecaMovida.getCor() != jogadorAtual) {
            return false;
        }

        List<Posicao> movimentosPossiveis = pecaMovida.getMovimentosPossiveis(tabuleiro);
        if (!movimentosPossiveis.contains(destino)) {
            return false; // O movimento não é válido para esta peça
        }

        // 2. Simula o movimento para verificar se o próprio rei ficaria em xeque
        Peca pecaCapturada = tabuleiro.removerPeca(destino);
        tabuleiro.colocarPeca(pecaMovida, destino);
        tabuleiro.removerPeca(origem);

        if (isReiEmXeque(jogadorAtual)) {
            // Desfaz o movimento, pois é ilegal
            tabuleiro.colocarPeca(pecaMovida, origem);
            tabuleiro.colocarPeca(pecaCapturada, destino);
            return false;
        }

        trocarTurno();

        if (isReiEmXeque(jogadorAtual)) {
            // Lógica para verificar se é xeque-mate
        }

        return true;
    }

    @Override
    public void trocarTurno() {
        this.jogadorAtual = (jogadorAtual == Cor.BRANCA) ? Cor.PRETA : Cor.BRANCA;
    }

    @Override
    public boolean haVencedor() {
        // Lógica de xeque-mate ainda não implementada.
        // Por enquanto, o jogo continuará indefinidamente.
        return this.jogoTerminou; // Supondo que você tenha uma flag 'jogoTerminou'
    }

    @Override
    public boolean isReiEmXeque(Cor cor) {
        // A lógica completa de detecção de xeque é complexa e será adicionada depois.
        // Envolve verificar se alguma peça adversária pode atacar o rei.
        // Por enquanto, retornamos false para o fluxo principal funcionar.
        return false;
    }

    @Override
    public Cor getJogadorAtual() {
        return this.jogadorAtual;
    }

    @Override
    public Tabuleiro getTabuleiro() {
        return this.tabuleiro;
    }
}