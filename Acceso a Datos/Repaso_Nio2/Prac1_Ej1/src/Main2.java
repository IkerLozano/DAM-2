import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Main2 {
    public static void main(String[] args) {


        Path archivo = Path.of("pedidos.csv");
        Path destino = Path.of("datos/destino.csv");

        List<String> lineas = new ArrayList<>();

        List<Porductos> productos = new ArrayList<>();


        //Escribir
        try {

            lineas = Files.readAllLines(archivo);

            lineas.removeFirst();

            for (String l : lineas){

                //System.out.println(l);

                String[] datos = l.split(";");
                String[] articulos = datos[5].split("\\|");

                String ID_PEDIDO  = datos[0];
                String CLIENTE = datos[1];
                String CATEGORIA = datos[2];
                double IMPORTE = Double.parseDouble(datos[3]);
                String ESTADO = datos[4];
                List<String> lista_ARTICULOS = List.of(articulos);


                if (datos[0].matches("^PED-\\d{3}")) {
                    productos.add(new Porductos(ID_PEDIDO, CLIENTE, CATEGORIA, IMPORTE, ESTADO, lista_ARTICULOS));
                }

            }

            productos.stream().filter(n-> n.getIMPORTE() > 150).forEach(System.out::println);




        } catch (IOException e) {
            throw new RuntimeException("El archivo no existe: " + e);
        }


        //Leer
        try {

            Files.write(destino, lineas, StandardOpenOption.CREATE);



        }catch (IOException e){
            throw new RuntimeException("El archivo no existe: " + e);
        }


    }
}