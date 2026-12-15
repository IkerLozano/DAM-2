package org.iesch.ad.__EV1_EJ3.Repositorios;


import org.iesch.ad.__EV1_EJ3.Modelo.Videojuego;
import org.springframework.aop.target.LazyInitTargetSource;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VideojuegoRepo extends JpaRepository<Videojuego, Long> {

    //List<Videojuego> findByFirstnameIgnoreCase
}
