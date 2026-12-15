import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;

public class Main3 {
    public static void main(String[] args) throws IOException {


        Path carpetaDatos = Path.of("datos2");

        Path ficheroPrueba = carpetaDatos.resolve("prueba.txt");


        //si existe
        if (Files.exists(carpetaDatos)){

            System.out.println("La carpeta existe");


        }else{ //si no la creo

            Files.createDirectory(carpetaDatos);

        }

        //si el archvio dentro de la carpeta existe
        if (!Files.exists(ficheroPrueba)) {

            Files.createFile(ficheroPrueba);
            Files.writeString(ficheroPrueba, "hola buenas");
        }

        System.out.println("Es un fichero normal --> " + Files.isRegularFile(ficheroPrueba));
        System.out.println(Files.size(ficheroPrueba) + " bytes");


        //elimino el archivo
        Files.deleteIfExists(ficheroPrueba);

        //copiar
        Files.copy(Path.of("datos/copia.csv"), Path.of("datos2/copia.csv"), StandardCopyOption.REPLACE_EXISTING);

    }
}