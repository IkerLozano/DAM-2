package TEMA_1.RepasoExamen.Streams.Ej3;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Main2 {

    public static void main(String[] args) {

        List<Productos> productos = new ArrayList<>();

        Path archivo = Path.of("src/TEMA_1/RepasoExamen/Streams/Ej3/products.csv");

        try {

            // Leer todas las líneas del archivo
            List<String> lineas = Files.readAllLines(archivo);

            // Empezar en 1 para saltarse la cabecera
            for (int i = 1; i < lineas.size(); i++) {

                String linea = lineas.get(i);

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

                // Crear el objeto y añadirlo a la lista
                Productos p = new Productos(productID, productName, supplierID, categoryID, quantityPerUnit, unitPrice, unitsInStock, unitsOnOrder, reorderLevel, discontinued);

                productos.add(p);
            }

            System.out.println("Productos cargados: " + productos.size());

        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }

        // A partir de aquí puedes realizar tus ejercicios con Streams

        productos.stream().forEach(p -> System.out.println(p.getProductName()));

    }
}