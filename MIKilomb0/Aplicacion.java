import java.util.Scanner;
public class Aplicacion
{
    public static void main()
    {
        Scanner sc;
        Persona personas[];
        Persona aux;
        String nombre;
        byte diaC;
        byte mesC;
        byte pesos[];
        short matrizCostos[][];
        short difFechas;
        int i;
        int j;
        byte elementosBase[];
        byte elementos[];
        byte valorAux;
        ColaPermutacion base;
        ColaPermutacion permutacion;
        ListaPermutacion familia;
        NodoDeListaPermutacion nodo;
        long alphas[];
        long costo;
        long costoTotalTodas;
        long menorCosto;
        ColaPermutacion menorPermutacion;
        int numeroPermutacion;
        int numeroMenor;

        sc = new Scanner(System.in);
        personas = new Persona[6];
        pesos = new byte[6];
        matrizCostos = new short[6][6];

        for(i=0;i < 6; i++)
        {
            System.out.println("Datos de la persona " + i);
            System.out.println("Nombre de la persona:");
            nombre = sc.nextLine();
            System.out.println("Mes de cumpleaños de la persona (en numero):");
            mesC = sc.nextByte();
            System.out.println("Dia (del mes) de cumpleaños de la persona:");
            diaC = sc.nextByte();
            sc.nextLine();
            personas[i] = new Persona(nombre, diaC, mesC);
            System.out.println("===========");
        }

        // Ordenamiento burbuja por numero de caracteres del primer nombre
        for (i = 0; i < 5; i++)
        {
            for (j = 0; j < 5 - i; j++)
            {
                if (personas[j].numCaracteresNombre() > personas[j + 1].numCaracteresNombre())
                {
                    aux = personas[j];
                    personas[j] = personas[j + 1];
                    personas[j + 1] = aux;
                }
            }
        }

        // Desempate: alfabetico por primer nombre; si es el mismo, por consonantes del siguiente apellido
        for (i = 0; i < 5; i++)
        {
            for (j = 0; j < 5 - i; j++)
            {
                if (personas[j].numCaracteresNombre() == personas[j + 1].numCaracteresNombre())
                {
                    if (personas[j].compararPrimerNombre(personas[j + 1]) > 0)
                    {
                        aux = personas[j];
                        personas[j] = personas[j + 1];
                        personas[j + 1] = aux;
                    }
                    else if (personas[j].tieneMismoPrimerNombre(personas[j + 1])
                            && personas[j].numConsonantesSiguienteApellido() < personas[j + 1].numConsonantesSiguienteApellido())
                    {
                        aux = personas[j];
                        personas[j] = personas[j + 1];
                        personas[j + 1] = aux;
                    }
                }
            }
        }

        // Obtener pesos y colocarlos en el vector de pesos
        for (i = 0; i < 6; i++)
        {
            pesos[i] = personas[i].numCaracteresTotales();
        }

        // Matriz de costos: dias que faltan para el cumpleaños de j si hoy es el de i
        for (i = 0; i < 6; i++)
        {
            for (j = 0; j < 6; j++)
            {
                difFechas = (short) (personas[j].calcularDiaDelAño() - personas[i].calcularDiaDelAño());

                if (difFechas < 0)
                {
                    difFechas = (short) (365 + difFechas);
                }

                matrizCostos[i][j] = difFechas;
            }
        }

        System.out.println();
        System.out.println("Lista ordenada:");
        for (i = 0; i < 6; i++)
        {
            System.out.println((i + 1) + ".- " + personas[i].getNombre() + "  peso=" + pesos[i]);
        }

        System.out.println();
        System.out.print("Vector de pesos: (");
        for (i = 0; i < 6; i++)
        {
            System.out.print(pesos[i]);
            if (i < 5)
            {
                System.out.print(", ");
            }
        }
        System.out.println(")");

        System.out.println();
        System.out.println("Matriz de costos:");
        for (i = 0; i < 6; i++)
        {
            for (j = 0; j < 6; j++)
            {
                System.out.print(matrizCostos[i][j]);
                if (j < 5)
                {
                    System.out.print("\t");
                }
            }
            System.out.println();
        }

        // Permutacion base de la familia que se va a imprimir
        elementosBase = new byte[] {3, 5, 1, 6, 2, 4};
        base = new ColaPermutacion((byte) elementosBase.length);

        for (i = 0; i < elementosBase.length; i++)
        {
            base.insertar(elementosBase[i]);
        }

        // Generar familia: mover el ultimo elemento una casilla a la izquierda
        familia = new ListaPermutacion();
        elementos = base.getElementos();

        permutacion = new ColaPermutacion((byte) elementos.length);

        for (i = 0; i < elementos.length; i++)
        {
            permutacion.insertar(elementos[i]);
        }

        familia.insertar(permutacion);

        for (i = elementos.length - 2; i >= 0; i--)
        {
            valorAux = elementos[i];
            elementos[i] = elementos[i + 1];
            elementos[i + 1] = valorAux;

            permutacion = new ColaPermutacion((byte) elementos.length);

            for (j = 0; j < elementos.length; j++)
            {
                permutacion.insertar(elementos[j]);
            }

            familia.insertar(permutacion);
        }

        System.out.println();
        System.out.println("Permutaciones:");

        costoTotalTodas = 0;
        menorCosto = Long.MAX_VALUE;
        menorPermutacion = null;
        numeroPermutacion = 0;
        numeroMenor = 0;
        nodo = familia.getInicioNodo();

        while (nodo != null)
        {
            numeroPermutacion++;
            permutacion = nodo.getDato();
            elementos = permutacion.getElementos();
            alphas = new long[elementos.length];

            // Alpha recursivo del PDF, de atras hacia adelante
            for (i = elementos.length - 1; i >= 0; i--)
            {
                alphas[i] = pesos[elementos[i] - 1];

                for (j = i + 1; j < elementos.length; j++)
                {
                    alphas[i] = alphas[i] + (long) matrizCostos[elementos[i] - 1][elementos[j] - 1] * alphas[j];
                }
            }

            costo = 0;

            for (i = 0; i < alphas.length; i++)
            {
                costo = costo + alphas[i];
            }

            System.out.print("P" + numeroPermutacion + " = (");
            for (i = 0; i < elementos.length; i++)
            {
                System.out.print(elementos[i]);
                if (i < elementos.length - 1)
                {
                    System.out.print(", ");
                }
            }
            System.out.println(")  Costo total = " + costo);

            costoTotalTodas = costoTotalTodas + costo;

            if (costo < menorCosto)
            {
                menorCosto = costo;
                menorPermutacion = permutacion;
                numeroMenor = numeroPermutacion;
            }

            nodo = nodo.getSiguiente();
        }

        System.out.println();
        System.out.println("Costo total de todas las permutaciones = " + costoTotalTodas);

        elementos = menorPermutacion.getElementos();

        System.out.print("Permutacion con menor costo: P" + numeroMenor + " = (");
        for (i = 0; i < elementos.length; i++)
        {
            System.out.print(elementos[i]);
            if (i < elementos.length - 1)
            {
                System.out.print(", ");
            }
        }
        System.out.println(")  Costo total = " + menorCosto);
    }
}
