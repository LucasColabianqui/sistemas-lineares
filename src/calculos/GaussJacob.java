package calculos;

import java.util.Arrays;

public class GaussJacob {
    
    public static double[] solucao(double[][] matriz, double[] vetorR, double[] chuteInicial, int maxIteracoes, double tolerancia) {
        int n = matriz.length;
        double[] xAtual = chuteInicial.clone();  // Usa o chute inicial fornecido
        double[] xProximo = new double[n];

        for (int iteracao = 0; iteracao < maxIteracoes; iteracao++) {
            for (int i = 0; i < n; i++) {
                double soma = 0.0;

                for (int j = 0; j < n; j++) {
                    if (i != j) {
                        soma += matriz[i][j] * xAtual[j];
                    }
                }

                xProximo[i] = (vetorR[i] - soma) / matriz[i][i];
            }

            // Verifica convergência
            if (convergiu(xAtual, xProximo, tolerancia)) {
                break;
            }

            // Atualiza xAtual para a próxima iteração
            System.arraycopy(xProximo, 0, xAtual, 0, n);
        }

        return xProximo;
    }

    private static boolean convergiu(double[] xAtual, double[] xProximo, double tolerancia) {
        for (int i = 0; i < xAtual.length; i++) {
            if (Math.abs(xProximo[i] - xAtual[i]) > tolerancia) {
                return false;
            }
        }
        return true;
    }
}
