package org.iesch.ad.Repaso_Ej9.Servicio;


import jakarta.transaction.Transactional;
import org.iesch.ad.Repaso_Ej9.Modelo.Departamento;
import org.iesch.ad.Repaso_Ej9.Modelo.Empleado;
import org.iesch.ad.Repaso_Ej9.Repositorios.DepartamentoRepo;
import org.iesch.ad.Repaso_Ej9.Repositorios.EmpleadoRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class Servicio {

    @Autowired
    EmpleadoRepo empleadoRepo;

    @Autowired
    DepartamentoRepo departamentoRepo;


    public void altaEmpleado(String nombre, String puesto, Double salario, Long idDepto) {

        Empleado e = Empleado.builder()
                .nombre(nombre)
                .puesto(puesto)
                .salario(salario)
                .departamento(departamentoRepo.findById(idDepto).orElseThrow(() -> new IllegalArgumentException("El departamento no existe")))
                .build();

        empleadoRepo.save(e);

    }

    public void cambiarDepartamento(Long idEmp, Long idDepto) {

        Departamento d = departamentoRepo.findById(idDepto).orElseThrow(() -> new IllegalArgumentException("El departamento no existe"));
        Empleado e = empleadoRepo.findById(idEmp).orElseThrow(() -> new IllegalArgumentException("El empleado no existe"));

        e.setDepartamento(null);
        e.setDepartamento(d);

        empleadoRepo.save(e);

    }

    @Transactional
    public void borrarDepartamento(Long idDepto) {

        Departamento d = departamentoRepo.findById(idDepto).orElseThrow(() -> new IllegalArgumentException("El depratamento" + idDepto + "no existe"));

        List<Empleado> empleadoList = d.getEmpleados();


        if (empleadoList.isEmpty()){

            departamentoRepo.delete(d);

        }else{
           throw new IllegalArgumentException("El departamento aun tiene empleados");
        }


        /*
       for (Empleado e : d.getEmpleados()){

           e.setDepartamento(null);

           empleadoRepo.save(e);

       }

        departamentoRepo.delete(d);
         */


    }

    public List<Empleado> empleadosSalarioMayor(Double sal) {

        return empleadoRepo.empleadoConSalarioX(sal);
    }

    public List<Empleado> empleadosPorDepartamento(String depto) {

        return empleadoRepo.findByDepartamento_NombreEquals(depto);
    }

    public List<Empleado> listarEmpleadosConDepartamento() {

        return empleadoRepo.empleadoConDep();
    }

    public void borrarEmpleado(Long idEmp) {

        Empleado e = empleadoRepo.findById(idEmp).orElseThrow(()-> new IllegalArgumentException("El empleado [" + idEmp + "] no existe"));

        e.setDepartamento(null); //lo desbinculo del dep
        empleadoRepo.save(e);

        empleadoRepo.delete(e);

    }
}
