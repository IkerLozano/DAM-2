package org.iesch.ad.Repaso_Ej9.Repositorios;


import org.iesch.ad.Repaso_Ej9.Modelo.Empleado;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmpleadoRepo extends JpaRepository<Empleado, Long> {

    @Query("SELECT e FROM Empleado e WHERE e.salario > :salario")
    List<Empleado> empleadoConSalarioX(@Param("salario")double salario);

    List<Empleado> findByDepartamento_NombreEquals(String dep);

    @EntityGraph(attributePaths = "departamento")
    @Query("SELECT e.nombre FROM Empleado e JOIN e.departamento d")
    List<Empleado> empleadoConDep();
}
