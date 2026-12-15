import java.io.IOException;
import java.lang.classfile.attribute.LineNumberTableAttribute;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class MainPartidas {

    public static void main(String[] args) {


        Path archivo = Path.of("data/partidas.csv");

        List<String> lineas = new ArrayList<>();

        List<Partida> lista_partidas = new ArrayList<>();

        try {

            lineas = Files.readAllLines(archivo);

            lineas.removeFirst(); //quito la cabecera

            for (String l : lineas){

                String[] datos = l.split(";");

                String idPartida = datos[0];
                //LocalDate fecha = LocalDate.parse(datos[1]);
                LocalTime hora = LocalTime.parse(datos[1]);
                String jugador = datos[2];
                String juego = datos[3];
                String genero = datos[4];
                String plataforma = datos[5];
                int duracionMin = Integer.parseInt(datos[6]);
                int puntuacion = Integer.parseInt(datos[7]);
                boolean modoOnline = Boolean.parseBoolean(datos[8]);
                boolean logroDesbloqueado = Boolean.parseBoolean(datos[9]);


                lista_partidas.add(new Partida( idPartida,  hora,  jugador,  juego,  genero,  plataforma,  duracionMin,  puntuacion,  modoOnline,  logroDesbloqueado));

            }

            for (Partida p : lista_partidas){

                System.out.println(p);
            }






            //CONSULTAS
            List<Partida> partidas = cargarPartidas("data/partidas.csv");
            System.out.println("Partidas cargadas: " + partidas.size());


            System.out.println("\n--- 1. Partidas online con logro desbloqueado ---");
            consulta1OnlineYLogro(partidas);
            //lista_partidas.stream()
            //        .filter(n -> n.isModoOnline() = true);

            System.out.println("\n--- 2. Número de partidas por mes (ordenadas alfabéticamente) ---");
            consulta2PartidasPorMesOrdenadas(partidas);

            System.out.println("\n--- 3. Top 3 videojuegos más jugados ---");
            consulta3Top3JuegosMasJugados(partidas);
            //lista_partidas.stream()
            //        .collect(Collectors.groupingBy(Partida::getJuego))

            System.out.println("\n--- 4. Partidas en fin de semana y horario nocturno ---");
            consulta4FinDeSemanaYNoche(partidas);

        } catch (IOException e) {
            System.err.println("Error al leer el fichero: " + e.getMessage());
        }
    }

    // 1.1 Carga de datos (0,30 pts)
    public static List<Partida> cargarPartidas(String rutaRelativa) throws IOException {
        return new ArrayList<>();
    }

    // 1.2 Consulta 1 (0,25 pts)
    public static void consulta1OnlineYLogro(List<Partida> partidas) {
    }

    // 1.2 Consulta 2 (0,35 pts)
    public static void consulta2PartidasPorMesOrdenadas(List<Partida> partidas) {
    }

    // 1.2 Consulta 3 (0,30 pts)
    public static void consulta3Top3JuegosMasJugados(List<Partida> partidas) {
    }

    // 1.2 Consulta 4 (0,30 pts)
    public static void consulta4FinDeSemanaYNoche(List<Partida> partidas) {
    }
}