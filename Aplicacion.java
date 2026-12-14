import java.util.Scanner;

/**
 * Ejecuta el programa principal del equipo: captura 6 personas, las ordena por longitud del
 * primer nombre con sus desempates, calcula pesos, matriz de costos, permutaciones y valores
 * alpha para encontrar la permutación de menor costo.
 */
public class Aplicacion
{
    /**
     * Punto de entrada del programa. Lee los datos de 6 personas y las ordena por número de
     * caracteres del primer nombre; si empatan, alfabéticamente, y si el primer nombre es el
     * mismo, por cantidad de consonantes del segundo nombre. Después calcula la matriz de
     * costos entre cumpleaños, genera las permutaciones, obtiene sus valores alpha y muestra
     * la de menor costo total.
     */
    public static void main()
    {
        Scanner sc = new Scanner(System.in);
        ColaPermutacion colaPermutacion;
        ColaPermutacion menorPermutacion;
        ListaPermutacion listaPermutacion;
        PilaAlpha pilaAlpha;
        Persona personas[];
        Persona auxPer;
        String nombre;
    char[] caracteres;
        boolean usados[];
        boolean mismoPrimerNombre;
        byte diaC;
        byte mesC;
        byte pesos[];
        byte elementosBase[];
        byte permutacion[];
        short matrizCostos[][];
        short difFechas;
        long menorCosto;
        long costo;
        long costoTotalTodas;
        long alphaActual;
        long alphasTemporales[];

        int i;
        int j;
        int k;
        char auxChar;
        byte auxByte;

        personas = new Persona[6];
        pesos = new byte[6];
        matrizCostos = new short[6][6];
        elementosBase = new byte[6];
        usados = new boolean[6];
        alphasTemporales = new long[6];
        permutacion = new byte[6];
        listaPermutacion = new ListaPermutacion();

        //guardar persona
        for (i = 0; i < 6; i++) {
            System.out.println("Datos de la persona " + i);
            System.out.println("Nombre de la persona (En minuscula y sin acentos):");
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
        for (i = 0; i < 5; i++) {
            for (j = 0; j < 5 - i; j++) {
                if (personas[j].numCaracteresNombre() > personas[j + 1].numCaracteresNombre()) {
                    auxPer = personas[j];
                    personas[j] = personas[j + 1];
                    personas[j + 1] = auxPer;
                }

            }
        }
        // Ordenar por numero de caracteres del primer nombre; si empatan, alfabeticamente
        for (i = 0; i < 5; i++) {
            for (j = 0; j < 5 - i; j++) {
                if (personas[j].numCaracteresNombre() > personas[j + 1].numCaracteresNombre()) {
                    auxPer = personas[j];
                    personas[j] = personas[j + 1];
                    personas[j + 1] = auxPer;
                } else if (personas[j].numCaracteresNombre() == personas[j + 1].numCaracteresNombre()) {

                    mismoPrimerNombre = true;

                    //checar si el primer nombre es igual
                    for (k = 0; k < personas[j].numCaracteresNombre() && mismoPrimerNombre; k++) {

                        if (personas[j].getNombre().charAt(k) != personas[j + 1].getNombre().charAt(k)) {
                            mismoPrimerNombre = false;
                        }
                    }

                    if (!mismoPrimerNombre) {
                        // El primer nombre es distinto: ordena alfabeticamente
                        if (personas[j].getNombre().compareTo(personas[j + 1].getNombre())>=0) {
                            auxPer = personas[j];
                            personas[j] = personas[j + 1];
                            personas[j + 1] = auxPer;
                        }
                    } else {
                        if (personas[j].obtenerConsonantes((byte) 2).length < personas[j + 1].obtenerConsonantes((byte) 2).length) {
                            auxPer = personas[j];
                            personas[j] = personas[j + 1];
                            personas[j + 1] = auxPer;
                        }
                    }
                }
            }
        }

        for (i = 0; i < 6; i++) {
            System.out.println(personas[i].getNombre());
        }

        //Obtener pesos y colocarlos en el vector de pesos
        for (i = 0; i < 6; i++) {
            pesos[i] = personas[i].numCaracteresTotales();
        }

        //pesos
        for (i = 0; i < 6; i++) {
            System.out.println(pesos[i]);
        }

        //calcular dia del año de cada persona y colocarlo en la matriz de costos
        for (i = 0; i < 6; i++) {
            for (j = 0; j < 6; j++) {
                difFechas = (short) (personas[j].calcularDiaDelAño() - personas[i].calcularDiaDelAño());
                if (difFechas < 0) {
                    matrizCostos[i][j] = (short) (difFechas + 365 );
                } else {
                    matrizCostos[i][j] = difFechas;
                }

                System.out.print(matrizCostos[i][j] + " ");
            }
            System.out.println();
        }

        //colaPermutacion de personas por numero de caracteres del primer nombre, si son iguales, por orden alfabetico del primer nombre, si son iguales, por numero de consonantes del siguiente apellido

        // Asignar a cada persona un byte (1..6) segun la primera consonante de su
        // nombre cuyo byte aun no haya sido usado. Si ninguna consonante sirve,
        // se toma el menor byte que no este usado.

        for (i = 0; i < 6; i++) {
            elementosBase[i] = 0;
        }

        for (i = 0; i < 6; i++) {
            auxPer = personas[i];
            auxByte = 0;

            for (j = 0; j < auxPer.getNombre().length() && auxByte == 0; j++) {
                auxChar = auxPer.getNombre().charAt(j);

                /*
                1 2 3 4 5 6
                b c d f g h 
                j k l m n p 
                q r s t v w 
                x y z
                */
                switch (auxChar) {
                    case 'b':
                    case 'j':
                    case 'q':
                    case 'r':
                        auxByte = 1;
                        break;
                    case 'c':
                    case 'k':
                    case 'x':
                    case 'y':
                        auxByte = 2;
                        break;
                    case 'd':
                    case 'l':
                    case 's':
                    case 'z':
                        auxByte = 3;
                        break;
                    case 'f':
                    case 'm':
                    case 't':
                        auxByte = 4;
                        break;
                    case 'g':
                    case 'n':
                    case 'v':
                        auxByte = 5;
                        break;
                    case 'h':
                    case 'p':
                    case 'w':
                        auxByte = 6;
                        break;
                    default:
                        auxByte = 0;
                        break;
                }

                if (auxByte == 0) {
                    continue;
                }

                if (usados[auxByte - 1]) {
                    auxByte = 0;
                }
            }

            if (auxByte == 0) {
                auxByte = 1;

                while (usados[auxByte - 1]) {
                    auxByte++;
                }
            }

            elementosBase[i] = auxByte;
            usados[auxByte - 1] = true;
            System.out.print(elementosBase[i] + ", ");
        }

        //repetir permutacion dos veces.
        for (k = 0; k < 2; k++) {
            colaPermutacion = new ColaPermutacion((byte) elementosBase.length);
            for (i = elementosBase.length; i > 0; i--) {
                colaPermutacion.insertar(elementosBase[i - 1]);
            }
            listaPermutacion.insertar(colaPermutacion);

            //mover la permutacion a la izquierda, una casilla a la vez, hasta que el primer elemento quede en la ultima posicion
            for (i = elementosBase.length - 2; i >= 0; i--) {
                auxByte = elementosBase[i];
                elementosBase[i] = elementosBase[i + 1];
                elementosBase[i + 1] = auxByte;

                colaPermutacion = new ColaPermutacion((byte) elementosBase.length);

                for (j = elementosBase.length; j > 0; j--) {
                    colaPermutacion.insertar(elementosBase[j - 1]);
                }

                listaPermutacion.insertar(colaPermutacion);
            }

            //Suma de alphas
            costoTotalTodas = 0;
            menorCosto = Long.MAX_VALUE;
            menorPermutacion = null;

            while (!listaPermutacion.listaVacia()) {
                colaPermutacion = listaPermutacion.inicio();
                listaPermutacion.quitar(colaPermutacion);
                String a = colaPermutacion.toString();

                System.out.println("Permutacion agarrada");
                for (i = 5; i >= 0; i--) {
                    permutacion[i] = colaPermutacion.quitar();
                    System.out.print(permutacion[i] +  ", ");
                }
                System.out.println("");
                pilaAlpha = new PilaAlpha();

                // i = posicion del alpha actual
                for (i = 5; i >= 0; i--) {
                    alphaActual = pesos[permutacion[i] - 1];

                    // Sacar de la pila los alphas ya calculados (posiciones j > i)
                    for (j = i + 1; j < 6; j++) {
                        alphasTemporales[j] = pilaAlpha.quitar();
                    }

                    for (j = i + 1; j < 6; j++) {
                        alphaActual = alphaActual
                                + (long) matrizCostos[permutacion[i] - 1][permutacion[j] - 1]
                                        * alphasTemporales[j];
                    }

                    // Regresar los alphas anteriores y guardar el alpha actual en la pila
                    for (j = 5; j > i; j--) {
                        pilaAlpha.insertar(alphasTemporales[j]);
                    }
                    pilaAlpha.insertar(alphaActual);
                }

                // El costo de la permutacion es el alpha de su primer elemento (cima de la pila)
                costo = pilaAlpha.quitar();

                System.out.println(a + ")  Costo total = " + costo);

                costoTotalTodas = costoTotalTodas + costo;

                if (costo < menorCosto) {
                    menorCosto = costo;
                    menorPermutacion = new ColaPermutacion((byte) 6);

                    for (i = 0; i < 6; i++) {
                        menorPermutacion.insertar(permutacion[i]);
                    }
                }
            }

            System.out.println();
            System.out.println("Costo total de todas las permutaciones = " + costoTotalTodas);
            System.out.println("Permutacion con menor costo: " + menorPermutacion
                    + "  Costo total = " + menorCosto);

            System.out.println("Permutacion numero " + (k + 1));
            for (i = 0; i < 6; i++) {
                elementosBase[i] = menorPermutacion.quitar();
            }

        }
    }
}