public class ColaPermutacion {
    private byte[] cola;
    private byte frente;
    private byte fin;

    public ColaPermutacion() {
        this.cola = new byte[6];
        this.frente = 0;
        this.fin = 0;
    }

    public ColaPermutacion(byte tamaño) {
        if (tamaño < 0) {
            tamaño = 0;
        }
        this.cola = new byte[tamaño];
        this.frente = 0;
        this.fin = 0;
    }

    public void insertar(byte dato) {
        if (this.fin < this.cola.length) {
            this.cola[this.fin] = dato;
            this.fin++;
        }
    }

    public byte quitar() {
        byte r;

        if (this.frente < this.fin) {
            r = this.cola[this.frente];
            this.frente++;
        } else {
            r = -1;
        }

        return r;
    }

    public boolean colaVacia() {
        boolean r;

        if (this.frente == this.fin) {
            r = true;
        } else {
            r = false;
        }

        return r;
    }

    public boolean colaLlena() {
        boolean r;

        if (this.fin == this.cola.length) {
            r = true;
        } else {
            r = false;
        }

        return r;
    }

    public void limpiarCola() {
        while(this.fin > 0)
        {
            this.fin--;
            this.cola[this.fin]=0;
        }
        this.frente = 0;
        this.fin = 0;
    }

    public byte frente() {
        byte r;
        if (!this.colaVacia()) {
            r = this.cola[this.frente];
        } else {
            r = -1;
        }
        return r;
    }

    public byte[] getElementos() {
        byte[] r;
        int i;

        r = new byte[this.fin - this.frente];

        for (i = 0; i < r.length; i++) {
            r[i] = this.cola[this.frente + i];
        }

        return r;
    }

    public boolean equals(Object objeto) {
        boolean r;
        ColaPermutacion otra;
        byte[] a;
        byte[] b;
        int i;

        r = false;

        if (objeto != null && objeto instanceof ColaPermutacion) {
            otra = (ColaPermutacion) objeto;
            a = this.getElementos();
            b = otra.getElementos();

            if (a.length == b.length) {
                r = true;

                for (i = 0; i < a.length; i++) {
                    if (a[i] != b[i]) {
                        r = false;
                        break;
                    }
                }
            }
        }

        return r;
    }

    public int hashCode() {
        int r;
        byte[] elementos;
        int i;

        elementos = this.getElementos();
        r = 0;

        for (i = 0; i < elementos.length; i++) {
            r = 31 * r + elementos[i];
        }

        return r;
    }

    public String toString() {
        int i;
        String r;

        r = "<";

        for (i = this.frente; i < this.fin; i++) {
            r = r + this.cola[i];
            if (i < this.fin - 1) {
                r = r + "|";
            }
        }
        r = r + ">";
        return r;
    }
}
