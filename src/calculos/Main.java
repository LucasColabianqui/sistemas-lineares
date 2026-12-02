package calculos;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Entrada de dados
        System.out.println("Digite o número de equações: ");
        int nEquacoes = scanner.nextInt();
        
        System.out.println("Digite o número de variáveis: ");
        int nVariaveis = scanner.nextInt();

        double[][] matriz = new double[nEquacoes][nVariaveis];
        double[] vetorB = new double[nEquacoes];

        System.out.println("Digite os valores da matriz A:");
        for (int i = 0; i < nEquacoes; i++) {
            for (int j = 0; j < nVariaveis; j++) {
                System.out.printf("A[%d][%d] = ", i + 1, j + 1);
                matriz[i][j] = scanner.nextDouble();
            }
        }

        System.out.println("Digite os valores do vetor B:");
        for (int i = 0; i < nEquacoes; i++) {
            System.out.printf("B[%d] = ", i + 1);
            vetorB[i] = scanner.nextDouble();
        }

        // Exibe o sistema linear digitado
        System.out.println("\nSistema linear digitado:");
        for (int i = 0; i < nEquacoes; i++) {
            for (int j = 0; j < nVariaveis; j++) {
                System.out.printf("%.2f x%d ", matriz[i][j], j + 1);
                if (j < nVariaveis - 1) {
                    System.out.print("+ ");
                }
            }
            System.out.printf("= %.2f\n", vetorB[i]);
        }

        // Escolha do método
        System.out.println("\nEscolha o método de resolução:");
        System.out.println("1 - Método de Cramer");
        System.out.println("2 - Método de Gauss-Jacobi");
        System.out.println("3 - Método de Gauss-Seidel");
        int escolha = scanner.nextInt();

        switch (escolha) {
            case 1:
                // Método de Cramer
                try {
                    double[] solucoesCramer = Cramer.solucao(matriz, vetorB);
                    System.out.println("\nSoluções pelo método de Cramer:");
                    for (int i = 0; i < solucoesCramer.length; i++) {
                        System.out.printf("x%d = %.6f\n", i + 1, solucoesCramer[i]);
                    }
                } catch (IllegalArgumentException e) {
                    System.out.println("Erro: " + e.getMessage());
                }
                break;
            case 2:
                // Método de Gauss-Jacobi
                System.out.println("Digite o número máximo de iterações:");
                int maxIteracoesJacobi = scanner.nextInt();
                System.out.println("Digite a tolerância:");
                double toleranciaJacobi = scanner.nextDouble();

                double[] solucoesJacobi = GaussJacob.solucao(matriz, vetorB, new double[nVariaveis], maxIteracoesJacobi, toleranciaJacobi);
                System.out.println("\nSoluções pelo método de Gauss-Jacobi:");
                for (int i = 0; i < solucoesJacobi.length; i++) {
                    System.out.printf("x%d = %.6f\n", i + 1, solucoesJacobi[i]);
                }
                break;
            case 3:
                // Método de Gauss-Seidel
                System.out.println("Digite o número máximo de iterações:");
                int maxIteracoesSeidel = scanner.nextInt();
                System.out.println("Digite a tolerância:");
                double toleranciaSeidel = scanner.nextDouble();

                double[] solucoesSeidel = GaussSeidel.solucao(matriz, vetorB, new double[nVariaveis], maxIteracoesSeidel, toleranciaSeidel);
                System.out.println("\nSoluções pelo método de Gauss-Seidel:");
                for (int i = 0; i < solucoesSeidel.length; i++) {
                    System.out.printf("x%d = %.6f\n", i + 1, solucoesSeidel[i]);
                }
                break;
            default:
                System.out.println("Opção inválida.");
                break;
        }

        scanner.close();
    }
}
