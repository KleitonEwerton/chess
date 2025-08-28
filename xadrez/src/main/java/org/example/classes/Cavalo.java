package org.example.classes;

import org.example.abstracts.PecaAbstrata;
import org.example.enumerate.Cor;
import org.example.interfaces.Peca;
import org.example.interfaces.Tabuleiro;

import java.util.ArrayList;
import java.util.List;

public class Cavalo extends PecaAbstrata {

    public Cavalo(Cor cor) {
        super(cor);
    }

    @Override
    public List<Posicao> getMovimentosPossiveis(Tabuleiro tabuleiro) {
        List<Posicao> movimentos = new ArrayList<>();
        int linha = this.posicao.getLinha();
        int coluna = this.posicao.getColuna();

        // Todos os 8 movimentos possíveis em "L"
        int[][] offsets = {
                {-2, -1}, {-2, 1}, {-1, -2}, {-1, 2},
                {1, -2}, {1, 2}, {2, -1}, {2, 1}
        };

        for (int[] offset : offsets) {
            Posicao destino = new Posicao(linha + offset[0], coluna + offset[1]);

            if (tabuleiro.isPosicaoValida(destino)) {
                Peca pecaNoDestino = tabuleiro.getPeca(destino);
                // Pode mover se a casa estiver vazia ou tiver uma peça inimiga
                if (pecaNoDestino == null || pecaNoDestino.getCor() != this.getCor()) {
                    movimentos.add(destino);
                }
            }
        }

        return movimentos;
    }

    @Override
    public String toString() {
        return getCor() == Cor.BRANCA ? "♘" : "♞";
    }
}