package org.iesch.ad.Repaso_Ej2.Repositorios;


import org.iesch.ad.Repaso_Ej2.Modelo.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.w3c.dom.stylesheets.LinkStyle;

import java.util.List;

@Repository
public interface EstudianteRepo extends JpaRepository<Estudiante, Long> {

    @Query("SELECT e.nombre FROM Estudiante e JOIN e.asignaturas a WHERE a.id = :idAsignatura")
    List<String> estudaintesPorAsignatura(@Param("idAsignatura") Long idAsignatura);

    //Obtener todos los estudiantes que tengan un nombre determinado.
    List<Estudiante> findByNombreEquals(String nombre);


    //Obtener los estudiantes que estén matriculados en más de una cantidad determinada de asignaturas.
    @Query("SELECT DISTINCT e.nombre, SIZE(e.asignaturas) AS NumAsignaturas FROM Estudiante e JOIN e.asignaturas a WHERE SIZE(e.asignaturas) > :num")
    List<String> matriculadosEn(@Param("num") int num);
}
