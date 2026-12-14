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

        r = (byte) this.obtenerCaracteres((byte) 1).length;
        return r;
    }

    public byte numCaracteresTotales() {
        byte longitud;
        longitud = (byte) this.nombre.length();

        return longitud;
    }

    public char[] obtenerCaracteres(byte numeroNombre) {
        char[] r;

        int i;
        int inicio;
        int ultimo;

        byte conteo;

        r = new char[0];

        inicio = 0;
        ultimo = this.nombre.length();

        conteo = 0;

        if (numeroNombre >= 1) {
            for (i = 0; i < this.nombre.length(); i++) {
                if (this.nombre.charAt(i) == ' ') {
                    conteo++;
                    if (conteo == numeroNombre) {
                        ultimo = i;
                        break;
                    }
                    inicio = i + 1;
                }
            }

            r = new char[ultimo - inicio];

            for (i = inicio; i < ultimo; i++) {
                r[i - inicio] = this.nombre.charAt(i);
            }
        }

        return r;
    }

    public char[] obtenerConsonantes(byte numeroNombre) {
        char[] r;
        char[] caracteres;

        char[] auxCaracteres;

        r = new char[0];
        caracteres = this.obtenerCaracteres(numeroNombre);

        for (int i = 0; i < caracteres.length; i++) {
            if (caracteres[i] != 'a' && caracteres[i] != 'e' && caracteres[i] != 'i' && caracteres[i] != 'o'
                    && caracteres[i] != 'u'
                    && caracteres[i] != 'á' && caracteres[i] != 'é' && caracteres[i] != 'í' && caracteres[i] != 'ó'
                    && caracteres[i] != 'ú') {
                auxCaracteres = new char[r.length + 1];

                for (int j = 0; j < r.length; j++) {
                    auxCaracteres[j] = r[j];
                }

                auxCaracteres[auxCaracteres.length - 1] = caracteres[i];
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

        diasAntesDelMes = new short[] {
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
