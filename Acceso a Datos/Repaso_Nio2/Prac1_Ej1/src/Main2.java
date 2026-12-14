import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Main2 {
    public static void main(String[] args) {

        Path archivo = Path.of("pedidos2.csv");
        Path destino = Path.of("datos/copia.csv");

        List<String> linea = new ArrayList<>();

        List<Porductos> productos = new ArrayList<>();


        //leer
        try {

            linea = Files.readAllLines(archivo);

            linea.removeFirst();

            for (String l : linea){

                //System.out.println(l);

                String[] datos = l.split(";");
                String[] id = datos[0].split(",");
                String[] articulos = datos[4].split("\\|");

                String ID_PEDIDO = id[0];
                String CLIENTE = id[1];
                String CATEGORIA = datos[1];
                double IMPORTE = Double.parseDouble(datos[2]);
                String ESTADO = datos[3];
                List<String> Lista_ARTICULOS = List.of(articulos);

                productos.add(new Porductos( ID_PEDIDO,  CLIENTE,  CATEGORIA,  IMPORTE,  ESTADO, Lista_ARTICULOS));

            }


            productos.stream().filter(n -> n.getIMPORTE() > 150)
                    .map(Porductos::getID_PEDIDO)
                    .forEach(System.out::println);





        } catch (IOException e) {
            throw new RuntimeException("EL ARCHIVO NO EXISTE");
        }


        //escribir
        try {


            Files.write(destino, linea);


        } catch (IOException e) {
            throw new RuntimeException("EL ARCHIVO NO EXISTE");
        }


    }
}