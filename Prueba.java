import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
public class Prueba
{
    public static void main(String[] args)
    {
        String datos;

        datos =  "andres martinez juarez\n8\n24\n"
        + "diego rafael garcia sanchez\n7\n28\n"
        + "osvaldo najera sandoval\n7\n17\n"
        + "daniel ali leza avila\n6\n14\n"
        + "victor baena rodriguez\n9\n29\n"
        +"diego sanchez rivera\n8\n14\n"
        ;
        System.setIn(new ByteArrayInputStream(datos.getBytes(StandardCharsets.UTF_8)));
        Aplicacion.main();
    }
}
