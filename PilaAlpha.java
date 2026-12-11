public class PilaAlpha
{
    private byte pila[];
    private byte cima;

    public PilaAlpha()
    {
        this.pila = new byte[10];
        this.cima = 0;
    }

    public PilaAlpha(byte dato)
    {
        this.pila = new byte[dato];
        this.cima = 0;
    }

    public void insertar(byte dato)
    {
        if (this.cima < this.pila.length)
        {
            this.pila[this.cima] = dato;
            this.cima++;
        }
    }

    public byte quitar()
    {
        byte r;
        if (this.cima > 0)
        {
            this.cima--;
            r = this.pila[this.cima];
        } else {
            r = null;
        }
        return r;
    }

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

    public boolean pilaLlena()
    {
        boolean r;
        if (this.cima == this.pila.length)
        {
            r = true;
        } else {
            r = false;
        }

        return r;
    }

    public void limpiarPila()
    {
        while (this.cima > 0)
        {
            this.cima--;
            this.pila[this.cima] = null;
        }
    }

    public byte cimaPila()
    {
        byte r;
        if (this.cima > 0)
        {
            r = this.pila[this.cima - 1];
        } else {
            r = null;
        }
        return r;
    }

    public byte tamañoPila()
    {
        byte r;
        r = (byte) this.pila.length;
        return r;
    }

    public String toString()
    {
        String r = "";
        for (int i = 0; i < this.cima; i++)
        {
            r += this.pila[i] + " ";
        }
        return r;
    }
}