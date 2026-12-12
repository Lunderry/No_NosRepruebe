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

        if (this.inicio.getDato().getNombre().equals(nombre)) {
            Persona r = this.inicio.getDato();
            this.inicio = this.inicio.getSiguiente();
            return r;
        }

        NodoDeListaPersona actual = this.inicio;
        while (actual.getSiguiente() != null && !actual.getSiguiente().getDato().getNombre().equals(nombre)) {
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
        boolean r;

        if (this.inicio != null) {
            r = true;
        } else {
            r = false;
        }

        return r;
    }

    public void limpiarLista() {
        this.inicio = null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        NodoDeListaPersona actual = this.inicio;
        while (actual != null) {
            sb.append(actual.getDato().toString()).append(" -> ");
            actual = actual.getSiguiente();
        }
        sb.append("null");
        return sb.toString();
    }
}