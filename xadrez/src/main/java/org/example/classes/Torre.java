package org.example.classes;

import org.example.abstracts.PecaAbstrata;
import org.example.enumerate.Cor;
import org.example.interfaces.Tabuleiro;

import java.util.ArrayList;
import java.util.List;


public class Torre extends PecaAbstrata {

    public Torre(Cor cor) {
        super(cor);
    }

    @Override
    public List<Posicao> getMovimentosPossiveis(Tabuleiro tabuleiro) {
        List<Posicao> movimentos = new ArrayList<>();

        // Cima
        explorarDirecao(movimentos, tabuleiro, -1, 0);
        // Baixo
        explorarDirecao(movimentos, tabuleiro, 1, 0);
        // Esquerda
        explorarDirecao(movimentos, tabuleiro, 0, -1);
        // Direita
        explorarDirecao(movimentos, tabuleiro, 0, 1);

        return movimentos;
    }

    @Override
    public String toString() {
        return getCor() == Cor.BRANCA ? "♖" : "♜";
    }
}