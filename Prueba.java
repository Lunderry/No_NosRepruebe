import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
public class Prueba
{
    public static void main(String[] args)
    {
        String datos;

        datos = "Diego Sánchez Rivera\n8\n14\n"
                + "Diego Rafael García Sánchez\n7\n28\n"
                + "Andres Martínez Juarez\n8\n24\n"
                + "Daniel Ali Leza Ávila\n6\n14\n"
                + "Victor Baena Rodríguez\n9\n29\n"
                + "Osvaldo Najera Sandoval\n7\n17\n"
        ;
        System.setIn(new ByteArrayInputStream(datos.getBytes(StandardCharsets.UTF_8)));
        Aplicacion.main();
    }
}
