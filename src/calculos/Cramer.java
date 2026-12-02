package calculos;

public class Cramer {
	
	public static double[] solucao(double[][] matriz, double[] vetorResult) {
		int n = matriz.length;
		double[] vetorSolucao = new double [n];
		double detMatriz = determinante (matriz);
			
			if (detMatriz == 0) {
				throw new IllegalArgumentException ("A matriz é singular e não tem solução única.");
			}
			
			for (int i = 0; i < n; i++) {
				double[][] tempMatriz = trocarCol(matriz, vetorResult, i);
				vetorSolucao[i] = determinante(tempMatriz) / detMatriz;
			}
			
			return vetorSolucao;
	}
	
	
	
	
	private static double determinante (double[][] matriz) {
		int n = matriz.length;
		
		if (n == 1) return matriz [0][0];
		
		if (n == 2 ) return matriz [0][0] * matriz [1][1] - matriz [0][1] * matriz [1][0];
		
		double det = 0.0;
		
		for (int j = 0; j < n; j++) {
			det += Math.pow(-1, j) * matriz [0][j] * determinante(submatriz(matriz, 0, j));
		}
		return det;
	}
	
	private static double[][] submatriz (double[][] matriz, int lin, int col){
		int n = matriz.length;
		double[][] submatriz = new double [n-1][n-1];
		
	    for (int i = 0, mi = 0; i < n; i++) {
	        if (i == lin) continue; 
	        for (int j = 0, mj = 0; j < n; j++) {
	            if (j == col) continue; 
	            submatriz[mi][mj++] = matriz[i][j]; 
	        }
	        mi++;
	    }
	    
	    return submatriz;
	}

	private static double[][] trocarCol(double[][] matriz, double[] vetorResult, int col) {
		int n = matriz.length;
		double[][] novaMatriz = new double [n][n];
		
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				novaMatriz[i][j] = (j == col) ? vetorResult[i] : matriz[i][j];
			}
		}
		return novaMatriz;
	}
}
