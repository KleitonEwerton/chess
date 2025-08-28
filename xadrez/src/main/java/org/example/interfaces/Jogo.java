package org.example.interfaces;

import org.example.classes.Posicao;
import org.example.enumerate.Cor;

/**
 * Interface que define o fluxo principal e as regras de um jogo de xadrez.
 */
public interface Jogo {

    /**
     * Inicia ou reinicia o jogo, colocando as peças em suas posições iniciais.
     */
    void iniciarJogo();

    /**
     * Tenta executar uma jogada de uma posição de origem para uma de destino.
     *
     * @param origem  A posição da peça a ser movida.
     * @param destino A posição para onde a peça deve se mover.
     * @return true se a jogada foi bem-sucedida, false caso contrário.
     */
    boolean realizarJogada(Posicao origem, Posicao destino);

    /**
     * Verifica se o jogo terminou com um vencedor.
     *
     * @return true se há um xeque-mate.
     */
    boolean haVencedor();

    /**
     * Verifica o estado de xeque para um determinado jogador.
     *
     * @param cor A cor do jogador a ser verificado.
     * @return true se o rei da cor especificada está em xeque.
     */
    boolean isReiEmXeque(Cor cor);

    /**
     * Retorna a cor do jogador cujo turno é o atual.
     */
    Cor getJogadorAtual();

    /**
     * Retorna o tabuleiro do jogo.
     */
    Tabuleiro getTabuleiro();

    void trocarTurno();
}