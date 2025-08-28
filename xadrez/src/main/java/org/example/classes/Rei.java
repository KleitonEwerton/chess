package org.example.classes;

import org.example.abstracts.PecaAbstrata;
import org.example.enumerate.Cor;
import org.example.interfaces.Peca;
import org.example.interfaces.Tabuleiro;

import java.util.ArrayList;
import java.util.List;

public class Rei extends PecaAbstrata {

    public Rei(Cor cor) {
        super(cor);
    }

    @Override
    public List<Posicao> getMovimentosPossiveis(Tabuleiro tabuleiro) {
        List<Posicao> movimentos = new ArrayList<>();
        int linha = this.posicao.getLinha();
        int coluna = this.posicao.getColuna();

        // Verifica as 8 casas adjacentes
        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                if (i == 0 && j == 0) {
                    continue; // Pula a própria posição do Rei
                }

                Posicao destino = new Posicao(linha + i, coluna + j);
                if (tabuleiro.isPosicaoValida(destino)) {
                    Peca pecaNoDestino = tabuleiro.getPeca(destino);
                    if (pecaNoDestino == null || pecaNoDestino.getCor() != this.getCor()) {
                        movimentos.add(destino);
                    }
                }
            }
        }

        // Lógica de Roque (Castling) seria adicionada aqui,
        // verificando se o rei e a torre não se moveram e se o caminho está livre.
        // É uma lógica mais complexa que depende do histórico de jogadas.

        return movimentos;
    }

    @Override
    public String toString() {
        return getCor() == Cor.BRANCA ? "♔" : "♚";
    }
}