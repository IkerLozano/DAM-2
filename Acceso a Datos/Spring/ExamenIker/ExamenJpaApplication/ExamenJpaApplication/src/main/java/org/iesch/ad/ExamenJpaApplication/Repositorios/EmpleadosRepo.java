package org.iesch.ad.ExamenJpaApplication.Repositorios;


import org.iesch.ad.ExamenJpaApplication.Modelos.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmpleadosRepo extends JpaRepository<Empleado, Long> {
}
