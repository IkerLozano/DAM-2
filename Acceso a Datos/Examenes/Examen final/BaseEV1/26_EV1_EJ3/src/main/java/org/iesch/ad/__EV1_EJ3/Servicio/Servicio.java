package org.iesch.ad.__EV1_EJ3.Servicio;


import jakarta.persistence.PrePersist;
import jakarta.transaction.Transactional;
import org.iesch.ad.__EV1_EJ3.Modelo.Estudio;
import org.iesch.ad.__EV1_EJ3.Modelo.Videojuego;
import org.iesch.ad.__EV1_EJ3.Repositorios.EstudioRepo;
import org.iesch.ad.__EV1_EJ3.Repositorios.VideojuegoRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.beans.Transient;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EmptyStackException;
import java.util.List;

@Service
public class Servicio {



    @Autowired
    EstudioRepo estudioRepo;

    @Autowired
    VideojuegoRepo videojuegoRepo;


    List<String> generos = new ArrayList<>(Arrays.asList("RPG", "Roguelike", "Motroidvania", "Accion", "Aventura"));

    public Videojuego altaVideojuego(String titulo, String genero, double precio, boolean multi, Long idEstudio) {

        Estudio e = estudioRepo.findById(idEstudio).orElseThrow(() -> new IllegalArgumentException("El estudio no existe"));

        Videojuego v = Videojuego.builder()
                .titulo(titulo)
                .genero(genero)
                .precio(precio)
                .multiplataforma(multi)
                .estudio(e)
                .build();


        for (String g : generos){

            if (genero.equalsIgnoreCase(g)){

                estudioRepo.save(e);
                videojuegoRepo.save(v);

            }else{
                throw new IllegalArgumentException("Ese genero no existe");
            }

        }


        return v;
    }

    public void cambiarEstudio(Long idJuego, Long idNuevoEstudio) {

        Videojuego v = videojuegoRepo.findById(idJuego).orElseThrow(() -> new IllegalArgumentException("El juego no existe"));
        Estudio e = estudioRepo.findById(idNuevoEstudio).orElseThrow(() -> new IllegalArgumentException("El estudio no existe"));

        v.setEstudio(null); //lo desvinculo del anterior
        v.setEstudio(e); //le pongo el nuevo
        videojuegoRepo.save(v);


    }

    @Transactional
    public void borrarEstudio(Long idEstudio) {

        Estudio e = estudioRepo.findById(idEstudio).orElseThrow(() -> new IllegalArgumentException("El estudio no existe"));

        List<Videojuego> videojuegoList = e.getVideojuegos();//obtengo la lista de videos de ese estudio

        if (videojuegoList.isEmpty()){

            estudioRepo.delete(e);


        }else{

            throw  new IllegalArgumentException("No se puede borrar el estudio porque aun tiene videojuegos");

        }


    }

    public List<Videojuego> buscarEnRangoCercano(double refPrecio) {

        //refPrecio =

        return null;

    }

    public List<Videojuego> buscarDestacadosRecientes() {

        return null;

    }

    public List<Videojuego> buscarMultiplataformaPorTitulo(String texto) {

        return null;

    }
}
