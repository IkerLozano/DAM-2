package org.iesch.ad.Repaso_Ej7.Servicio;


import jakarta.transaction.Transactional;
import org.iesch.ad.Repaso_Ej7.Modelo.Departamentos;
import org.iesch.ad.Repaso_Ej7.Modelo.Empleados;
import org.iesch.ad.Repaso_Ej7.Repositorios.DepartamentoRepo;
import org.iesch.ad.Repaso_Ej7.Repositorios.EmpleadosRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.context.LifecycleAutoConfiguration;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class Servicio {

    @Autowired
    EmpleadosRepo empleadosRepo;

    @Autowired
    DepartamentoRepo departamentoRepo;


    public void crearDepartamento(String nombre, String ubicacion, LocalDate fecha) {

        Departamentos d = Departamentos.builder().nombre(nombre).ubicacion(ubicacion).fechaCreacion(fecha).build();

        departamentoRepo.save(d);

    }

    public void crearEmpleado(String nombre, String apellidos, String email, Double salario, Long idDepartamento) {

        Optional<Departamentos> d = departamentoRepo.findById(idDepartamento);

        Empleados  e = Empleados.builder().nombre(nombre).apellidos(apellidos).email(email).salario(salario).build();

        if (d.isPresent()){

            Departamentos d1 = d.get();
            e.setDepartamentos(d1);

            empleadosRepo.save(e);

        }else{
            System.out.println("El departamento no existe");
        }

    }

    @Transactional
    public List<Departamentos> listarDepartamentos() {

        List<Departamentos> departamentosList = departamentoRepo.findAll();

        return departamentosList;

    }

    public List<Empleados> listarEmpleadosDepartamento(long idDep) {

        return empleadosRepo.findByDepartamentos_IdEquals(idDep);

    }

    public void buscarDepartamentoEmpleado(long idEmp) {

        System.out.println(departamentoRepo.depapartamentoCliente(idEmp));

    }

    public void cambiarDepartamento(Long idEmpleado, Long idDepartamento) {

        Optional<Empleados> e = empleadosRepo.findById(idEmpleado);
        Optional<Departamentos> d = departamentoRepo.findById(idDepartamento);

        if (e.isPresent() && d.isPresent()){

            Empleados e2 = e.get();
            Departamentos d2 = d.get();

            //quito de la lista de empelados de Depatamentos al empelado (desde dep), esto no haria falta
            List<Empleados> empleadosList = d2.getEmpleados();
            empleadosList.remove(e2);

            //quito el empleado de su departamento, lo dejo sin (desde empleado)
            e2.setDepartamentos(null);


            e2.setDepartamentos(d2); //le asigno el nuevo

            empleadosRepo.save(e2);

        }else{
            System.out.println("El empleado o el departamento no existen");
        }

    }

    public void borrarEmpleado(long idEmp) {

        Optional<Empleados> e = empleadosRepo.findById(idEmp);

        if (e.isPresent()){

            Empleados e2 = e.get();

            e2.setDepartamentos(null); //le quito la relacion con su dep antes de borrarlo

            empleadosRepo.delete(e2);

        }else{
            System.out.println("El empelado  no existe");
        }

    }

    public void borrarDepartamento(long idDep) {

        Optional<Departamentos> d = departamentoRepo.findById(idDep);

        if (d.isPresent()){

            Departamentos d2 = d.get();


            for (Empleados e : d2.getEmpleados()){

                e.setDepartamentos(null);
                empleadosRepo.save(e);
            }

            departamentoRepo.delete(d2);


            /*
            Otra manera de hacerlo
            List<Empleados> empleadosList = d2.getEmpleados();

            for (Empleados e : empleadosList){

                e.setDepartamentos(null);
                empleadosRepo.save(e);
                departamentoRepo.save(d2);

            }

            departamentoRepo.delete(d2);

             */

        }else{
            System.out.println("El departamento no existe");
        }

    }

    public void trasladarEmpleados(Long origen, Long destino) {

        Optional<Departamentos> dOrigen = departamentoRepo.findById(origen);
        Optional<Departamentos> dDestino = departamentoRepo.findById(destino);

        if (dOrigen.isPresent() && dDestino.isPresent()){

            Departamentos d2Origen = dOrigen.get();
            Departamentos d2Destino = dDestino.get();


            for (Empleados e : d2Origen.getEmpleados()){

                //quito la realcion desde empelado
                e.setDepartamentos(null);

                //le asigno el nuevo dep
                e.setDepartamentos(d2Destino);

                //guardo
                empleadosRepo.save(e);

            }

        }else{
            System.out.println("Alguno de los departamentos no existe");
        }

    }
}
