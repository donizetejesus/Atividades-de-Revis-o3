// questao03_labirinto/Main.java

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static char[][] labirinto;
    private static int linhas, colunas;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o labirinto linha por linha (use '.' caminho, '#' parede, 'E' entrada, 'S' saída).");
        System.out.println("Linha vazia para terminar:");

        List<String> linhasList = new ArrayList<>();
        while (true) {
            String linha = sc.nextLine();
            if (linha.isEmpty()) break;
            linhasList.add(linha);
        }

        if (linhasList.isEmpty()) {
            System.out.println("Labirinto vazio.");
            return;
        }

        linhas = linhasList.size();
        colunas = linhasList.get(0).length();
        labirinto = new char[linhas][colunas];

        for (int i = 0; i < linhas; i++) {
            labirinto[i] = linhasList.get(i).toCharArray();
        }

        int[] entrada = encontrar('E');
        int[] saida = encontrar('S');

        if (entrada == null || saida == null) {
            System.out.println("Entrada ou saída não encontrada.");
            return;
        }

        if (resolver(entrada[0], entrada[1], saida)) {
            System.out.println("\nCaminho encontrado:");
            imprimirLabirinto();
        } else {
            System.out.println("Labirinto sem saída.");
        }
    }

    private static int[] encontrar(char alvo) {
        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                if (labirinto[i][j] == alvo) {
                    return new int[]{i, j};
                }
            }
        }
        return null;
    }

    private static boolean resolver(int i, int j, int[] saida) {

        if (i < 0 || i >= linhas || j < 0 || j >= colunas || labirinto[i][j] == '#') {
            return false;
        }

        if (labirinto[i][j] == '*' && !(i == saida[0] && j == saida[1])) {
            return false;
        }

        if (i == saida[0] && j == saida[1]) {
            return true;
        }

       
        if (labirinto[i][j] != 'E') {
            labirinto[i][j] = '*';
        }

       
        int[][] movimentos = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        for (int[] mov : movimentos) {
            if (resolver(i + mov[0], j + mov[1], saida)) {
                return true;
            }
        }

       
        if (labirinto[i][j] != 'E') {
            labirinto[i][j] = '.';
        }
        return false;
    }

    private static void imprimirLabirinto() {
        for (char[] linha : labirinto) {
            System.out.println(new String(linha));
        }
    }
}