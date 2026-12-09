package org.iesch.ad.ExamenJpaApplication.Repositorios;

import org.iesch.ad.ExamenJpaApplication.Modelo.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmpleadoRepo extends JpaRepository<Empleado, Long> {


    List<Empleado> findBySalarioGreaterThan(double s);

    List<Empleado> findByDepartamento_NombreEquals(String d);

    //@Query("SELECT e.nombre, d.nombre FROM Empleado e JOIN e.departamento d")
    //List<String> empleadoYdepartamento();
}
