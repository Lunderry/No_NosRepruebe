public class Persona {
    private String nombre;
    private byte diaC;
    private byte mesC;

    public Persona() {

    }

    public Persona(String nombre, byte diaC, byte mesC) {
        this.nombre = quitarEspacios(nombre);
        this.diaC = diaC;
        this.mesC = mesC;
    }

    // Setters
    public void setNombre(String nombre) {
        this.nombre = quitarEspacios(nombre);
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

        numCaracteres = (byte) this.getPrimerNombre().length();

        return numCaracteres;
    }

    public String getPrimerNombre() {
        String r;
        int i;
        char c;
        boolean terminado;

        r = "";
        i = 0;
        terminado = false;

        while (i < this.nombre.length() && !terminado) {
            c = this.nombre.charAt(i);

            if (esEspacio(c)) {
                terminado = true;
            } else {
                r = r + c;
                i++;
            }
        }

        return r;
    }

    public String getSiguienteApellido() {
        String r;
        int i;
        char c;
        boolean enPrimeraPalabra;
        boolean terminado;

        r = "";
        i = 0;
        enPrimeraPalabra = true;
        terminado = false;

        // Saltar la primera palabra
        while (i < this.nombre.length() && enPrimeraPalabra) {
            c = this.nombre.charAt(i);

            if (esEspacio(c)) {
                enPrimeraPalabra = false;
            }

            i++;
        }

        // Construir la segunda palabra
        if (!enPrimeraPalabra) {
            while (i < this.nombre.length() && !terminado) {
                c = this.nombre.charAt(i);

                if (esEspacio(c)) {
                    terminado = true;
                } else {
                    r = r + c;
                    i++;
                }
            }
        }

        return r;
    }

    public int compararPrimerNombre(Persona otro) {
        int r;

        r = compararTextosIgnorandoMayusculas(this.getPrimerNombre(), otro.getPrimerNombre());

        return r;
    }

    public boolean tieneMismoPrimerNombre(Persona otro) {
        boolean r;

        r = this.compararPrimerNombre(otro) == 0;

        return r;
    }

    public boolean tieneNombre(String nombre) {
        boolean r;

        r = textosIguales(this.nombre, nombre);

        return r;
    }

    public byte numConsonantesSiguienteApellido() {
        byte r;

        r = this.contarConsonantes(this.getSiguienteApellido());

        return r;
    }

    private byte contarConsonantes(String texto) {
        byte r;
        int i;
        char c;

        r = 0;

        for (i = 0; i < texto.length(); i++) {
            c = aMinuscula(texto.charAt(i));

            if (esLetra(c) && !esVocal(c)) {
                r++;
            }
        }

        return r;
    }

    private String quitarEspacios(String texto) {
        String r;
        int inicio;
        int fin;
        int i;

        r = "";
        inicio = 0;
        fin = texto.length() - 1;

        while (inicio <= fin && texto.charAt(inicio) <= ' ') {
            inicio++;
        }

        while (fin >= inicio && texto.charAt(fin) <= ' ') {
            fin--;
        }

        for (i = inicio; i <= fin; i++) {
            r = r + texto.charAt(i);
        }

        return r;
    }

    private int compararTextosIgnorandoMayusculas(String a, String b) {
        int r;
        int i;
        int minimo;
        char ca;
        char cb;

        minimo = a.length();

        if (b.length() < minimo) {
            minimo = b.length();
        }

        r = 0;
        i = 0;

        while (i < minimo && r == 0) {
            ca = aMinuscula(a.charAt(i));
            cb = aMinuscula(b.charAt(i));
            r = ca - cb;
            i++;
        }

        if (r == 0) {
            r = a.length() - b.length();
        }

        return r;
    }

    private boolean textosIguales(String a, String b) {
        boolean r;
        int i;

        r = a.length() == b.length();

        if (r) {
            for (i = 0; i < a.length(); i++) {
                if (a.charAt(i) != b.charAt(i)) {
                    r = false;
                    break;
                }
            }
        }

        return r;
    }

    private boolean esEspacio(char c) {
        boolean r;

        r = c <= ' ';

        return r;
    }

    private boolean esLetra(char c) {
        boolean r;

        r = (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z')
                || c == 'á' || c == 'é' || c == 'í' || c == 'ó' || c == 'ú'
                || c == 'ü' || c == 'ñ'
                || c == 'Á' || c == 'É' || c == 'Í' || c == 'Ó' || c == 'Ú'
                || c == 'Ü' || c == 'Ñ';

        return r;
    }

    private boolean esVocal(char c) {
        boolean r;

        r = c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u'
                || c == 'á' || c == 'é' || c == 'í' || c == 'ó' || c == 'ú'
                || c == 'ü';

        return r;
    }

    private char aMinuscula(char c) {
        char r;

        r = c;

        if (c >= 'A' && c <= 'Z') {
            r = (char) (c + 32);
        } else if (c == 'Á') {
            r = 'á';
        } else if (c == 'É') {
            r = 'é';
        } else if (c == 'Í') {
            r = 'í';
        } else if (c == 'Ó') {
            r = 'ó';
        } else if (c == 'Ú') {
            r = 'ú';
        } else if (c == 'Ü') {
            r = 'ü';
        } else if (c == 'Ñ') {
            r = 'ñ';
        }

        return r;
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

    public boolean equals(Object objeto) {
        boolean r;
        Persona otra;

        r = false;

        if (objeto != null && objeto instanceof Persona) {
            otra = (Persona) objeto;

            if (textosIguales(this.nombre, otra.getNombre())
                    && this.diaC == otra.getDiaC()
                    && this.mesC == otra.getMesC()) {
                r = true;
            }
        }

        return r;
    }

    public int hashCode() {
        int r;
        int i;

        r = 0;

        for (i = 0; i < this.nombre.length(); i++) {
            r = 31 * r + this.nombre.charAt(i);
        }

        r = 31 * r + this.diaC;
        r = 31 * r + this.mesC;

        return r;
    }

    public String toString() {
        String r;

        r = "Persona[" + "nombre='" + this.nombre + '\'' + ", diaC=" + this.diaC + ", mesC=" + this.mesC + ']';
        return r;
    }
}
