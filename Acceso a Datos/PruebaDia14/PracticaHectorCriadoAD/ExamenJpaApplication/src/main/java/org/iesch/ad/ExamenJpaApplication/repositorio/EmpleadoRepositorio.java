package org.iesch.ad.ExamenJpaApplication.repositorio;

import org.iesch.ad.ExamenJpaApplication.modelo.Empleado;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmpleadoRepositorio extends JpaRepository<Empleado, Long> {

    List<Empleado> findAllBySalarioGreaterThan(double salario);

    List<Empleado> findAllByDepartamentoNombreIgnoreCase(String nombre);

    @EntityGraph(attributePaths = {"departamento"})
    List<Empleado> findAll();

}
