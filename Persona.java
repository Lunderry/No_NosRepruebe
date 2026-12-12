public class Persona {
    private String nombre;
    private byte diaC;
    private byte mesC;

    public Persona() {

    }

    public Persona(String nombre, byte diaC, byte mesC) {
        this.nombre = nombre.trim();
        // .trim() es para evitar contar espacios en blanco añadidos a el inicio o el
        // final de la cadena de texto del nombre
        this.diaC = diaC;
        this.mesC = mesC;
    }

    // Setters
    public void setNombre(String nombre) {
        this.nombre = nombre.trim();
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

    public byte numCaracteresTotales() {
        int longitud;
        longitud = this.nombre.length();
        if (longitud > Byte.MAX_VALUE) {
            longitud = Byte.MAX_VALUE;
        }
        return (byte) longitud;
    }

    public byte numCaracteresNombre() {
        byte numCaracteres;
        String primerNombre;
        int indiceEspacio;
        if (this.nombre.contains(" ")) // .contains(" ") devuelve true si nombre tiene un espacio " "
        {
            indiceEspacio = this.nombre.indexOf(" ");// .indexOf(" ") busca y devuelve la posición del primer espacio
            primerNombre = this.nombre.substring(0, indiceEspacio);
            // .substring(x,y) corta el texto desde el caracter de la posicion x hasta el
            // caracter de la posicion y
            numCaracteres = (byte) primerNombre.length();
        } else {
            numCaracteres = numCaracteresTotales();
        }
        return numCaracteres;
    }

    public short calcularDiaDelAño() {
        short r;
        short[] diasAntesDelMes = {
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
        if (this.mesC < 1 || this.mesC > 12 || this.diaC < 1 || this.diaC > 31) {
            return -1;
        }
        r = (short) (diasAntesDelMes[this.mesC - 1] + this.diaC - 1);
        return r;
    }

    public String toString() {
        String r;

        r = "Persona[" + "nombre='" + this.nombre + '\'' + ", diaC=" + this.diaC + ", mesC=" + this.mesC + ']';
        return r;
    }
}
