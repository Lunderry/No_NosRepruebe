package No_NosRepruebe;

public class Persona {
    private String nombre;
    private String apellidos;
    private byte diaC;
    private byte mesC;

    public Persona() {
    }

    public Persona(String nombre, String apellidos; byte diaC, byte mesC) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.diaC = diaC;
        this.mesC = mesC;
    }

    // Setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public void setDiaC(byte diaC) {
        this.diaC = diaC;
    }

    public void setMesC(byte mesC) {
        this.mesC = mesC;
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public byte getDiaC() {
        return diaC;
    }

    public byte getMesC() {
        return mesC;
    }

    // Metodos
    public byte caracteresNombre() {
        return (byte) nombre.length();
    }

    public byte caracteresTotales() {
        byte r;
        r = (byte) (nombre.length() + apellidos.length());
        return r;
    }

    public short calcularDiaDelAño() {
        short r;

        short[] diasAntesDelMes = {
            0,   // enero
            31,  // febrero
            59,  // marzo
            90,  // abril
            120, // mayo
            151, // junio
            181, // julio
            212, // agosto
            243, // septiembre
            273, // octubre
            304, // noviembre
            334  // diciembre
        };

        r = diasAntesDelMes[this.mesC - 1] + this.diaC;
        return r;
    }

    
    public String toString() {
        return "Persona{" +
                "nombre='" + nombre + '\'' +
                ", diaC=" + diaC +
                ", mesC=" + mesC +
                '}';
    }
}
