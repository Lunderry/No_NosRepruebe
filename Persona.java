/**
 * Modela a un integrante del equipo con su nombre completo y fecha de cumpleaños (día y mes).
 * Permite calcular su peso, obtener las palabras y consonantes de su nombre y convertir fechas
 * en días del año.
 */
public class Persona {
    /** Nombre completo de la persona. */
    private String nombre;
    /** Día de cumpleaños (1 a 31). */
    private byte diaC;
    /** Mes de cumpleaños (1 a 12). */
    private byte mesC;

    /**
     * Crea una persona vacía sin datos iniciales.
     */
    public Persona() {

    }

    /**
     * Crea una persona inicializando su nombre y su fecha de cumpleaños.
     *
     * @param nombre Nombre completo de la persona.
     * @param diaC Día de cumpleaños (1 a 31).
     * @param mesC Mes de cumpleaños (1 a 12).
     */
    public Persona(String nombre, byte diaC, byte mesC) {
        this.nombre = nombre;
        this.diaC = diaC;
        this.mesC = mesC;
    }

    // Setters
    /**
     * Asigna o actualiza el nombre completo.
     *
     * @param nombre Nuevo nombre completo.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Asigna o actualiza el día de cumpleaños.
     *
     * @param diaC Día del mes (1 a 31).
     */
    public void setDiaC(byte diaC) {
        this.diaC = diaC;
    }

    /**
     * Asigna o actualiza el mes de cumpleaños.
     *
     * @param mesC Mes del año (1 a 12).
     */
    public void setMesC(byte mesC) {
        this.mesC = mesC;
    }

    // Getters
    /**
     * Obtiene el nombre completo de la persona.
     *
     * @return Nombre completo almacenado.
     */
    public String getNombre() {
        return this.nombre;
    }

    /**
     * Obtiene el día de cumpleaños.
     *
     * @return Día de cumpleaños en byte.
     */
    public byte getDiaC() {
        return this.diaC;
    }

    /**
     * Obtiene el mes de cumpleaños.
     *
     * @return Mes de cumpleaños en byte.
     */
    public byte getMesC() {
        return this.mesC;
    }


    /**
     * Calcula la longitud del primer nombre como criterio principal de ordenamiento.
     *
     * @return Cantidad de caracteres del primer nombre.
     */
    public byte numCaracteresNombre() {
        byte r;

        r = (byte) obtenerCaracteres(1).length;
        return r;
    }
    
    /**
     * Calcula el peso de la persona contando todos los caracteres de su nombre completo.
     *
     * @return Número total de caracteres del nombre.
     */
    public byte numCaracteresTotales() {
        byte longitud;
        longitud = (byte) this.nombre.length();
    
        return longitud;
    }

    /**
     * Extrae una palabra del nombre completo según la posición indicada.
     *
     * @param numeroNombre Posición de la palabra (1 = primer nombre, 2 = segundo, 3 = tercero, ...).
     * @return Arreglo con los caracteres de la palabra pedida, o arreglo vacío si no existe.
     */
    public char[] obtenerCaracteres(int numeroNombre) {
        char[] r;
        int i;
        int palabra;
        int inicio;
        int total;

        r = new char[0];

        if (numeroNombre >= 1) {
            palabra = 1;
            i = 0;

            // Saltar espacios iniciales
            while (i < this.nombre.length() && this.nombre.charAt(i) == ' ') {
                i++;
            }

            // Avanzar hasta la palabra pedida
            while (i < this.nombre.length() && palabra < numeroNombre) {
                if (this.nombre.charAt(i) == ' ') {
                    while (i < this.nombre.length() && this.nombre.charAt(i) == ' ') {
                        i++;
                    }
                    palabra++;
                } else {
                    i++;
                }
            }

            if (palabra == numeroNombre) {
                inicio = i;

                while (i < this.nombre.length() && this.nombre.charAt(i) != ' ') {
                    i++;
                }

                total = i - inicio;
                r = new char[total];

                for (i = 0; i < total; i++) {
                    r[i] = this.nombre.charAt(inicio + i);
                }
            }
        }

        return r;
    }

    /**
     * Extrae las consonantes de una palabra del nombre para resolver empates entre personas.
     * Convierte las letras a minúscula y descarta vocales, incluyendo las acentuadas.
     *
     * @param numeroNombre Posición de la palabra (1 = primer nombre, 2 = segundo, 3 = tercero, ...).
     * @return Arreglo con las consonantes encontradas, o arreglo vacío si no hay.
     */
    public char[] obtenerConsonantes(int numeroNombre) {
        char[] r;
        char[] caracteres;
        char[] auxCaracteres;
        char c;
        int i;
        int j;

        r = new char[0];
        caracteres = this.obtenerCaracteres(numeroNombre);

        for (i = 0; i < totalCaracteres(caracteres); i++) {
            c = Character.toLowerCase(caracteres[i]);

            if (Character.isLetter(c)
                    && c != 'a' && c != 'e' && c != 'i' && c != 'o' && c != 'u'
                    && c != 'á' && c != 'é' && c != 'í' && c != 'ó' && c != 'ú' && c != 'ü') {
                auxCaracteres = new char[r.length + 1];

                for (j = 0; j < r.length; j++) {
                    auxCaracteres[j] = r[j];
                }

                auxCaracteres[r.length] = c;
                r = auxCaracteres;
            }
        }

        return r;
    }

    /**
     * Cuenta cuántos caracteres contiene un arreglo char.
     *
     * @param lista Arreglo de caracteres a medir.
     * @return Total de caracteres del arreglo.
     */
    public int totalCaracteres(char[] lista) {
        int r;

        r = lista.length;

        return r;
    }

    /**
     * Convierte la fecha de cumpleaños (día y mes) en un índice numérico del año de 0 a 364.
     *
     * @return Número de día del año (0 a 364).
     */
    public short calcularDiaDelAño() {
        short r;
        short[] diasAntesDelMes;
        
        diasAntesDelMes = new short[]{
                0, // enero
                31, // febrero
                59, // marzo
                90, // abril
                120, // mayo
                151, // junio
                181, // julio
                212, // agosto
                243, // septiembre
                273, // octubre
                304, // noviembre
                334 // diciembre
        };
        r = (short) (diasAntesDelMes[this.mesC - 1] + this.diaC - 1);
        return r;
    }

    /**
     * Devuelve un String con los atributos de la persona.
     *
     * @return Representación textual de la persona.
     */
    public String toString() {
        String r;

        r = "Persona[" + "nombre='" + this.nombre + '\'' + ", diaC=" + this.diaC + ", mesC=" + this.mesC + ']';
        return r;
    }
}
