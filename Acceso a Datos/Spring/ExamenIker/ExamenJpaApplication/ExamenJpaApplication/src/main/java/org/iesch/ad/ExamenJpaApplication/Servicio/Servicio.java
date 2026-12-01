package org.iesch.ad.ExamenJpaApplication.Servicio;


import org.iesch.ad.ExamenJpaApplication.Modelos.Empleado;
import org.iesch.ad.ExamenJpaApplication.Repositorios.DepartamentoRepo;
import org.iesch.ad.ExamenJpaApplication.Repositorios.EmpleadosRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Servicio {



    @Autowired
    EmpleadosRepo empleadosRepo;

    @Autowired
    DepartamentoRepo departamentoRepo;



    public void altaEmpleado(String nombre, String puesto, Double salario, Long idDepto) {

        //Empleados e1 = Empleados.builder().nombre(nombre).puesto(puesto).salario(salario).build();
//
        //Departamento d1 = departamentoRepo.findById(idDepto).get();
//
        //e1.setDepartamentos(List.of(d1));
//
        //empleadosRepo.save(e1);

    }

    public void cambiarDepartamento(Long idEmp, Long idDepto) {


    }

    public void borrarDepartamento(Long idDepto) {


    }

    public List<Empleado> empleadosSalarioMayor(Double sal) {

        return null;

    }

    public List<Empleado> empleadosPorDepartamento(String depto) {

        return null;

    }

    public List<Empleado> listarEmpleadosConDepartamento() {

        return null;

    }
}
