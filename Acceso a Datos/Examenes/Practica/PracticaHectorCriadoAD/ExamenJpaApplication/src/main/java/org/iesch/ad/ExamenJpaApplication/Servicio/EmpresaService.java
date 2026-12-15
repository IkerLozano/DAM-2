package org.iesch.ad.ExamenJpaApplication.Servicio;

import jakarta.transaction.Transactional;
import org.iesch.ad.ExamenJpaApplication.modelo.Departamento;
import org.iesch.ad.ExamenJpaApplication.modelo.Empleado;
import org.iesch.ad.ExamenJpaApplication.repositorio.DepartamentoRepositorio;
import org.iesch.ad.ExamenJpaApplication.repositorio.EmpleadoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmpresaService {

    @Autowired
    DepartamentoRepositorio departamentoRepositorio;

    @Autowired
    EmpleadoRepositorio empleadoRepositorio;

    public void altaEmpleado(String nombre, String puesto, Double salario, Long idDep) {

        Optional<Departamento> departamentoOptional = departamentoRepositorio.findById(idDep);

        if (departamentoOptional.isPresent()) {

            Departamento departamento = departamentoOptional.get();

            Empleado empleado = Empleado.builder().nombre(nombre).puesto(puesto).salario(salario).departamento(departamento).build();

            empleadoRepositorio.save(empleado);


        } else {

            throw new IllegalArgumentException("ID DEL DEPARTAMENTO INVÁLIDO");

        }

    }

    public void cambiarDepartamento(Long idEmp, Long idNuevoDep) {

        Optional<Departamento> departamentoOptional = departamentoRepositorio.findById(idNuevoDep);

        if (!departamentoOptional.isPresent()) {

            throw new IllegalArgumentException("ID DEL DEPARTAMENTO INVÁLIDO");

        }

        Optional<Empleado> empleadoOptional = empleadoRepositorio.findById(idEmp);

        if (!empleadoOptional.isPresent()) {

            throw new IllegalArgumentException("ID DEL EMPLEADO INVÁLIDO");

        }

        Empleado empleado = empleadoOptional.get();
        empleado.setDepartamento(departamentoOptional.get());

        empleadoRepositorio.save(empleado);

    }

    @Transactional
    public void borrarDepartamento(Long idDep) {

        Optional<Departamento> departamentoOptional = departamentoRepositorio.findById(idDep);

        if (!departamentoOptional.isPresent()) {

            throw new IllegalArgumentException("ID DEL DEPARTAMENTO INVÁLIDO");

        }

        Departamento departamento = departamentoOptional.get();

        if (!departamento.getEmpleados().isEmpty()) {

            throw new IllegalStateException("NO SE PERMITE BORRAR UN DEPARTAMENTO CON EMPLEADOS DENTRO");

        }

        departamentoRepositorio.delete(departamento);

    }

    public List<Empleado> empleadosSalarioMayor(double salario) {

        return empleadoRepositorio.findAllBySalarioGreaterThan(salario);

    }

    public List<Empleado> empleadosPorDepartamento(String nombre) {

        return empleadoRepositorio.findAllByDepartamentoNombreIgnoreCase(nombre);

    }

    public List<Empleado> listarEmpleadosConDepartamento() {

        return empleadoRepositorio.findAll();

    }

}
