import java.util.Random;

public class Labirinto {

    public static char[][] gerarLabirinto(int tamanho) {
        char[][] lab = new char[tamanho][tamanho];
        Random rand = new Random();

        // Gera paredes (#) e caminhos (.)
        for (int i = 0; i < tamanho; i++) {
            for (int j = 0; j < tamanho; j++) {
                lab[i][j] = rand.nextInt(100) < 70 ? '.' : '#'; // 70% chance de caminho
            }
        }

        // Rato no início
        lab[0][0] = 'R';
        // Queijo no final
        lab[tamanho - 1][tamanho - 1] = 'Q';

        return lab;
    }

    public static boolean podeAndar(char[][] lab, int linha, int coluna) {
        return linha >= 0 && linha < lab.length &&
                coluna >= 0 && coluna < lab[0].length &&
                (lab[linha][coluna] == '.' || lab[linha][coluna] == 'Q');
    }
}
