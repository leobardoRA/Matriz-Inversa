public class MatrizInv {

    public static double[][] inversa(double[][] A) {
        int n = A.length;
        if (n == 0 || A[0].length != n) {
            throw new IllegalArgumentException("La matriz debe ser cuadrada.");
        }

        // Copia de A y creación de la matriz identidad
        double[][] M = new double[n][n];
        double[][] I = new double[n][n];
        for (int i = 0; i < n; i++) {
            System.arraycopy(A[i], 0, M[i], 0, n);
            I[i][i] = 1.0;
        }

        // Eliminación gaussiana con pivoteo parcial
        for (int col = 0; col < n; col++) {
            // Buscar pivote
            int pivoteFila = col;
            double maxAbs = Math.abs(M[pivoteFila][col]);
            for (int r = col + 1; r < n; r++) {
                double val = Math.abs(M[r][col]);
                if (val > maxAbs) {
                    maxAbs = val;
                    pivoteFila = r;
                }
            }

            if (Math.abs(M[pivoteFila][col]) < 1e-12) {
                throw new ArithmeticException("La matriz no es invertible (pivote ~ 0).");
            }

            // Intercambiar filas en M e I
            if (pivoteFila != col) {
                double[] tmp = M[col]; M[col] = M[pivoteFila]; M[pivoteFila] = tmp;
                tmp = I[col]; I[col] = I[pivoteFila]; I[pivoteFila] = tmp;
            }

            // Normalizar la fila del pivote
            double pivote = M[col][col];
            for (int j = 0; j < n; j++) {
                M[col][j] /= pivote;
                I[col][j] /= pivote;
            }

            // Hacer ceros en la columna actual para todas las filas excepto la del pivote
            for (int r = 0; r < n; r++) {
                if (r == col) continue;
                double factor = M[r][col];
                for (int j = 0; j < n; j++) {
                    M[r][j] -= factor * M[col][j];
                    I[r][j] -= factor * I[col][j];
                }
            }
        }

        // I ahora es A^{-1}
        return I;
    }

    // Demo
    public static void main(String[] args) {
        double[][] A = {
            {4, 7},
            {2, 6}
        };

        double[][] inv = inversa(A);

        System.out.println("Inversa:");
        for (double[] fila : inv) {
            for (double x : fila) {
                System.out.printf("%.6f ", x);
            }
            System.out.println();
        }
    }
}