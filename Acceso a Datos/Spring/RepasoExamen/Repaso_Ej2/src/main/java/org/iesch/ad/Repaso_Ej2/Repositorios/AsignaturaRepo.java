package org.iesch.ad.Repaso_Ej2.Repositorios;


import org.iesch.ad.Repaso_Ej2.Modelo.Asignatura;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AsignaturaRepo extends JpaRepository<Asignatura, Long> {

    @Query("SELECT a FROM Asignatura a JOIN a.estudiantes e WHERE e.id = :idEstudiante")
    List<Asignatura> asignaturasPorEstudiante(@Param("idEstudiante") Long idEstudiante);


    //Obtener las asignaturas que tengan más horas que una cantidad indicada.
    List<Asignatura> findByHorasGreaterThan(int horas);

    //Dado el DNI de un estudiante, obtener todas las asignaturas en las que está matriculado.
    List<Asignatura> findByEstudiantes_DniEquals(String dni);

    @Query("SELECT DISTINCT a.nombre, SIZE(a.estudiantes) AS NumEstudiantes FROM Asignatura a JOIN a.estudiantes e GROUP BY a.nombre")
    List<String> AsignaturaYNum();
}
