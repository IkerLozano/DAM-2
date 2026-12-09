package org.iesch.ad.Repaso_Ej5.Repositorios;


import org.iesch.ad.Repaso_Ej5.Modelo.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoriaRepo extends JpaRepository<Categoria, Long> {
}
