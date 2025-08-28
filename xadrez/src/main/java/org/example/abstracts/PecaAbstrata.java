package org.example.abstracts;

import org.example.classes.Posicao;
import org.example.enumerate.Cor;
import org.example.interfaces.Peca;
import org.example.interfaces.Tabuleiro;

import java.util.List;

public abstract class PecaAbstrata implements Peca {

    protected final Cor cor;
    protected Posicao posicao;

    public PecaAbstrata(Cor cor) {
        this.cor = cor;
        this.posicao = null;
    }

    @Override
    public Cor getCor() {
        return cor;
    }

    @Override
    public Posicao getPosicao() {
        return posicao;
    }

    @Override
    public void setPosicao(Posicao posicao) {
        this.posicao = posicao;
    }

    @Override
    public abstract List<Posicao> getMovimentosPossiveis(Tabuleiro tabuleiro);

    /**
     * Método auxiliar para calcular movimentos em uma direção contínua (usado por Torre, Bispo e Dama).
     *
     * @param movimentos A lista de movimentos a ser preenchida.
     * @param tabuleiro  O estado atual do tabuleiro.
     * @param dLinha     A mudança na linha para cada passo (-1 para cima, 1 para baixo, 0 para horizontal).
     * @param dColuna    A mudança na coluna para cada passo (-1 para esquerda, 1 para direita, 0 para vertical).
     */
    protected void explorarDirecao(List<Posicao> movimentos, Tabuleiro tabuleiro, int dLinha, int dColuna) {
        Posicao proximaPosicao = new Posicao(this.posicao.getLinha() + dLinha, this.posicao.getColuna() + dColuna);

        while (tabuleiro.isPosicaoValida(proximaPosicao)) {
            Peca pecaNoDestino = tabuleiro.getPeca(proximaPosicao);

            if (pecaNoDestino == null) {
                // Casa vazia, adiciona à lista e continua na mesma direção
                movimentos.add(proximaPosicao);
            } else {
                if (pecaNoDestino.getCor() != this.getCor()) {
                    // Casa ocupada por inimigo, adiciona (captura) e para
                    movimentos.add(proximaPosicao);
                }
                // Para em ambos os casos (peça amiga ou inimiga)
                break;
            }
            proximaPosicao = new Posicao(proximaPosicao.getLinha() + dLinha, proximaPosicao.getColuna() + dColuna);
        }
    }
}