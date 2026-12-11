public class NodoDeLista{
    private Audio dato;
    private NodoDeLista siguiente;
    
    public NodoDeLista() {}
    
    public NodoDeLista(Audio dato) {
        this.dato = dato;
        this.siguiente = null;
    }
    
    public Audio getDato(){ 
        return this.dato;
    }
    
    public NodoDeLista getSiguiente() {
        return this.siguiente;
    }
    
    public void setDato(Audio dato) {
        this.dato = dato;
    }
    
    public void setSiguiente(NodoDeLista siguiente) {
        this.siguiente = siguiente;
    }
    
    public void removerDato() {
        this.dato = null;
    }

    public void removerSiguiente() {
        this.siguiente = null;
    }

    public String toString() {
        String r;
        r = "Dato: " + this.dato;
        r = r + ", Tiene NodoDeLista?: " + (this.siguiente == null);
        return r;
    }
}