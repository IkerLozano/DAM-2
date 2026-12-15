import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {

        Path rutaArchivo = Path.of("pedidos.csv");

//      Compruebo si el archivo existe
        if (Files.exists(rutaArchivo)) {

            System.out.println("El fichero " + rutaArchivo + " existe");

        } else {

            System.out.println("El fichero " + rutaArchivo + " NO existe");
            return; // Si el fichero no existe no voy a poder continuar
        }

//      Leer y cargar todos los datos

        List<Pedido> pedidos = new ArrayList<>();
        try {

//          Leo todas las línaes del archivo y las almaceno en una lista de String
            List<String> lines = Files.readAllLines(rutaArchivo);

            // Recorro cada línea que me ha devuelto
            boolean primero = true;
            for (String e : lines) {

//              Evito el encabezado
                if (primero) {
                    primero = false;
                    continue;
                }

//              Divido los campos que están separados por punto y coma
                String[] campos = e.split(";");
                if (campos[0].matches("^PED-\\d{3}$")) {

                    try {

                        String id = campos[0];
                        String cliente = campos[1];
                        String categoria = campos[2];
                        double importe = Double.parseDouble(campos[3]);
                        String estado = campos[4];
                        List<String> articulos = new ArrayList<>(List.of(campos[5].split("\\|")));

                        pedidos.add(new Pedido(id, cliente, categoria, importe, estado, articulos));
                    } catch (NumberFormatException err) {

//                      Me puede saltar una excepción si el importe está mal escrito o no sigue el formato de decimales en java
                        System.out.println("Formato del registro inválido: " + err);

                    }

                }

            }

        } catch (IOException e) {

            System.out.println("Error en la lectura del archivo");
            e.printStackTrace();

        }

        System.out.println("-------- IMPORTE TOTAL POR CADA CATEGORÍA --------");
        pedidos.stream().collect(Collectors.groupingBy(Pedido::getCategoria, Collectors.summingDouble(Pedido::getImporte))).forEach((s, aLong) -> System.out.println(s + " | " + aLong));

        System.out.println("-------- CUÁNTOS PEDIDOS INCLUYEN EL ARTICULO FUNDA SILICONA --------");
        System.out.println(pedidos.stream().filter(pedido -> pedido.getArticulos().contains("Funda Silicona")).count());

        System.out.println("-------- FILTRADO Y ORDENACIÓN --------");
        pedidos.stream()
                .filter(pedido -> pedido.getCategoria().equalsIgnoreCase("electrónica") && pedido.getImporte() > 150.0)
                .sorted(Comparator.comparing(Pedido::getImporte, Comparator.reverseOrder()))
                .map(pedido -> pedido.getId() + " | " + pedido.getCliente() + " | " + pedido.getImporte())
                .forEach(System.out::println);

        System.out.println("-------- COMPROBACIÓN DE CONDICIÓN --------");
        boolean existe = pedidos.stream().anyMatch(pedido -> pedido.getEstado().equalsIgnoreCase("CANCELADO") && pedido.getImporte() > 100.0);

        if (existe) {

            System.out.println("El pedido cumple con la condición");

        } else {

            System.out.println("El pedido NO cumple con la condición");
        }

        List<String> registrosSalida = pedidos.stream()
                .filter(pedido -> pedido.getEstado().equalsIgnoreCase("PENDIENTE") && pedido.getImporte() > 100)
                .map(pedido -> pedido.getCliente() + " -> " + pedido.getId() + " (" + pedido.getImporte() + "€)").toList();

        Path rutaSalida = Path.of("datos/salida/alertas_pendientes.txt");

        // Si el archivo no existe lo crea en la ruta especificada
        try {
            Files.write(rutaSalida, registrosSalida);
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }


    }
}