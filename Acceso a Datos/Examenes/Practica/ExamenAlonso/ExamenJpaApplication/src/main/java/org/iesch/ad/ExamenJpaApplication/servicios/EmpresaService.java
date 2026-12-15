package org.iesch.ad.ExamenJpaApplication.servicios;

import jakarta.transaction.Transactional;
import org.iesch.ad.ExamenJpaApplication.modelos.Departamento;
import org.iesch.ad.ExamenJpaApplication.modelos.Empleado;
import org.iesch.ad.ExamenJpaApplication.repositorios.DepartamentoRepositorio;
import org.iesch.ad.ExamenJpaApplication.repositorios.EmpleadoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.beans.Transient;
import java.util.List;

@Service
public class EmpresaService {

    @Autowired
    EmpleadoRepositorio empleadoRepositorio;

    @Autowired
    DepartamentoRepositorio departamentoRepositorio;

    public void altaEmpleado(String nombre, String puesto, Double salario, Long idDepto) {

        // Creo y guardo el empleado controlando que exista el departamento

        empleadoRepositorio.save(Empleado
                .builder()
                .nombre(nombre)
                .puesto(puesto)
                .salario(salario)
                .departamento(departamentoRepositorio.findById(idDepto).orElseThrow(()->new IllegalArgumentException("El id: ["+idDepto+ "] de departamento no existe")))
                .build());
    }

    public void cambiarDepartamento(Long idEmp, Long idDepto) {
        // Selecciono el empleado
        Empleado empleado = empleadoRepositorio.findById(idEmp).orElseThrow(()->new IllegalArgumentException("El id: ["+idEmp+ "] de empleado no existe"));
        // Le asigno el departamento
        empleado.setDepartamento(departamentoRepositorio.findById(idDepto).orElseThrow(()->new IllegalArgumentException("El id: ["+idDepto+ "] de departamento no existe")));
        // Lo guardo
        empleadoRepositorio.save(empleado);
    }

    @Transactional
    public void borrarDepartamento(Long idDepto) {
        // Selecciono el departamento
        Departamento departamento = departamentoRepositorio.findById(idDepto).orElseThrow(()->new IllegalArgumentException("El id: ["+idDepto+ "] de departamento no existe"));
        // Si tiene algún empleado lanzo una excepción
        if (!departamento.getEmpleados().isEmpty()) throw new IllegalArgumentException("El id: ["+idDepto+ "] aún tiene empleados");
        // Lo elimino, al no tener empleados no hay problemas de Foreing Key
        departamentoRepositorio.delete(departamento);
    }

    public List<Empleado> empleadosSalarioMayor(Double sal) {
        return empleadoRepositorio.findBySalarioGreaterThan(sal);
    }

    public List<Empleado> empleadosPorDepartamento(String depto) {
        return empleadoRepositorio.findByDepartamentoNombreEquals(depto);
    }

    public List<Empleado> listarEmpleadosConDepartamento() {
        return empleadoRepositorio.findAll();
    }
}
