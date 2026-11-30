package TEMA_1.RepasoExamen.Compartor.Ej1;

import java.util.Comparator;

public class comparador implements Comparator<Paciente> {


    //comparator
    @Override
    public int compare(Paciente p1, Paciente p2) {

        int resultado =  p2.getGravedad() - p1.getGravedad();

        if (resultado == 0){
            resultado = p1.getLlegada().compareTo(p2.getLlegada());
        }

        return resultado;


    }


}
