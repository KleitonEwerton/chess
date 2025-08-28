package org.example.classes;

import org.example.abstracts.PecaAbstrata;
import org.example.enumerate.Cor;
import org.example.interfaces.Tabuleiro;

import java.util.ArrayList;
import java.util.List;

public class Dama extends PecaAbstrata {

    public Dama(Cor cor) {
        super(cor);
    }

    @Override
    public List<Posicao> getMovimentosPossiveis(Tabuleiro tabuleiro) {
        List<Posicao> movimentos = new ArrayList<>();

        // Movimentos da Torre
        explorarDirecao(movimentos, tabuleiro, -1, 0); // Cima
        explorarDirecao(movimentos, tabuleiro, 1, 0);  // Baixo
        explorarDirecao(movimentos, tabuleiro, 0, -1); // Esquerda
        explorarDirecao(movimentos, tabuleiro, 0, 1);  // Direita

        // Movimentos do Bispo
        explorarDirecao(movimentos, tabuleiro, -1, 1); // Diagonal Sup. Dir.
        explorarDirecao(movimentos, tabuleiro, -1, -1);// Diagonal Sup. Esq.
        explorarDirecao(movimentos, tabuleiro, 1, 1);  // Diagonal Inf. Dir.
        explorarDirecao(movimentos, tabuleiro, 1, -1); // Diagonal Inf. Esq.

        return movimentos;
    }

    @Override
    public String toString() {
        return getCor() == Cor.BRANCA ? "♕" : "♛";
    }
}