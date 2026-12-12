public class ListaPermutacion {
    private NodoDeListaPermutacion inicio;

    public ListaPermutacion() {
        this.inicio = null;
    }

    public ListaPermutacion(ColaPermutacion permutacion) {
        this.inicio = new NodoDeListaPermutacion(permutacion);
    }

    public NodoDeListaPermutacion getInicioNodo() {
        return this.inicio;
    }

    public void insertar(ColaPermutacion permutacion) {
        NodoDeListaPermutacion nuevoNodo = new NodoDeListaPermutacion(permutacion);
        if (this.inicio == null) {
            this.inicio = nuevoNodo;
        } else {
            NodoDeListaPermutacion actual = this.inicio;
            while (actual.getSiguiente() != null) {
                actual = actual.getSiguiente();
            }
            actual.setSiguiente(nuevoNodo);
        }
    }

    public ColaPermutacion quitar(ColaPermutacion permutacion) {
        ColaPermutacion r;
        NodoDeListaPermutacion actual;

        // Si no se encuentra la permutacion, se devuelve null.
        r = null;

        if (this.inicio != null && this.inicio.getDato().equals(permutacion)) {
            // El nodo a quitar es el primero de la lista.
            r = this.inicio.getDato();
            this.inicio = this.inicio.getSiguiente();
        } else if (this.inicio != null) {
            // Se busca el nodo anterior.
            actual = this.inicio;
            while (actual.getSiguiente() != null && !actual.getSiguiente().getDato().equals(permutacion)) {
                actual = actual.getSiguiente();
            }

            if (actual.getSiguiente() != null) {
                r = actual.getSiguiente().getDato();
                actual.setSiguiente(actual.getSiguiente().getSiguiente());
            }
        }

        return r;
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

    public ColaPermutacion inicio() {
        ColaPermutacion r;

        if (this.inicio == null) {
            r = null;
        } else {
            r = this.inicio.getDato();
        }

        return r;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        NodoDeListaPermutacion actual = this.inicio;
        while (actual != null) {
            sb.append(actual.getDato().toString()).append(" -> ");
            actual = actual.getSiguiente();
        }
        sb.append("null");
        return sb.toString();
    }
}
