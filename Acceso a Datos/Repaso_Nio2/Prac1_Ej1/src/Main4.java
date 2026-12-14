import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

public class Main4 {
    public static void main(String[] args) throws IOException {


        Path archivo = Path.of("pedidos.csv");
        Path destino = Path.of("datos/nuevo.csv");

        List<String> lineas = new ArrayList<>();

        List<Porductos> prosuctos = new ArrayList<>();


        //leer
        try {

            lineas = Files.readAllLines(archivo);

            lineas.removeFirst();

            for (String l : lineas){

                //System.out.println(l);

                String[] datos = l.split(";");
                String[] articulos = datos[5].split("\\|");

                String ID_PEDIDO = datos[0];
                String CLIENTE = datos[1];
                String CATEGORIA = datos[2];
                double IMPORTE = Double.parseDouble(datos[3]);
                String ESTADO = datos[4];
                List<String> lista_ARTICULOS = List.of(articulos);


                if (datos[0].matches("^PED-\\d{3}")){

                    prosuctos.add(new Porductos( ID_PEDIDO,  CLIENTE,  CATEGORIA,  IMPORTE,  ESTADO, lista_ARTICULOS));

                }

            }

            prosuctos.stream().filter(n -> n.getIMPORTE() > 150).forEach(System.out::println);



        } catch (IOException e) {
            throw new RuntimeException("El archivo no existe " + e);
        }


        //escribir
        try {

            Files.write(destino, lineas, StandardOpenOption.CREATE);


        } catch (IOException e) {
            throw new RuntimeException("El archivo no existe " + e);
        }
    }
}