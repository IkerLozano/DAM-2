package org.iesch.ad.Repaso_Ej6.Repositorio;


import org.iesch.ad.Repaso_Ej6.Modelo.Asignatura;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AsignaturaRepo extends JpaRepository<Asignatura, Long> {
}
