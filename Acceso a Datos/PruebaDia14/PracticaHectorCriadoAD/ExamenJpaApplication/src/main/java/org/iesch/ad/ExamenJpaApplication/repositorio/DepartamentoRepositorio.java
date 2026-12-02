package org.iesch.ad.ExamenJpaApplication.repositorio;

import org.iesch.ad.ExamenJpaApplication.modelo.Departamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartamentoRepositorio extends JpaRepository<Departamento, Long> {
}
