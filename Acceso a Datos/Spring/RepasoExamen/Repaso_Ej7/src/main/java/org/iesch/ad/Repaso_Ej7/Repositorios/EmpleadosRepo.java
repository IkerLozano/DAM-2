package org.iesch.ad.Repaso_Ej7.Repositorios;


import org.iesch.ad.Repaso_Ej7.Modelo.Empleados;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmpleadosRepo extends JpaRepository<Empleados, Long> {

    List<Empleados> findByDepartamentos_IdEquals(Long idDep);
}
