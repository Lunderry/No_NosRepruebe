public class NodoDeListaPersona {
    private Persona dato;
    private NodoDeListaPersona siguiente;

    public NodoDeListaPersona() {
        this.dato = null;
        this.siguiente = null;
    }

    public NodoDeListaPersona(Persona dato) {
        this.dato = dato;
        this.siguiente = null;
    }

    // Setters
    public void setDato(Persona dato) {
        this.dato = dato;
    }

    public void setSiguiente(NodoDeListaPersona siguiente) {
        this.siguiente = siguiente;
    }

    // Getters
    public Persona getDato() {
        return dato;
    }

    public NodoDeListaPersona getSiguiente() {
        return siguiente;
    }

    public String toString() {
        return "NodoDeListaPersona{" +
                "dato=" + dato +
                ", siguiente=" + (siguiente != null ? "NodoDeListaPersona" : "null") +
                '}';
    }
}