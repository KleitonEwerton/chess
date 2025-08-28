package org.example.interfaces;

import org.example.classes.Posicao;
import org.example.enumerate.Cor;

import java.util.List;

/**
 * Interface que define o contrato para qualquer peça de xadrez.
 * Qualquer classe que implemente Peca DEVE fornecer esta funcionalidade.
 */
public interface Peca {

    /**
     * Retorna a cor da peça.
     */
    Cor getCor();

    /**
     * Retorna a posição atual da peça no tabuleiro.
     */
    Posicao getPosicao();

    /**
     * Define a posição da peça. Usado pelo Tabuleiro ao mover.
     */
    void setPosicao(Posicao posicao);

    /**
     * Calcula e retorna uma lista de todas as posições para as quais esta peça
     * pode se mover legalmente, dado o estado atual do tabuleiro.
     * * @param tabuleiro O tabuleiro atual para verificar colisões e limites.
     *
     * @return Uma lista de objetos Posicao representando os movimentos válidos.
     */
    List<Posicao> getMovimentosPossiveis(Tabuleiro tabuleiro);
}