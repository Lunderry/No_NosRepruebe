public class PilaAlpha
{
    private int[] pila;
    private byte cima;

    public PilaAlpha()
    {
        this.pila = new int[10];
        this.cima = 0;
    }

    public PilaAlpha(byte dato)
    {
        this.pila = new int[dato];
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

    public int quitar()
    {
        int r;
        if (this.cima > 0)
        {
            this.cima--;
            r = this.pila[this.cima];
        } else {
            r = -1;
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
        this.cima = 0;
    }

    public int cimaPila()
    {
        int r;
        if (this.cima > 0)
        {
            r = this.pila[this.cima - 1];
        } else {
            r = -1;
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
