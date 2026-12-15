package org.iesch.ad.Repaso_Ej8.Repositorios;


import org.iesch.ad.Repaso_Ej8.modelo.Desarrollador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DesarolladorRepo extends JpaRepository<Desarrollador, Long> {

    @Query("SELECT d.nombre, d.especialidad, d.salario, p.nombre  FROM Desarrollador d JOIN d.proyectos p")
    List<String> desarollador_proyecto();

    List<Desarrollador> findByProyectos_IdIs(Long id);
}
