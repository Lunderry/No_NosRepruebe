/**
 * Implementa una pila LIFO sobre un arreglo de tipo long para almacenar valores alpha.
 * El tamaño predeterminado de 6 corresponde a los 6 valores alpha calculados por cada permutación
 * de 6 elementos.
 */
public class PilaAlpha
{
    /** Arreglo de enteros largos que almacena los valores alpha apilados. */
    private long[] pila;
    /** Índice del tope libre de la pila y contador de elementos actuales. */
    private byte cima;

    /**
     * Crea una pila con capacidad predeterminada de 6 para los 6 valores alpha de una permutación.
     */
    public PilaAlpha()
    {
        this.pila = new long[6];
        this.cima = 0;
    }

    /**
     * Crea una pila con la capacidad especificada para casos o pruebas de distinto tamaño.
     *
     * @param dato Capacidad máxima del arreglo interno.
     */
    public PilaAlpha(byte dato)
    {
        this.pila = new long[dato];
        this.cima = 0;
    }

    /**
     * Apila un valor alpha en la cima si aún hay espacio disponible.
     *
     * @param dato Valor numérico long a insertar.
     */
    public void insertar(long dato)
    {
        if (this.cima < this.pila.length)
        {
            this.pila[this.cima] = dato;
            this.cima++;
        }
    }

    /**
     * Desapila y devuelve el valor ubicado en la cima, limpiando la celda con 0.
     *
     * @return Último valor apilado, o -1 si la pila está vacía.
     */
    public long quitar()
    {
        long r;
        if (this.cima > 0)
        {
            this.cima--;
            r = this.pila[this.cima];
            this.pila[this.cima]=0;
        } else {
            r = -1;
        }
        return r;
    }

    /**
     * Verifica si la pila no contiene ningún elemento.
     *
     * @return true si cima es 0, false en caso contrario.
     */
    public boolean pilaVacia()
    {
        boolean r;
        if (this.cima == 0)
        {
            r = true;
        } else {
            r = false;
        }

        return r;
    }

    /**
     * Verifica si la pila alcanzó su capacidad máxima.
     *
     * @return true si cima es igual a la longitud del arreglo, false en caso contrario.
     */
    public boolean pilaLlena()
    {
        boolean r;
        if(this.pila.length > this.cima)
        {
            r=false;
        }
        else
        {
            r=true;
        }
        return r;
    }

    /**
     * Reinicia el puntero cima a 0 para vaciar la pila.
     */
    public void limpiarPila()
    {
        this.cima = 0;
    }

    /**
     * Consulta el valor ubicado en el tope de la pila sin extraerlo.
     *
     * @return Valor en la cima, o -1 si la pila está vacía.
     */
    public long cimaPila()
    {
        long r;
        if (this.cima > 0)
        {
            r = this.pila[this.cima - 1];
        } else {
            r = -1;
        }
        return r;
    }

    /**
     * Devuelve la capacidad total configurada para la pila.
     *
     * @return Tamaño máximo del arreglo interno.
     */
    public byte tamañoPila()
    {
        byte r;
        r = (byte) this.pila.length;
        return r;
    }
    
    /**
     * Devuelve los elementos activos de la pila en texto.
     *
     * @return String con los valores desde la base hasta la cima.
     */
    @Override
    public String toString()
    {
        String r;
        int i;
        r = "[";
        for (i = 0; i < this.cima; i++)
        {
            r += this.pila[i] + "|";
        }
        r = r + ">";
        return r;
    }
}
