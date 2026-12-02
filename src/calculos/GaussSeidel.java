package calculos;

public class GaussSeidel {

    public static double[] solucao(double[][] matriz, double[] vetorR, double[] chuteInicial, int maxIteracoes, double tolerancia) {
        int n = matriz.length;
        
        // Verifica se a matriz é diagonalmente dominante
        if (!isDiagonalDominante(matriz)) {
            throw new IllegalArgumentException("A matriz não é diagonalmente dominante. O método de Gauss-Seidel pode não convergir.");
        }

        double[] xAtual = chuteInicial.clone(); // Usa o chute inicial fornecido

        for (int iteracao = 0; iteracao < maxIteracoes; iteracao++) {
            double[] xAnterior = xAtual.clone(); // Armazena o valor anterior para verificar convergência

            for (int i = 0; i < n; i++) {
                double soma = 0.0;

                for (int j = 0; j < n; j++) {
                    if (i != j) {
                        soma += matriz[i][j] * xAtual[j];
                    }
                }
                xAtual[i] = (vetorR[i] - soma) / matriz[i][i];
            }

            // Calcular e exibir o erro absoluto e relativo
            double erroAbsoluto = calcularErro(xAnterior, xAtual);
            double erroRelativo = calcularErroRelativo(xAnterior, xAtual);
            System.out.println("Iteração " + iteracao + ", Erro Absoluto: " + erroAbsoluto + ", Erro Relativo: " + erroRelativo);

            // Verifica convergência
            if (convergiu(xAnterior, xAtual, tolerancia)) {
                break;
            }
        }
        return xAtual;
    }

    private static boolean convergiu(double[] xAnterior, double[] xAtual, double tolerancia) {
        for (int i = 0; i < xAtual.length; i++) {
            if (Math.abs(xAtual[i] - xAnterior[i]) > tolerancia) {
                return false;
            }
        }
        return true;
    }

    private static double calcularErro(double[] xAnterior, double[] xAtual) {
        double erroMax = 0.0;
        for (int i = 0; i < xAtual.length; i++) {
            double erro = Math.abs(xAtual[i] - xAnterior[i]);
            if (erro > erroMax) {
                erroMax = erro;
            }
        }
        return erroMax; // Retorna o maior erro absoluto entre as variáveis
    }

    private static double calcularErroRelativo(double[] xAnterior, double[] xAtual) {
        double erroRelativoMax = 0.0;
        for (int i = 0; i < xAtual.length; i++) {
            if (xAtual[i] != 0) { // Para evitar divisão por zero
                double erroRelativo = Math.abs((xAtual[i] - xAnterior[i]) / xAtual[i]);
                if (erroRelativo > erroRelativoMax) {
                    erroRelativoMax = erroRelativo;
                }
            }
        }
        return erroRelativoMax; // Retorna o maior erro relativo
    }

    private static boolean isDiagonalDominante(double[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            double soma = 0.0;
            for (int j = 0; j < matriz.length; j++) {
                if (i != j) {
                    soma += Math.abs(matriz[i][j]);
                }
            }
            if (Math.abs(matriz[i][i]) < soma) {
                return false; // Não é diagonalmente dominante
            }
        }
        return true; // A matriz é diagonalmente dominante
    }
}
