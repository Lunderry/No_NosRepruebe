/**
 * Representa un nodo individual de la lista enlazada simple ListaPermutacion.
 */
public class NodoDeListaPermutacion {
    /** Permutación almacenada en este nodo. */
    private ColaPermutacion dato;
    /** Referencia al siguiente nodo de la lista. */
    private NodoDeListaPermutacion siguiente;

    /**
     * Crea un nodo vacío con dato y siguiente en null.
     */
    public NodoDeListaPermutacion() {
        this.dato = null;
        this.siguiente = null;
    }

    /**
     * Crea un nodo inicializado con una permutación y enlace siguiente en null.
     *
     * @param dato Objeto ColaPermutacion a almacenar.
     */
    public NodoDeListaPermutacion(ColaPermutacion dato) {
        this.dato = dato;
        this.siguiente = null;
    }

    /**
     * Modifica la permutación almacenada en el nodo.
     *
     * @param dato Nueva permutación ColaPermutacion.
     */
    public void setDato(ColaPermutacion dato) {
        this.dato = dato;
    }

    /**
     * Establece la referencia al siguiente nodo en la lista.
     *
     * @param siguiente Siguiente NodoDeListaPermutacion.
     */
    public void setSiguiente(NodoDeListaPermutacion siguiente) {
        this.siguiente = siguiente;
    }

    /**
     * Obtiene la permutación guardada en este nodo.
     *
     * @return Objeto ColaPermutacion almacenado.
     */
    public ColaPermutacion getDato() {
        return this.dato;
    }

    /**
     * Obtiene la referencia al siguiente nodo.
     *
     * @return Siguiente nodo, o null si es el último.
     */
    public NodoDeListaPermutacion getSiguiente() {
        return this.siguiente;
    }
}
