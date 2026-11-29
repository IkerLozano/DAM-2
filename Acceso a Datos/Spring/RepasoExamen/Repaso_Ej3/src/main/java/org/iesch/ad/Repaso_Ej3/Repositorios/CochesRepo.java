package org.iesch.ad.Repaso_Ej3.Repositorios;

import org.iesch.ad.Repaso_Ej3.Modelo.Coche;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface CochesRepo extends JpaRepository<Coche, String> {
}
