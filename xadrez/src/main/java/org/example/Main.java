package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import org.example.classes.JogoXadrez;
import org.example.classes.Posicao;
import org.example.enumerate.Cor;
import org.example.interfaces.Jogo;
import org.example.interfaces.Peca;
import org.example.interfaces.Tabuleiro;

import java.util.Scanner;

/**
 * Ponto de entrada principal para o jogo de xadrez em linha de comando.
 * Esta classe gerencia o ciclo do jogo (game loop), a exibição do tabuleiro
 * e a leitura da entrada do jogador.
 */
public class Main {

    public static void main(String[] args) {
        Jogo jogo = new JogoXadrez();
        Scanner scanner = new Scanner(System.in);

        // O ciclo principal do jogo
        while (!jogo.haVencedor()) {
            imprimirTabuleiro(jogo.getTabuleiro());
            System.out.println("-------------------------");

            Cor jogadorAtual = jogo.getJogadorAtual();
            System.out.println("Turno das: " + jogadorAtual);

            if (jogo.isReiEmXeque(jogadorAtual)) {
                System.out.println("!!! VOCÊ ESTÁ EM XEQUE !!!");
            }

            System.out.print("Digite sua jogada (ex: e2e4): ");
            String jogadaInput = scanner.nextLine().trim().toLowerCase();

            if (jogadaInput.equals("sair")) {
                System.out.println("Jogo encerrado.");
                break;
            }

            if (jogadaInput.length() != 4) {
                System.out.println("Entrada inválida. Use o formato 'a1h8'. Tente novamente.");
                continue;
            }

            try {
                Posicao origem = parsePosicao(jogadaInput.substring(0, 2));
                Posicao destino = parsePosicao(jogadaInput.substring(2, 4));

                boolean sucesso = jogo.realizarJogada(origem, destino);

                if (!sucesso) {
                    System.out.println(">>> Movimento ILEGAL. Tente novamente. <<<");
                }

            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage() + ". Use o formato 'a1h8'. Tente novamente.");
            }
            System.out.println(); // Adiciona uma linha em branco para espaçamento
        }

        scanner.close();

        // Quando o loop terminar, anuncie o resultado
        System.out.println("FIM DE JOGO!");
        // Adicionar lógica para anunciar o vencedor
    }

    /**
     * Imprime uma representação visual do tabuleiro no console, com alinhamento corrigido.
     * Usa System.out.printf para garantir que cada célula tenha uma largura consistente.
     *
     * @param tabuleiro O tabuleiro a ser impresso.
     */
    private static void imprimirTabuleiro(Tabuleiro tabuleiro) {
        System.out.println();
        for (int i = 0; i < 8; i++) {
            System.out.print((8 - i) + " |"); // Espaço antes do símbolo será controlado pelo printf
            for (int j = 0; j < 8; j++) {
                Peca peca = tabuleiro.getPeca(new Posicao(i, j));

                String symbol;
                if (peca == null) {
                    // O ponto central (·) é visualmente mais leve que o '+'
                    symbol = "\uD83D\uDFE8";
                } else {
                    symbol = peca.toString();
                }

                // A "mágica" está aqui:
                // " %s " garante UM espaço antes e UM espaço depois de CADA símbolo.
                // Isso força cada célula a ter a mesma largura total.
                System.out.printf(" %s ", symbol);
            }
            System.out.println(); // Nova linha no final da fileira
        }
        // Ajusta as linhas e coordenadas inferiores para o novo alinhamento
        System.out.println("   +-------------------------+");
        System.out.println("     a  b  c  d  e  f  g  h ");
        System.out.println();
    }

    /**
     * Converte uma string em notação de xadrez (ex: "e2") para um objeto Posicao.
     *
     * @param notacao A string de 2 caracteres.
     * @return Um objeto Posicao correspondente.
     * @throws IllegalArgumentException se a notação for inválida.
     */
    private static Posicao parsePosicao(String notacao) {
        if (notacao == null || notacao.length() != 2) {
            throw new IllegalArgumentException("Notação de posição inválida.");
        }

        char colChar = notacao.charAt(0);
        char linhaChar = notacao.charAt(1);

        if (colChar < 'a' || colChar > 'h' || linhaChar < '1' || linhaChar > '8') {
            throw new IllegalArgumentException("Posição fora do tabuleiro: " + notacao);
        }

        int coluna = colChar - 'a';
        int linha = 8 - (linhaChar - '0');

        return new Posicao(linha, coluna);
    }
}