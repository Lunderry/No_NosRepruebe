public class Persona {
    private String nombre;
    private byte diaC;
    private byte mesC;

    public Persona() {

    }

    public Persona(String nombre, byte diaC, byte mesC) {
        this.nombre = nombre;
        this.diaC = diaC;
        this.mesC = mesC;
    }

    // Setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDiaC(byte diaC) {
        this.diaC = diaC;
    }

    public void setMesC(byte mesC) {
        this.mesC = mesC;
    }

    // Getters
    public String getNombre() {
        return this.nombre;
    }

    public byte getDiaC() {
        return this.diaC;
    }

    public byte getMesC() {
        return this.mesC;
    }


    public byte numCaracteresNombre() {
        byte r;

        r = (byte) obtenerCaracteres(1).length;
        return r;
    }
    
    public byte numCaracteresTotales() {
        byte longitud;
        longitud = (byte) this.nombre.length();
    
        return longitud;
    }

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

    // Devuelve el total de caracteres de un arreglo char
    public int totalCaracteres(char[] lista) {
        int r;

        r = lista.length;

        return r;
    }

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

    public String toString() {
        String r;

        r = "Persona[" + "nombre='" + this.nombre + '\'' + ", diaC=" + this.diaC + ", mesC=" + this.mesC + ']';
        return r;
    }
}
