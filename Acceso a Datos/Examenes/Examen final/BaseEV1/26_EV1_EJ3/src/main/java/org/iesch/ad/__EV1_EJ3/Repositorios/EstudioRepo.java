package org.iesch.ad.__EV1_EJ3.Repositorios;


import org.iesch.ad.__EV1_EJ3.Modelo.Estudio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EstudioRepo extends JpaRepository<Estudio, Long> {
}
