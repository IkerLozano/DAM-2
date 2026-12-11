package org.iesch.ad.Repaso_Ej7.Repositorios;


import org.iesch.ad.Repaso_Ej7.Modelo.Departamentos;
import org.iesch.ad.Repaso_Ej7.Modelo.Empleados;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DepartamentoRepo extends JpaRepository<Departamentos, Long> {

    //Dos formas de hacerlo

    //Departamentos findByEmpleados_IdEquals(Long idEmp);

    @Query("SELECT e.nombre, d.nombre FROM Empleados e JOIN e.departamentos d WHERE e.id = :idEmp ")
    List<String> depapartamentoCliente(@Param("idEmp")Long idEmp);
}
