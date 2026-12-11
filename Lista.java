public class Lista {
    private NodoDeLista inicio;

    public Lista() {}
    
    public Lista(Audio dato) {
        this.inicio = new NodoDeLista(dato);
    }
    
    public void insertar(Audio dato) {
        NodoDeLista actual;
        NodoDeLista nuevo;
        
        nuevo = new NodoDeLista(dato);
            
        if (this.listaLlena()) {
            actual = this.inicio;        
        
            while (actual.getSiguiente() != null) {
                actual = actual.getSiguiente();
            }
            actual.setSiguiente(nuevo);
        } else {
            this.inicio = nuevo;
        }
    }
    
    public Audio quitar(String titulo) {
        Audio r;
        NodoDeLista actual;
        NodoDeLista anterior;
        NodoDeLista aux;
        
        if (this.inicio == null) {
            r = null;
        } else {
            actual = this.inicio;
            anterior = null;
            
            //un recorrido es brincar entre los nodos
            while(actual.getSiguiente() != null && actual.getDato().getTitulo() != titulo) {
                anterior = actual;
                actual = actual.getSiguiente();
            }
            if (actual.getDato().getTitulo() == titulo) {
                r = actual.getDato(); //desencapsulando
                
                if (anterior ==  null) {
                    aux = actual.getSiguiente();
                    this.inicio = aux;   
                } else if (actual.getSiguiente() == null) {
                    anterior.setSiguiente(null);
                } else {
                    aux = actual.getSiguiente();
                    anterior.setSiguiente(aux);
                }
            } else {
                r = null;
            }
        }
        return r;
    }
    
    public boolean listaVacia() {
        boolean r;
        
        r = this.inicio == null;
        
        return r;
    }
    
    public boolean listaLlena() {
        boolean r;
        
        r = this.inicio != null;
        
        return r;
    }
    
    public void limpiarLista() {
        NodoDeLista actual;
        NodoDeLista aux;
        
        if (this.listaLlena()) {
            actual = this.inicio;
            while (actual != null) {
                aux = actual.getSiguiente();
                
                actual.setSiguiente(null);
                actual = aux;
            }
            this.inicio = null;
        }
    }
    
    public Audio inicio() {
        Audio r;
        
        if (this.listaLlena()) {
            r = this.inicio.getDato();
        } else 
        {
            r = null;
        }
        return r;
    }
    
    public String toString() {
        String r;
        NodoDeLista actual;
        
        r = "[";
        
        if (this.listaLlena()) {
            actual = this.inicio;
            
            while(actual != null) {
                r += actual.getDato().getTitulo() + "| ";
                
                actual = actual.getSiguiente();
            }
        }
        
        r += "<";
        return r;
    }
}
