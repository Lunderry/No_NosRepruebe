public class PilaAlpha
{
    private long[] pila;
    private byte cima;

    public PilaAlpha()
    {
        this.pila = new long[6];
        this.cima = 0;
    }

    public PilaAlpha(byte dato)
    {
        this.pila = new long[dato];
        this.cima = 0;
    }

    public void insertar(long dato)
    {
        if (this.cima < this.pila.length)
        {
            this.pila[this.cima] = dato;
            this.cima++;
        }
    }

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

    public void limpiarPila()
    {
        this.cima = 0;
    }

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

    public byte tamañoPila()
    {
        byte r;
        r = (byte) this.pila.length;
        return r;
    }
    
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
