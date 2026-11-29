
package TEMA_1.API_Stream.Ejercicios.PackEjerciciosExamenStreams.Ej10;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Main_Nio2 {

    public static void main(String[] args) throws IOException {

        // 1. Indicamos la ruta del archivo utilizando NIO.2
        Path archivo = Path.of("src/TEMA_1/RepasoExamen/Streams/Ej3/products.csv");

        // 2. Creamos la lista donde guardaremos los productos
        List<Productos> productos = new ArrayList<>();


        // 4. Abrimos el archivo utilizando NIO.2
        try (BufferedReader leer = Files.newBufferedReader(archivo)) {


            leer.readLine();  // Saltamos la primera línea

            String linea;

            // Leemos el archivo línea por línea
            while ((linea = leer.readLine()) != null) {

                String[] datos = linea.split(",");

                int productID = Integer.parseInt(datos[0]);
                String productName = datos[1];
                int supplierID = Integer.parseInt(datos[2]);
                int categoryID = Integer.parseInt(datos[3]);
                String quantityPerUnit = datos[4];
                double unitPrice = Double.parseDouble(datos[5]);
                int unitsInStock = Integer.parseInt(datos[6]);
                int unitsOnOrder = Integer.parseInt(datos[7]);
                int reorderLevel = Integer.parseInt(datos[8]);
                boolean discontinued = Boolean.parseBoolean(datos[9]);

                // Creamos el producto y lo añadimos a la lista
                productos.add(new Productos(productID, productName, supplierID, categoryID, quantityPerUnit, unitPrice, unitsInStock, unitsOnOrder, reorderLevel, discontinued));
            }
        }

        // Mostramos los productos
        productos.forEach(System.out::println);


    }
}
