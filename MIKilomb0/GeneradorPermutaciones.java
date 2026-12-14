public class GeneradorPermutaciones {

    public static void generar(byte n, ListaPermutacion lista) {
        byte[] actual;
        boolean[] usado;

        actual = new byte[n];
        usado = new boolean[n];
        generarRecursivo(0, actual, usado, lista);
    }

    private static void generarRecursivo(int posicion, byte[] actual, boolean[] usado, ListaPermutacion lista) {
        if (posicion == actual.length) {
            ColaPermutacion permutacion = new ColaPermutacion((byte) actual.length);
            for (int i = 0; i < actual.length; i++) {
                permutacion.insertar(actual[i]);
            }
            lista.insertar(permutacion);
            return;
        }

        for (int valor = 0; valor < actual.length; valor++) {
            if (!usado[valor]) {
                usado[valor] = true;
                // Los elementos se generan de 1 a n, igual que las permutaciones del PDF.
                actual[posicion] = (byte) (valor + 1);
                generarRecursivo(posicion + 1, actual, usado, lista);
                usado[valor] = false;
            }
        }
    }
}
