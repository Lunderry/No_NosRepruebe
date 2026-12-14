/**
 * Implementa una cola FIFO sobre un arreglo de bytes para representar una permutación.
 * El tamaño predeterminado de 6 corresponde a los 6 integrantes del equipo y a la longitud estándar
 * de cada permutación del proyecto.
 */
public class ColaPermutacion {
    /** Arreglo que almacena los índices de la permutación. */
    private byte[] cola;
    /** Índice del primer elemento activo en la cola. */
    private byte frente;
    /** Índice de la siguiente posición disponible al final de la cola. */
    private byte fin;

    /**
     * Crea una cola con capacidad predeterminada de 6 para permutaciones de 6 integrantes.
     */
    public ColaPermutacion() {
        this.cola = new byte[6];
        this.frente = 0;
        this.fin = 0;
    }

    /**
     * Crea una cola con la capacidad especificada (mínimo 0) para casos o pruebas de otro tamaño.
     *
     * @param tamaño Capacidad máxima del arreglo interno.
     */
    public ColaPermutacion(byte tamaño) {
        if (tamaño < 0) {
            tamaño = 0;
        }
        this.cola = new byte[tamaño];
        this.frente = 0;
        this.fin = 0;
    }

    /**
     * Inserta un elemento al final de la cola si hay espacio disponible.
     *
     * @param dato Índice de persona a insertar en la permutación.
     */
    public void insertar(byte dato) {
        if (this.fin < this.cola.length) {
            this.cola[this.fin] = dato;
            this.fin++;
        }
    }

    /**
     * Extrae y devuelve el elemento ubicado en el frente de la cola.
     *
     * @return El elemento del frente, o -1 si la cola está vacía.
     */
    public byte quitar() {
        byte r;

        if (this.frente < this.fin) {
            r = this.cola[this.frente];
            this.frente++;
        } else {
            r = -1;
        }

        return r;
    }

    /**
     * Verifica si la cola no contiene elementos activos.
     *
     * @return true si frente es igual a fin, false en caso contrario.
     */
    public boolean colaVacia() {
        boolean r;

        if (this.frente == this.fin) {
            r = true;
        } else {
            r = false;
        }

        return r;
    }

    /**
     * Verifica si la cola alcanzó su capacidad máxima.
     *
     * @return true si fin es igual a la longitud del arreglo, false en caso contrario.
     */
    public boolean colaLlena() {
        boolean r;

        if (this.fin == this.cola.length) {
            r = true;
        } else {
            r = false;
        }

        return r;
    }

    /**
     * Vacía la cola poniendo sus celdas en 0 y reiniciando los punteros frente y fin.
     */
    public void limpiarCola() {
        while(this.fin > 0)
        {
            this.fin--;
            this.cola[this.fin]=0;
        }
        this.frente = 0;
        this.fin = 0;
    }

    /**
     * Consulta el elemento ubicado al frente de la cola sin extraerlo.
     *
     * @return El dato del frente, o -1 si la cola está vacía.
     */
    public byte frente() {
        byte r;
        if (!this.colaVacia()) {
            r = this.cola[this.frente];
        } else {
            r = -1;
        }
        return r;
    }

    /**
     * Devuelve la capacidad total configurada para la cola.
     *
     * @return Tamaño máximo del arreglo interno.
     */
    private byte tamañoCola() {
        byte r;
        r = (byte) this.cola.length;
        return r;
    }

    /**
     * Devuelve la representación textual de la cola con sus elementos activos separados por barras verticales.
     *
     * @return Cadena con los elementos activos de la cola.
     */
    public String toString() {
        int i;
        String r;

        r = "<";

        for (i = this.frente; i < this.fin; i++) {
            r = r + this.cola[i];
            if (i < this.fin - 1) {
                r = r + "|";
            }
        }
        r = r + "<";
        return r;
    }
}
