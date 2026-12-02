import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Ejercicio1 {
    public static void main(String[] args) {

        List<String> lineas = new ArrayList<>();
        List<Pedido> pedidos = new ArrayList<>();
        try {
            // Si el archivo no existe lanzará una excepción que controlo con el try y catch
            lineas = Files.readAllLines(Path.of("pedidos.csv"));

            // Quito la cabecera
            lineas.removeFirst();

            pedidos = new ArrayList<>();
            // Guardo filtrando los elementos
            for (String linea : lineas) {
                List<String> campos = List.of(linea.split(";"));

                if (campos.get(0).matches("^PED-\\d{3}$")) {
                    pedidos.add(new Pedido(campos.get(0), campos.get(1), campos.get(2), Double.valueOf(campos.get(3)), campos.get(4), List.of(campos.get(5).split("[|]"))));
                }
            }

            // Consultas
            System.out.println("Consulta 1: "+pedidos.stream().collect(Collectors.groupingBy(Pedido::getCategoria, Collectors.summingDouble(Pedido::getImporte))));
            System.out.println("Consulta 2: "+pedidos.stream().filter(a -> a.getArticulos().contains("Funda Silicona")).count());
            System.out.println("Consulta 3: "+pedidos.stream().filter(a -> a.getCategoria().equals("Electrónica") && a.getImporte() > 150).sorted(Comparator.comparing(Pedido::getImporte)).map(a -> a.getPedido().concat(" " + a.getCliente().concat(" " + a.getImporte()))).toList());
            System.out.println("Consulta 4: "+(pedidos.stream().anyMatch(a -> a.getImporte() > 100 && a.getEstado().equals("CANCELADO"))));

        } catch (IOException e) {
            throw new RuntimeException("El archivo no existe");
        }

        // Escribo los datos filtrando antes
        try {
            // Los guardo en un string builder para hacer solo un "writeString" y poder hacer "resultados.forEach(string::append);"
            StringBuilder string = new StringBuilder();

            List<String> resultados = pedidos.stream().filter(a -> a.getEstado().equals("PENDIENTE") && a.getImporte() > 100).sorted(Comparator.comparing(Pedido::getImporte)).map(a -> a.getCliente().concat(" -> " + a.getPedido().concat(" (" + a.getImporte()+")\n"))).toList();

            resultados.forEach(string::append);

            Files.writeString(Path.of("datos/salida/alertas_pendientes.txt"), string);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
