public class MatrizCostos {
    private int[][] matriz;
    private byte tamaño;

    public MatrizCostos() {
        this.tamaño = 0;
        this.matriz = new int[0][0];
    }

    public MatrizCostos(byte tamaño) {
        if (tamaño < 0) {
            tamaño = 0;
        }
        this.tamaño = tamaño;
        this.matriz = new int[tamaño][tamaño];
    }

    public void setCosto(int i, int j, int costo) {
        if (i >= 0 && i < this.tamaño && j >= 0 && j < this.tamaño) {
            this.matriz[i][j] = costo;
            this.matriz[j][i] = costo;
        }
    }

    public int getCosto(int i, int j) {
        int r;

        if (i >= 0 && i < this.tamaño && j >= 0 && j < this.tamaño) {
            r = this.matriz[i][j];
        } else {
            r = -1;
        }
        return r;
    }

    public byte getTamaño() {
        return this.tamaño;
    }

    public String toString() {
        String r;

        for (int i = 0; i < this.tamaño; i++) {
            r = "";
            for (int j = 0; j < this.tamaño; j++) {
                r += this.matriz[i][j];
                if (j < this.tamaño - 1) {
                    r += " ";
                }
            }
        }

        return r;
    }
}