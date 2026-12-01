package org.iesch.ad.ExamenJpaApplication.Repositorios;


import org.iesch.ad.ExamenJpaApplication.Modelos.Departamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartamentoRepo extends JpaRepository<Departamento, Long> {
}
