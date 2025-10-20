import java.util.Stack;

public class Main {

    public static Posicao encontrarRato(char[][] lab) {
        for (int i = 0; i < lab.length; i++) {
            for (int j = 0; j < lab[0].length; j++) {
                if (lab[i][j] == 'R') {
                    return new Posicao(i, j);
                }
            }
        }
        return null;
    }

    public static void imprimirLabirinto(char[][] lab) {
        for (int i = 0; i < lab.length; i++) {
            for (int j = 0; j < lab[0].length; j++) {
                System.out.print(lab[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int tamanho = 10;
        char[][] lab = Labirinto.gerarLabirinto(tamanho);

        Posicao inicio = encontrarRato(lab);
        if (inicio == null) {
            System.out.println("Erro: rato não encontrado!");
            return;
        }

        Stack<Posicao> pilha = new Stack<>();
        pilha.push(inicio);

        boolean encontrouQueijo = false;

        while (!pilha.isEmpty() && !encontrouQueijo) {
            Posicao atual = pilha.peek();

            if (lab[atual.linha][atual.coluna] == 'Q') {
                encontrouQueijo = true;
                break;
            }

            if (lab[atual.linha][atual.coluna] == '.' || lab[atual.linha][atual.coluna] == 'R') {
                lab[atual.linha][atual.coluna] = 'o';
            }

            Posicao proximo = null;

            if (Labirinto.podeAndar(lab, atual.linha, atual.coluna + 1)) {
                proximo = new Posicao(atual.linha, atual.coluna + 1);
            } else if (Labirinto.podeAndar(lab, atual.linha + 1, atual.coluna)) {
                proximo = new Posicao(atual.linha + 1, atual.coluna);
            } else if (Labirinto.podeAndar(lab, atual.linha, atual.coluna - 1)) {
                proximo = new Posicao(atual.linha, atual.coluna - 1);
            } else if (Labirinto.podeAndar(lab, atual.linha - 1, atual.coluna)) {
                proximo = new Posicao(atual.linha - 1, atual.coluna);
            }

            if (proximo != null) {
                pilha.push(proximo);
            } else {
                lab[atual.linha][atual.coluna] = 'x';
                pilha.pop();
            }

            // Animação
            try {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            } catch (Exception e) {
                for (int i = 0; i < 50; i++)
                    System.out.println();
            }

            imprimirLabirinto(lab);

            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println();
        if (!encontrouQueijo) {
            System.out.println("Impossível achar o queijo!");
        } else {
            System.out.println("Queijo encontrado!");
        }
    }
}
