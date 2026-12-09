package org.iesch.ad.Repaso_Ej5.Repositorios;


import org.iesch.ad.Repaso_Ej5.Modelo.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LibroRepo extends JpaRepository<Libro, Long> {
}
