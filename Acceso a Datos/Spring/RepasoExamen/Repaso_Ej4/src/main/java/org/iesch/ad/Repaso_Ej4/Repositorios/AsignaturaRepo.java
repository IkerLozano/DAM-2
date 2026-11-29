package org.iesch.ad.Repaso_Ej4.Repositorios;

import org.iesch.ad.Repaso_Ej4.Modulos.Asignatura;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AsignaturaRepo extends JpaRepository<Asignatura, Long> {
}
