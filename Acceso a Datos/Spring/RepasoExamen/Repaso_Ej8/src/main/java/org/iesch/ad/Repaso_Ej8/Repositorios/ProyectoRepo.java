package org.iesch.ad.Repaso_Ej8.Repositorios;


import org.iesch.ad.Repaso_Ej8.modelo.Proyecto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProyectoRepo extends JpaRepository<Proyecto, Long> {

    @Query("SELECT p.nombre, p.presupuesto, p.estado, d.nombre  FROM Proyecto p JOIN p.desarrolladors d")
    List<String> proyecto_desarollador();

    @Query("SELECT p FROM Proyecto p JOIN p.desarrolladors d WHERE d.id = :id")
    List<Proyecto> proyectosDeUnDesarrollador(@Param("id")Long id);
}
