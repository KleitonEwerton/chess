package org.example.classes;

import org.example.abstracts.PecaAbstrata;
import org.example.enumerate.Cor;
import org.example.interfaces.Peca;
import org.example.interfaces.Tabuleiro;

import java.util.ArrayList;
import java.util.List;

public class Peao extends PecaAbstrata {

    // Poderíamos adicionar um booleano 'primeiroMovimento' para simplificar,
    // mas verificar pela posição inicial é mais robusto.
    public Peao(Cor cor) {
        super(cor);
    }

    @Override
    public List<Posicao> getMovimentosPossiveis(Tabuleiro tabuleiro) {
        List<Posicao> movimentos = new ArrayList<>();
        int linha = this.posicao.getLinha();
        int coluna = this.posicao.getColuna();

        // A direção do movimento depende da cor
        int direcao = (this.getCor() == Cor.BRANCA) ? -1 : 1;

        // 1. Movimento simples para frente
        Posicao umPasso = new Posicao(linha + direcao, coluna);
        if (tabuleiro.isPosicaoValida(umPasso) && tabuleiro.getPeca(umPasso) == null) {
            movimentos.add(umPasso);

            // 2. Movimento duplo no primeiro lance
            int linhaInicial = (this.getCor() == Cor.BRANCA) ? 6 : 1;
            Posicao doisPassos = new Posicao(linha + 2 * direcao, coluna);
            if (this.posicao.getLinha() == linhaInicial && tabuleiro.getPeca(doisPassos) == null) {
                movimentos.add(doisPassos);
            }
        }

        // 3. Movimento de Captura na Diagonal
        int[] colunasCaptura = {coluna - 1, coluna + 1};
        for (int c : colunasCaptura) {
            Posicao posCaptura = new Posicao(linha + direcao, c);
            if (tabuleiro.isPosicaoValida(posCaptura)) {
                Peca pecaNoDestino = tabuleiro.getPeca(posCaptura);
                if (pecaNoDestino != null && pecaNoDestino.getCor() != this.getCor()) {
                    movimentos.add(posCaptura);
                }
            }
        }

        // Lógica para 'En Passant' e 'Promoção' seriam tratadas aqui ou
        // na classe Jogo, pois dependem do estado geral do jogo (última jogada, etc.).

        return movimentos;
    }

    @Override
    public String toString() {
        return getCor() == Cor.BRANCA ? "♙" : "♟";
    }
}