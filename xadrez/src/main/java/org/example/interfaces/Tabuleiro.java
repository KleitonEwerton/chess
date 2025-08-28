package org.example.interfaces;

import org.example.classes.Posicao;

/**
 * Interface que define as operações essenciais de um tabuleiro de xadrez.
 * Desacopla a lógica do jogo da implementação específica do tabuleiro.
 */
public interface Tabuleiro {

    /**
     * Retorna a peça em uma determinada posição.
     *
     * @param posicao A posição a ser verificada.
     * @return A Peca naquela posição, ou null se a casa estiver vazia.
     */
    Peca getPeca(Posicao posicao);

    /**
     * Coloca uma peça em uma determinada posição no tabuleiro.
     *
     * @param peca    A peça a ser colocada.
     * @param posicao A posição onde a peça será colocada.
     */
    void colocarPeca(Peca peca, Posicao posicao);

    /**
     * Remove uma peça de uma determinada posição.
     *
     * @param posicao A posição da qual a peça será removida.
     * @return A peça que foi removida, ou null se não havia peça.
     */
    Peca removerPeca(Posicao posicao);

    /**
     * Verifica se uma determinada posição está dentro dos limites do tabuleiro.
     *
     * @param posicao A posição a ser validada.
     * @return true se a posição é válida, false caso contrário.
     */
    boolean isPosicaoValida(Posicao posicao);

    void setupInicial();
}