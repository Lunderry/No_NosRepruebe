import java.util.Scanner;
public class Aplicacion
{
    public static void main()
    {
        Scanner sc = new Scanner(System.in);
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
        for(i = 0; i < 5; i++)
        {
            for(j = 0; j < 5 - i; j++)
            {
                if(personas[j].numCaracteresNombre() > personas[j + 1].numCaracteresNombre())
                {
                    aux = personas[j];
                    personas[j] = personas[j + 1];
                    personas[j + 1] = aux;
                }
            }
        }
        //ordenar alfabeticamente por el nombre completo
        for(i = 0; i < 5; i++)
        {
            for(j = 0; j < 5 - i; j++)
            {
                if(personas[j].numCaracteresNombre() == personas[j + 1].numCaracteresNombre() && personas[j].getNombre().compareToIgnoreCase(personas[j + 1].getNombre()) > 0)
                {
                    aux = personas[j];
                    personas[j] = personas[j + 1];
                    personas[j + 1] = aux;
                }
            }
        }
        //Obtener pesos y colocarlos en el vector de pesos
        for(i=0;i < 6; i++)
        {
            pesos[i] = personas[i].numCaracteresTotales();
        }
        for(i=0;i < 6; i++)
        {
            System.out.println(pesos[i]);
        }
        for(i=0; i< 6; i++)
        {
            for(j=0; j < 6; j++)
            {
                difFechas = (short)(personas[j].calcularDiaDelAño() - personas[i].calcularDiaDelAño());
                if(difFechas < 0)
                {
                    matrizCostos[i][j] = (short)(365 - difFechas);
                }
                else
                {
                    matrizCostos[i][j] = difFechas;
                }
                
            }
        }
    }
}