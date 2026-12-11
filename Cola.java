package No_NosRepruebe;

public class Cola
{
    private Audio[] cola;    
    private short frente;
    private short fin;

    public Cola() { 
        this.cola = new Audio[10];
        this.frente = 0;
        this.fin = 0;
    }
    
    public Cola(short tamaño) {
        this.cola = new Audio[tamaño];
        this.frente = 0;
        this.fin = 0;
    }
    
    public void insertar(Audio dato) {
        if (this.fin < this.cola.length) {
            this.cola[this.fin] = dato;
            this.fin++;
        }
    }
    
    public Audio quitar() {
        Audio r;
        
        if (this.frente < this.fin) {
            r = this.cola[this.frente];
            this.cola[this.frente] = null;
            this.frente++;
        } else {
            r = null;
        }
        
        return r;
    }
    
    public boolean colaVacia() {
        boolean r;
        r = this.frente == this.fin;
        return r;
    }
    public boolean colaLlena() {
        boolean r;
        r = this.fin == this.cola.length;
        return r;
    }
    
    public void limpiarCola() {
        Audio r;
        while (this.frente < this.fin) {
            r = this.quitar();
        }
        this.frente = 0;
        this.fin = 0;
    }
    
    public Audio frente() {
        Audio r;
        if (!this.colaVacia()) {
            r = this.cola[this.frente];
        } else {
            r = null;
        }
        return r;
    }
    
    public short tamañoCola() {
        short r;
        r = (short) this.cola.length;
        return r;
    }
    
    public String toString() {
        short i;
        String r;
        
        r = "<";
        
        for (i = this.frente; i < this.fin; i++) {
            r = r + this.cola[i].getTitulo();
            if (i < this.fin - 1) {
                r = r + "|";
            }
        }
        r = r + "<";
        return r;
    }
}



