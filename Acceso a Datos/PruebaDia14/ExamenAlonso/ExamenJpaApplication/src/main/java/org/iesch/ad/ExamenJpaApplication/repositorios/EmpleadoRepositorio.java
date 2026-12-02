package org.iesch.ad.ExamenJpaApplication.repositorios;

import org.iesch.ad.ExamenJpaApplication.modelos.Departamento;
import org.iesch.ad.ExamenJpaApplication.modelos.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmpleadoRepositorio extends JpaRepository<Empleado, Long> {
    List<Empleado> findBySalarioGreaterThan(Double salarioIsGreaterThan);

    List<Empleado> findByDepartamentoNombreEquals(String departamento);
}
