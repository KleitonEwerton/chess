package org.example.classes;

import org.example.enumerate.Cor;
import org.example.interfaces.Peca;
import org.example.interfaces.Tabuleiro;

public class TabuleiroXadrez implements Tabuleiro {

    private final Peca[][] casas;
    private static final int TAMANHO = 8;

    public TabuleiroXadrez() {
        this.casas = new Peca[TAMANHO][TAMANHO];
        // O setupInicial foi movido para o construtor do JogoXadrez,
        // mas pode ser chamado aqui se preferir um tabuleiro que sempre começa pronto.
    }

    /**
     * Posiciona todas as peças em suas casas iniciais para o começo de um jogo.
     */
    @Override
    public void setupInicial() {
        // --- PEÇAS BRANCAS ---

        // Peças principais
        colocarPeca(new Torre(Cor.BRANCA), new Posicao(7, 0));
        colocarPeca(new Cavalo(Cor.BRANCA), new Posicao(7, 1));
        colocarPeca(new Bispo(Cor.BRANCA), new Posicao(7, 2));
        colocarPeca(new Dama(Cor.BRANCA), new Posicao(7, 3));
        colocarPeca(new Rei(Cor.BRANCA), new Posicao(7, 4));
        colocarPeca(new Bispo(Cor.BRANCA), new Posicao(7, 5));
        colocarPeca(new Cavalo(Cor.BRANCA), new Posicao(7, 6));
        colocarPeca(new Torre(Cor.BRANCA), new Posicao(7, 7));

        // Peões
        for (int i = 0; i < TAMANHO; i++) {
            colocarPeca(new Peao(Cor.BRANCA), new Posicao(6, i));
        }

        // --- PEÇAS PRETAS ---

        // Peças principais
        colocarPeca(new Torre(Cor.PRETA), new Posicao(0, 0));
        colocarPeca(new Cavalo(Cor.PRETA), new Posicao(0, 1));
        colocarPeca(new Bispo(Cor.PRETA), new Posicao(0, 2));
        colocarPeca(new Dama(Cor.PRETA), new Posicao(0, 3));
        colocarPeca(new Rei(Cor.PRETA), new Posicao(0, 4));
        colocarPeca(new Bispo(Cor.PRETA), new Posicao(0, 5));
        colocarPeca(new Cavalo(Cor.PRETA), new Posicao(0, 6));
        colocarPeca(new Torre(Cor.PRETA), new Posicao(0, 7));

        // Peões
        for (int i = 0; i < TAMANHO; i++) {
            colocarPeca(new Peao(Cor.PRETA), new Posicao(1, i));
        }
    }

    @Override
    public Peca getPeca(Posicao posicao) {
        if (!isPosicaoValida(posicao)) return null;
        return casas[posicao.getLinha()][posicao.getColuna()];
    }

    @Override
    public void colocarPeca(Peca peca, Posicao posicao) {
        if (!isPosicaoValida(posicao)) {
            // Lançar uma exceção poderia ser uma boa prática aqui
            return;
        }
        casas[posicao.getLinha()][posicao.getColuna()] = peca;
        if (peca != null) {
            peca.setPosicao(posicao);
        }
    }

    @Override
    public Peca removerPeca(Posicao posicao) {
        Peca pecaRemovida = getPeca(posicao);
        if (pecaRemovida != null) {
            // Remove a referência da peça para a posição
            pecaRemovida.setPosicao(null);
            casas[posicao.getLinha()][posicao.getColuna()] = null;
        }
        return pecaRemovida;
    }

    @Override
    public boolean isPosicaoValida(Posicao posicao) {
        if (posicao == null) return false;
        int linha = posicao.getLinha();
        int coluna = posicao.getColuna();
        return linha >= 0 && linha < TAMANHO && coluna >= 0 && coluna < TAMANHO;
    }
}