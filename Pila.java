public class Pila
{
    private Audio[] pila;
    private short cima;
    
    //constructores.
    
    //crea una pila de tamaño predeterminado
    public Pila() 
    {
        this.pila = new Audio[10];
        this.cima = 0;
    }
    
    //crea una pila de tamaño que el usuario desee.
    public Pila(short tamaño) 
    {
        this.pila = new Audio[tamaño];
        this.cima = 0;
    }
  
    public void insertar(Audio audio) {
        if (this.cima < this.pila.length) {
            this.pila[this.cima] = audio;
            this.cima ++;
        }
    }
    
    public Audio quitar() {
        Audio r;
        if (this.cima > 0) {
            this.cima--;
            r = this.pila[this.cima];
            this.pila[this.cima] = null;
        } else {
            r = null;
        }
        return r;
    }
    
    public boolean pilaVacia() {
        boolean r;
        r = this.cima == 0;
        
        return r;
    }
    
    public boolean pilaLlena() {
        boolean r;
        r = this.cima == this.pila.length;
        
        return r;
    }
    
    public void limpiarPila() {
        Audio r;
        while (this.cima > 0) {
            r = this.quitar();
        }
    }
    
    public Audio cimaPila() {
        Audio r;
        
        if (this.pilaVacia()) {
            r = null;
        } else {
            r = this.pila[this.cima - 1];
        }
        return r;
    }
    
    public short tamañoPila() {
        short r;
        r = (short) this.pila.length;
        return r;
    }
    
    public String toString() {
        String r;
        short i;
        
        r = "[";
        
        //variable de control
        for (i=0; i< this.cima; i++) {
            r += this.pila[i].getTitulo() + "|";
        }
        r += ">";
        
        return r;
    }
}