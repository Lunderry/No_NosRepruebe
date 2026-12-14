import java.util.Scanner;
public class Aplicacion
{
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
        boolean usados[];
        byte diaC;
        byte mesC;
        byte pesos[];
        byte elementosBase[];
        short matrizCostos[][];
        short difFechas;
        long menorCosto;
        long costo;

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
        listaPermutacion = new ListaPermutacion();

        //guardar persona
        for (i = 0; i < 6; i++) {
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
        for (i = 0; i < 5; i++) {
            for (j = 0; j < 5 - i; j++) {
                if (personas[j].numCaracteresNombre() > personas[j + 1].numCaracteresNombre()) {
                    auxPer = personas[j];
                    personas[j] = personas[j + 1];
                    personas[j + 1] = auxPer;
                }

            }
        }
        // for (i = 0; i < 6; i++) {
        //     System.out.println(personas[i].getNombre() );
        // }
        // //ordenar alfabeticamente por el nombre completo
        // for(i = 0; i < 5; i++)
        // {
        //     for (j = 0; j < 5 - i; j++) {
        //         if (personas[j].numCaracteresNombre() == personas[j + 1].numCaracteresNombre()) {

        //             if (personas[j].getNombre().compareTo(personas[j + 1].getNombre()) > 0) {
        //                 aux = personas[j];
        //                 personas[j] = personas[j + 1];
        //                 personas[j + 1] = aux;
        //             } else if (personas[j].getNombre().compareTo(personas[j + 1].getNombre()) == 0) {
        //                 if (personas[j].numConsonantesSiguienteApellido() < personas[j + 1].numConsonantesSiguienteApellido()) {
        //                     aux = personas[j];
        //                     personas[j] = personas[j + 1];
        //                     personas[j + 1] = aux;
        //                 }
        //             }
        //             aux = personas[j];
        //             personas[j] = personas[j + 1];
        //             personas[j + 1] = aux;
        //         }
        //     }
        // }

        for (i = 0; i < 6; i++) {
            System.out.println(personas[i].getNombre());
        }
        System.out.println(personas);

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
                    matrizCostos[i][j] = (short) (365 + difFechas);
                } else {
                    matrizCostos[i][j] = difFechas;
                }

                System.out.print(matrizCostos[i][j] + " ");
            }
            System.out.println();
        }

        for (i = 0; i < 6; i++) {
            for (j = 0; j < 6; j++) {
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
                //cambio de bits assci
                auxChar = (auxChar >= 'A' && auxChar <= 'Z') ? (char) (auxChar + 32) : auxChar;

                /*
                b c d f g h 
                j k l m n p 
                q r s t v w 
                x y z
                */
                switch (auxChar) {
                    case 'b':
                    case 'j':
                    case 'q':
                    case 'x':
                        auxByte = 1;
                        break;
                    case 'c':
                    case 'k':
                    case 'r':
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

                // Vocal, espacio u otro caracter: no cuenta, seguir con la siguiente letra
                if (auxByte == 0) {
                    continue;
                }

                // El byte ya lo uso otra persona: probar con la siguiente consonante
                if (usados[auxByte - 1]) {
                    auxByte = 0;
                }
            }

            // Ninguna consonante dio un byte libre: usar el menor byte no usado
            if (auxByte == 0) {
                auxByte = 1;

                while (usados[auxByte - 1]) {
                    auxByte++;
                }
            }

            elementosBase[i] = auxByte;
            usados[auxByte - 1] = true;
            System.out.println(elementosBase[i]);
        }

        for (k = 0; k < 2; k++) {
            //primera permutacion de la familia: 3, 5, 1, 6, 2, 4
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

            // Suma de alphas (formula correcta):
            // alpha_actual = d_actual + suma(C[alpha_actual][alpha_multiplicada] * alpha_multiplicada)
            // recorriendo cada permutacion de atras hacia adelante.
            long costoTotalTodas = 0;
            long alphas[] = new long[6];
            byte permutacion[] = new byte[6];
            int numeroPermutacion = 0;

            menorCosto = Long.MAX_VALUE;
            menorPermutacion = null;

            while (!listaPermutacion.listaVacia()) {
                numeroPermutacion++;

                // Obtener la permutacion (los bytes 1..6) desde la cola
                colaPermutacion = listaPermutacion.inicio();
                listaPermutacion.quitar(colaPermutacion);

                for (i = 0; i < 6; i++) {
                    permutacion[i] = colaPermutacion.quitar();
                }

                pilaAlpha = new PilaAlpha();

                // i = posicion del alpha actual
                for (i = 5; i >= 0; i--) {
                    alphas[i] = pesos[permutacion[i] - 1];

                    // j = alphas que ya se calcularon (estan despues en la permutacion)
                    for (j = i + 1; j < 6; j++) {
                        alphas[i] = alphas[i]
                                + (long) matrizCostos[permutacion[i] - 1][permutacion[j] - 1] * alphas[j];
                    }

                    pilaAlpha.insertar(alphas[i]);
                }

                // Sumar todas las alphas con la pila
                costo = 0;

                while (!pilaAlpha.pilaVacia()) {
                    costo = costo + pilaAlpha.quitar();
                }

                System.out.print("P" + numeroPermutacion + " = (");
                for (i = 0; i < 6; i++) {
                    System.out.print(permutacion[i]);
                    if (i < 5) {
                        System.out.print(", ");
                    }
                }
                System.out.println(")  Costo total = " + costo);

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

            for (i = 5; i >= 0; i--) {
                {
                    elementosBase[i] = menorPermutacion.quitar();
                }
            }

        }
    }
}