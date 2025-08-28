package org.example.classes;

import org.example.abstracts.PecaAbstrata;
import org.example.enumerate.Cor;
import org.example.interfaces.Tabuleiro;

import java.util.ArrayList;
import java.util.List;

public class Bispo extends PecaAbstrata {

    public Bispo(Cor cor) {
        super(cor);
    }

    @Override
    public List<Posicao> getMovimentosPossiveis(Tabuleiro tabuleiro) {
        List<Posicao> movimentos = new ArrayList<>();

        // Diagonal Superior Direita
        explorarDirecao(movimentos, tabuleiro, -1, 1);
        // Diagonal Superior Esquerda
        explorarDirecao(movimentos, tabuleiro, -1, -1);
        // Diagonal Inferior Direita
        explorarDirecao(movimentos, tabuleiro, 1, 1);
        // Diagonal Inferior Esquerda
        explorarDirecao(movimentos, tabuleiro, 1, -1);

        return movimentos;
    }

    @Override
    public String toString() {
        return getCor() == Cor.BRANCA ? "♗" : "♝";
    }
}