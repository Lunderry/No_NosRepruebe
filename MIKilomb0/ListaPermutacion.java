public class ListaPermutacion {
    private NodoDeListaPermutacion inicio;

    public ListaPermutacion() {
        this.inicio = null;
    }

    public ListaPermutacion(ColaPermutacion permutacion) {
        this.inicio = new NodoDeListaPermutacion(permutacion);
    }

    public void insertar(ColaPermutacion permutacion) {
        NodoDeListaPermutacion nuevo;
        NodoDeListaPermutacion actual;

        nuevo = new NodoDeListaPermutacion(permutacion);

        if(this.inicio != null)
        {
            actual = this.inicio;
            //Recorrido para encontrar el ultimo nodo
            while(actual.getSiguiente() != null)
            {
                actual = actual.getSiguiente();
            }
            actual.setSiguiente(nuevo);
        }
        else
        {
            this.inicio = nuevo;
        }
    }

    public ColaPermutacion quitar(ColaPermutacion permutacion) {
        ColaPermutacion r;
        NodoDeListaPermutacion actual;

        r = null;

        if (this.inicio != null && this.inicio.getDato().equals(permutacion)) {
            r = this.inicio.getDato();
            this.inicio = this.inicio.getSiguiente();
        } else if (this.inicio != null) {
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

        // Una lista enlazada no tiene una capacidad maxima fija.
        r = false;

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

    public NodoDeListaPermutacion getInicioNodo() {
        NodoDeListaPermutacion r;

        r = this.inicio;

        return r;
    }

    public String toString() {
        String r;
        NodoDeListaPermutacion actual;

        r = "[";
        actual = this.inicio;

        while (actual != null) {
            r = r + actual.getDato();

            if (actual.getSiguiente() != null) {
                r = r + "| ";
            }

            actual = actual.getSiguiente();
        }

        r = r + "]";

        return r;
    }
}
