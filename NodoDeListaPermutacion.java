public class NodoDeListaPermutacion {
    private ColaPermutacion dato;
    private NodoDeListaPermutacion siguiente;

    public NodoDeListaPermutacion() {
        this.dato = null;
        this.siguiente = null;
    }

    public NodoDeListaPermutacion(ColaPermutacion dato) {
        this.dato = dato;
        this.siguiente = null;
    }

    // Setters
    public void setDato(ColaPermutacion dato) {
        this.dato = dato;
    }

    public void setSiguiente(NodoDeListaPermutacion siguiente) {
        this.siguiente = siguiente;
    }

    // Getters
    public ColaPermutacion getDato() {
        return this.dato;
    }

    public NodoDeListaPermutacion getSiguiente() {
        return this.siguiente;
    }

    public String toString() {
        return "NodoDeListaPermutacion{" +
                "dato=" + this.dato +
                ", siguiente=" + (this.siguiente != null ? "NodoDeListaPermutacion" : "null") +
                '}';
    }
}
