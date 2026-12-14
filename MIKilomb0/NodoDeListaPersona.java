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
        String r;
        String siguienteTexto;

        if (siguiente != null) {
            siguienteTexto = "NodoDeListaPersona";
        } else {
            siguienteTexto = "null";
        }

        r = "NodoDeListaPersona{" + "dato=" + dato + ", siguiente=" + siguienteTexto + '}';

        return r;
    }
}