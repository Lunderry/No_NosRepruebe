/**
 * Implementa una lista enlazada simple para almacenar y recorrer una familia de permutaciones.
 */
public class ListaPermutacion {
    /** Referencia al primer nodo de la lista. */
    private NodoDeListaPermutacion inicio;

    /**
     * Crea una lista de permutaciones vacía.
     */
    public ListaPermutacion() {
        this.inicio = null;
    }

    /**
     * Crea una lista iniciada con una primera permutación.
     *
     * @param permutacion Permutación inicial a insertar.
     */
    public ListaPermutacion(ColaPermutacion permutacion) {
        this.inicio = new NodoDeListaPermutacion(permutacion);
    }

    /**
     * Inserta una nueva permutación al final de la lista conservando el orden de generación.
     *
     * @param permutacion Objeto ColaPermutacion a agregar.
     */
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

    /**
     * Busca y elimina la primera ocurrencia de una permutación en la lista comparando la referencia del objeto.
     *
     * @param permutacion Permutación que se desea eliminar.
     * @return La permutación eliminada, o null si no se encontró.
     */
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

    /**
     * Verifica si la lista no contiene ningún nodo.
     *
     * @return true si inicio es null, false en caso contrario.
     */
    public boolean listaVacia() {
        boolean r;

        if (this.inicio == null) {
            r = true;
        } else {
            r = false;
        }

        return r;
    }

    /**
     * Indica si la lista tiene al menos un nodo.
     *
     * @return true si inicio no es null, false si la lista está vacía.
     */
    public boolean listaLlena() {
        boolean r;

        if (this.inicio != null) {
            r = true;
        } else {
            r = false;
        }

        return r;
    }

    /**
     * Vacía la lista desconectando el nodo inicial.
     */
    public void limpiarLista() {
        this.inicio = null;
    }

    /**
     * Devuelve la primera permutación de la lista sin eliminarla.
     *
     * @return Primera ColaPermutacion, o null si la lista está vacía.
     */
    public ColaPermutacion inicio() {
        ColaPermutacion r;

        if (this.inicio == null) {
            r = null;
        } else {
            r = this.inicio.getDato();
        }

        return r;
    }

    /**
     * Devuelve todas las permutaciones almacenadas en formato texto.
     *
     * @return Cadena con el contenido completo de la lista.
     */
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
