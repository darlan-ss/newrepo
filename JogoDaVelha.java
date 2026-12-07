import java.util.Scanner;

public class JogoDaVelha {

    static char [][] tabuleiro = new char[3][3];
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {


        inicializarTabuleiro();

        int jogador = 1;
        boolean venceu = false;
        int jogadas = 0;

        while (!venceu && jogadas < 9) {

            exibirTabuleiro();

            System.out.println("Jogador " + jogador);

            System.out.print("Digite a linha (0-2): ");
            int linha = scanner.nextInt();

            System.out.print("Digite a coluna (0-2): ");
            int coluna = scanner.nextInt();

            // Verifica se a posição é válida
            if (linha < 0 || linha > 2 || coluna < 0 || coluna > 2) {
                System.out.println("Posição inválida!");
                continue;
            }

            // Verifica se a posição está ocupada
            if (tabuleiro[linha][coluna] != ' ') {
                System.out.println("Essa posição já está ocupada!");
                continue;
            }

            // Marca a jogada do jogador
            if (jogador == 1) {
                tabuleiro[linha][coluna] = 'X';
            } else {
                tabuleiro[linha][coluna] = 'O';
            }

            jogadas++;

            // Verifica se alguém venceu
            if (verificarVitoria()) {
                exibirTabuleiro();
                System.out.println("Jogador " + jogador + " venceu!");
                venceu = true;
            } else {
                // Alterna o jogador
                jogador = (jogador == 1) ? 2 : 1;
            }
        }

        if (!venceu) {
            exibirTabuleiro();
            System.out.println("Empate!");
        }

        scanner.close();
    }

    // Inicializa o tabuleiro
    public static void inicializarTabuleiro() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                tabuleiro[i][j] = ' ';
            }
        }
    }

    // Exibe o tabuleiro
    public static void exibirTabuleiro() {
        System.out.println("\n  0   1   2");
        for (int i = 0; i < 3; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < 3; j++) {
                System.out.print(" " + tabuleiro[i][j] + " ");

                if (j < 2) {
                    System.out.print("|");
                }
            }
            System.out.println();

            if (i < 2) {
                System.out.println("  ---+---+---");
            }
        }
        System.out.println();
    }

    // Verifica todas as possibilidades de vitória
    public static boolean verificarVitoria() {

        // Verifica as linhas
        for (int i = 0; i < 3; i++) {
            if (tabuleiro[i][0] == tabuleiro[i][1] &&
                    tabuleiro[i][1] == tabuleiro[i][2] &&
                    tabuleiro[i][0] != ' ') {
                return true;
            }
        }

        // Verifica as colunas
        for (int i = 0; i < 3; i++) {
            if (tabuleiro[0][i] == tabuleiro[1][i] &&
                    tabuleiro[1][i] == tabuleiro[2][i] &&
                    tabuleiro[0][i] != ' ') {
                return true;
            }
        }

        // Verifica a diagonal principal
        if (tabuleiro[0][0] == tabuleiro[1][1] &&
                tabuleiro[1][1] == tabuleiro[2][2] &&
                tabuleiro[0][0] != ' ') {
            return true;
        }

        // Verifica a diagonal secundária
        if (tabuleiro[0][2] == tabuleiro[1][1] &&
                tabuleiro[1][1] == tabuleiro[2][0] &&
                tabuleiro[0][2] != ' ') {
            return true;
        }

        return false;

    }
}
