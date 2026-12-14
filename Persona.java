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

    public byte numCaracteresTotales() {
        byte longitud;
        longitud = (byte) this.nombre.length();
    
        return longitud;
    }



    public byte numCaracteresNombre() {
        byte numCaracteres;
        byte i;

        for (i = 0; i < this.nombre.length(); i++) {
            if (this.nombre.charAt(i) == ' ') {
                break;
            }
        }
        numCaracteres = (byte) i;

        return numCaracteres;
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
