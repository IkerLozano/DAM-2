package org.iesch.ad.Repaso_Ej9.Repositorios;


import org.iesch.ad.Repaso_Ej9.Modelo.Departamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartamentoRepo extends JpaRepository<Departamento, Long> {
}
