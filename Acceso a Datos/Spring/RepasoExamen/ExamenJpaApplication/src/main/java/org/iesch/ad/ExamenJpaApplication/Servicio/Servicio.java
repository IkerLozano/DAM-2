package org.iesch.ad.ExamenJpaApplication.Servicio;


import jakarta.transaction.Transactional;
import org.iesch.ad.ExamenJpaApplication.Modelo.Departamento;
import org.iesch.ad.ExamenJpaApplication.Modelo.Empleado;
import org.iesch.ad.ExamenJpaApplication.Repositorios.DepartamentoRepo;
import org.iesch.ad.ExamenJpaApplication.Repositorios.EmpleadoRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.parsing.EmptyReaderEventListener;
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

        Departamento d = departamentoRepo.findById(idDepto).get();

        Empleado e = Empleado.builder().nombre(nombre).puesto(puesto).salario(salario).departamento(d).build();

        empleadoRepo.save(e);

    }

    public void cambiarDepartamento(Long idEmp, Long idDepto) {

        Empleado e = empleadoRepo.findById(idEmp).get();
        Departamento d = departamentoRepo.findById(idDepto).get();

        e.setDepartamento(null);
        e.setDepartamento(d);

        empleadoRepo.save(e);

    }

    @Transactional
    public void borrarDepartamento(Long idDepto) {

        Optional<Departamento> d = departamentoRepo.findById(idDepto);

        if (d.isPresent()){

            Departamento d2 = d.get();

            for (Empleado e : d2.getEmpleados()) {

                e.setDepartamento(null);
                empleadoRepo.save(e);

            }

            departamentoRepo.delete(d2);

        }

        //hacer que si hay empleados no se borre

    }

    public List<Empleado> empleadosSalarioMayor(Double sal) {

        return empleadoRepo.findBySalarioGreaterThan(sal);

    }

    public List<Empleado> empleadosPorDepartamento(String depto) {

        return empleadoRepo.findByDepartamento_NombreEquals(depto);

    }

    public List<Empleado> listarEmpleadosConDepartamento() {

        return empleadoRepo.findAll();

    }
}
