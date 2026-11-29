package org.iesch.ad.Repaso_Ej3.Repositorios;

import org.iesch.ad.Repaso_Ej3.Modelo.Revision;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface RevisionRepo extends JpaRepository<Revision, String> {
}
