package org.example.classes;

/**
 * Representa uma posição (linha e coluna) no tabuleiro de forma imutável.
 * Usar uma classe em vez de 'int x, int y' torna o código mais legível e seguro.
 */
public final class Posicao {
    private final int linha;
    private final int coluna;

    public Posicao(int linha, int coluna) {
        // Validações podem ser adicionadas aqui (ex: 0-7)
        this.linha = linha;
        this.coluna = coluna;
    }

    public int getLinha() {
        return linha;
    }

    public int getColuna() {
        return coluna;
    }

    @Override
    public String toString() {
        // Converte para notação de xadrez (ex: a1, h8)
        char colunaChar = (char) ('a' + coluna);
        int linhaChar = 8 - linha;
        return "" + colunaChar + linhaChar;
    }

    // É crucial implementar equals() e hashCode() para usar em coleções como HashMap ou HashSet.
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Posicao posicao = (Posicao) o;
        return linha == posicao.linha && coluna == posicao.coluna;
    }

    @Override
    public int hashCode() {
        return 31 * linha + coluna;
    }
}