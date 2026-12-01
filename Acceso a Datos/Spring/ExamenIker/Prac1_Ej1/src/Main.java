import java.io.BufferedReader;
import java.lang.reflect.ParameterizedType;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Array;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {


        Path archivo = Path.of("pedidos.csv");

        List<Pedidos> pedidosList = new ArrayList<>();

        try (BufferedReader leer = Files.newBufferedReader(archivo)) {

            leer.readLine();

            String linea;

            

            while((linea = leer.readLine()) != null){


                System.out.println(linea);



            }


        } catch (Exception e) {
            System.out.println("El archivo no existe: " + e.getMessage());
        }


    }
}