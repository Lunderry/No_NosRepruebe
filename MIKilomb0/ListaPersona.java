public class ListaPersona {
    private NodoDeListaPersona inicio;

    public ListaPersona() {
        this.inicio = null;
    }

    public ListaPersona(Persona persona) {
        this.inicio = new NodoDeListaPersona(persona);
    }

    public void insertar(Persona persona) {
        NodoDeListaPersona nuevoNodo = new NodoDeListaPersona(persona);
        if (this.inicio == null) {
            this.inicio = nuevoNodo;
        } else {
            NodoDeListaPersona actual = inicio;
            while (actual.getSiguiente() != null) {
                actual = actual.getSiguiente();
            }
            actual.setSiguiente(nuevoNodo);
        }
    }

    public void quitar(Persona persona) {
        if (this.inicio == null) {
            return;
        }

        if (this.inicio.getDato().equals(persona)) {
            this.inicio = inicio.getSiguiente();
            return;
        }

        NodoDeListaPersona actual = this.inicio;
        while (actual.getSiguiente() != null && !actual.getSiguiente().getDato().equals(persona)) {
            actual = actual.getSiguiente();
        }

        if (actual.getSiguiente() != null) {
            actual.setSiguiente(actual.getSiguiente().getSiguiente());
        }
    }

    public Persona quitar(String nombre) {
        if (this.inicio == null) {
            return null;
        }

        if (this.inicio.getDato().tieneNombre(nombre)) {
            Persona r = this.inicio.getDato();
            this.inicio = this.inicio.getSiguiente();
            return r;
        }

        NodoDeListaPersona actual = this.inicio;
        while (actual.getSiguiente() != null && !actual.getSiguiente().getDato().tieneNombre(nombre)) {
            actual = actual.getSiguiente();
        }

        if (actual.getSiguiente() != null) {
            Persona r = actual.getSiguiente().getDato();
            actual.setSiguiente(actual.getSiguiente().getSiguiente());
            return r;
        }

        return null;
    }

    public Persona inicio() {
        if (this.inicio == null) {
            return null;
        }
        return this.inicio.getDato();
    }

    public boolean listaVacia() {
        boolean r;

        if (this.inicio == null) {
            r = true;
        } else {
            r = false;
        }

        return r;
    }

    public boolean listaLlena() {
        // Una lista enlazada no tiene una capacidad maxima fija.
        return false;
    }

    public void limpiarLista() {
        this.inicio = null;
    }

    public String toString() {
        String r;
        NodoDeListaPersona actual;

        r = "";
        actual = this.inicio;

        while (actual != null) {
            r = r + actual.getDato().toString() + " -> ";
            actual = actual.getSiguiente();
        }

        r = r + "null";

        return r;
    }
}