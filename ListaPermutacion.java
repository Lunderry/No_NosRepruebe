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
        nuevo = new NodoDeListaPermutacion(permutacion);
        NodoDeListaPermutacion actual;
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

        if (this.inicio != null && this.inicio.getDato() == permutacion) {
            r = this.inicio.getDato();
            this.inicio = this.inicio.getSiguiente();
        } else if (this.inicio != null) {
            actual = this.inicio;
            while (actual.getSiguiente() != null && actual.getSiguiente().getDato() != permutacion) {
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
        String r;
        NodoDeListaPermutacion actual;

        r = "[";

        if (this.listaLlena()) {
            actual = this.inicio;

            while (actual != null) {
                r += actual.getDato() + "| ";

                actual = actual.getSiguiente();
            }
        }

        r += "<";
        return r;
    }
}
