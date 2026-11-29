package TEMA_1.RepasoExamen.Streams.Ej1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Main{

    public static void main(String[] args){


        List<Persona> personas = new ArrayList<>(Arrays.asList(
                new Persona("Iker", 19),
                new Persona("Lucía", 45),
                new Persona("Carlos", 20),
                new Persona("María", 31),
                new Persona("Javier", 17),
                new Persona("Sofía", 22)
        ));


        //Calcula la edad promedio de las personas.
        System.out.println(personas.stream().collect(Collectors.averagingInt(Persona::getEdad)));


        //Encuentra la persona más joven.
        System.out.println(personas.stream().sorted(Comparator.comparing(Persona::getEdad)).limit(1).toList());


        //Imprime una lista con los nombres de las personas mayores de 30 años
        personas.stream().filter(e -> e.getEdad() > 30).map(Persona::getNombre).forEach(System.out::println);

    }
}
