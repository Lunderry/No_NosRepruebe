
public class ColaPermutacion {
    private byte[] cola;
    private byte frente;
    private byte fin;

    public ColaPermutacion() {
        this.cola = new byte[10];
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
        int i;

        for (i = this.frente; i < this.fin; i++) {
            this.cola[i] = -1;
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

    private byte tamañoCola() {
        byte r;
        r = (byte) this.cola.length;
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
