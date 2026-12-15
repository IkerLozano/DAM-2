import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.LongStream;

public class Main {
    public static void main(String[] args) {


        Path archivo = Path.of("pedidos.csv"); //ruta del archivo

        List<String> lineas = new ArrayList<>(); //aqui guardare las lineas

        List<Porductos> productos = new ArrayList<>();

        //Leo los datos
        try {

            //lee todas las lineas del archivo y las mete en la lista lineas
            lineas = Files.readAllLines(archivo);

            //quito la primera linea
            lineas.removeFirst();

            for (String l : lineas){

                //System.out.println(l);

                String[] datos = l.split(";"); //separa las cosas por ;
                String[] articulos = datos[5].split("\\|"); //separa las cosas por |

                String ID_PEDIDO = datos[0];
                String CLIENTE = datos[1];
                String CATEGORIA = datos[2];
                double IMPORTE = Double.parseDouble(datos[3]);
                String ESTADO = datos[4];
                List<String> ListaArticulos = List.of(articulos);

                if (datos[0].matches("^PED-\\d{3}")){

                    productos.add(new Porductos(ID_PEDIDO,  CLIENTE,  CATEGORIA,  IMPORTE,  ESTADO, ListaArticulos));

                }

            }

            //Obtén el importe total de los pedidos agrupados por categoría.
            System.out.println("------CONSULTA 1-------");
            productos.stream().collect(Collectors.groupingBy(Porductos::getCATEGORIA, Collectors.summingDouble(Porductos::getIMPORTE)))
                    .forEach((c, i) -> System.out.println("Categoria: " + c +" | "+ "precio: " + i));



            //Calcula cuántos pedidos contienen el artículo "Funda Silicona" en su lista de artículos.
            System.out.println("------CONSULTA 2-------");
            System.out.println(productos.stream().filter(n -> n.getARTICULOS().contains("Funda Silicona")).count());


            /*
                Obtén los pedidos que cumplan las siguientes condiciones:
                - Pertenecen a la categoría "Electrónica".
                - Tienen un importe superior a 150 €.
                Ordena los resultados por importe de menor a mayor y muestra únicamente el identificador del pedido,
                el nombre del cliente y el importe. Guarda el resultado en una lista
             */
            System.out.println("------CONSULTA 3-------");
            List<String> consulta3 = productos.stream()
                    .filter(n -> n.getCATEGORIA().equals("Electrónica"))
                    .filter(n -> n.getIMPORTE() > 150)
                    .sorted(Comparator.comparing(Porductos::getIMPORTE))
                    .map(p-> ( p.getID_PEDIDO() + " - " + p.getCLIENTE() + " - " +  p.getIMPORTE()))
                    .toList();

            for (String p : consulta3){

                System.out.println(p);
            }



            //Comprueba si existe algún pedido que tenga un importe superior a 100 € y cuyo estado sea "CANCELADO".
            System.out.println("------CONSULTA 4-------");
            System.out.println(productos.stream().anyMatch(n -> n.getIMPORTE() > 100 && n.getESTADO().equals("CANCELADO")));


        } catch (IOException e) {
            throw new RuntimeException("El archivo no existe");
        }


        //Escribo los datos
        try {

            //ruta del destino
            Path archivoDestino = Path.of("datos/destino.csv");

            //Si la carpeta padre "datos" no existe, la crea. Si ya existe, no pasa nada.
            Files.createDirectories(archivoDestino.getParent());


            List<String> listaGuardar =  productos.stream()
                    .filter(n -> n.getESTADO().equals("PENDIENTE") && n.getIMPORTE() > 100)
                    .sorted(Comparator.comparing(Porductos::getIMPORTE))
                    .map(n -> n.getCLIENTE() + " - " + n.getID_PEDIDO() + " - " + n.getIMPORTE())
                    .toList();

            //escribe el contenido en el archivo
            //- Primer parámetro: dónde quieres escribir.
            //- Segundo parámetro: qué quieres escribir.
            //- StandardOpenOption.CREATE: crea el archivo si no existe
            Files.write(archivoDestino, listaGuardar, StandardOpenOption.CREATE);


        } catch (IOException e) {
            throw new RuntimeException("El archivo no existe");
        }

    }
}