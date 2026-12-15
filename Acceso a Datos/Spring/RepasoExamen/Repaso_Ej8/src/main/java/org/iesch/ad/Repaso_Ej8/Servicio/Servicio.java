package org.iesch.ad.Repaso_Ej8.Servicio;


import jakarta.transaction.Transactional;
import org.iesch.ad.Repaso_Ej8.Repositorios.DesarolladorRepo;
import org.iesch.ad.Repaso_Ej8.Repositorios.ProyectoRepo;
import org.iesch.ad.Repaso_Ej8.modelo.Desarrollador;
import org.iesch.ad.Repaso_Ej8.modelo.Proyecto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class Servicio {

    @Autowired
    DesarolladorRepo desarolladorRepo;

    @Autowired
    ProyectoRepo proyectoRepo;

    public void crearProyecto(String nombre, Double presupuesto, String estado) {

        Proyecto p = Proyecto.builder().nombre(nombre).presupuesto(presupuesto).estado(estado).build();

        proyectoRepo.save(p);

    }

    public void crearDesarrollador(String nombre, String especialidad, Double salario) {

        Desarrollador d = Desarrollador.builder().nombre(nombre).especialidad(especialidad).salario(salario).build();

        desarolladorRepo.save(d);

    }

    public void asignarDesarrollador(Long idProyecto, Long idDesarrollador) {


        Optional<Proyecto> p = proyectoRepo.findById(idProyecto);
        Optional<Desarrollador> d = desarolladorRepo.findById(idDesarrollador);

        if (p.isPresent() && d.isPresent()){

            Desarrollador d2 = d.get();
            Proyecto p2 = p.get();

            d2.setProyectos(List.of(p2));
            p2.setDesarrolladors(List.of(d2));

            desarolladorRepo.save(d2);
            proyectoRepo.save(p2);


        }else {
            System.out.println("O el proyecto el desarollador no existen");
        }


/*
        Proyecto p = proyectoRepo.findById(idProyecto).orElseThrow(() -> new IllegalArgumentException("no existe"));
        Desarrollador d = desarolladorRepo.findById(idDesarrollador).orElseThrow(() -> new IllegalArgumentException("No existe"));


        if (p.isPresent() && d.isPresent()){

            Desarrollador d2 = d.get();
            Proyecto p2 = p.get();

            d2.setProyectos(List.of(p2));
            p2.setDesarrolladors(List.of(d2));

            desarolladorRepo.save(d2);
            proyectoRepo.save(p2);


        }else {

            throw new IllegalArgumentException("no existe");

        }
*/

    }

    @Transactional
    public void quitarDesarrollador(Long idProyecto, Long idDesarrollador) {


        Optional<Proyecto> p = proyectoRepo.findById(idProyecto);
        Optional<Desarrollador> d = desarolladorRepo.findById(idDesarrollador);

        if (p.isPresent() && d.isPresent()){

            Desarrollador d2 = d.get();
            Proyecto p2 = p.get();


            p2.getDesarrolladors().remove(d2);
            d2.getProyectos().remove(p2);


            desarolladorRepo.save(d2);
            proyectoRepo.save(p2);


        }else {
            System.out.println("O el proyecto el desarollador no existen");
        }

    }

    public void listarProyectos() {

        proyectoRepo.proyecto_desarollador().forEach(System.out::println);

    }

    public void listarDesarrolladores() {

        desarolladorRepo.desarollador_proyecto().forEach(System.out::println);
    }

    public void buscarDesarrolladores(long l) {

        desarolladorRepo.findByProyectos_IdIs(l).forEach(System.out::println);

    }

    public void buscarProyectos(long l) {

        proyectoRepo.proyectosDeUnDesarrollador(l).forEach(System.out::println);

    }

    @Transactional
    public void borrarProyecto(long idProyecto) {

        Optional<Proyecto> p = proyectoRepo.findById(idProyecto);

        if (p.isPresent()){


            Proyecto p2 = p.get();


            for (Desarrollador d : p2.getDesarrolladors()){

                d.getProyectos().remove(p2);

                desarolladorRepo.save(d);

            }

           proyectoRepo.delete(p2);



        }else {
            System.out.println("El proyecto no existe");
        }

    }

    @Transactional
    public void borrarDesarrollador(long idDesarrollador) {

        Optional<Desarrollador> d = desarolladorRepo.findById(idDesarrollador);

        if (d.isPresent()){

            Desarrollador d2 = d.get();


            for (Proyecto p : d2.getProyectos()){

                p.getDesarrolladors().remove(d2);

                proyectoRepo.save(p);

            }

            desarolladorRepo.delete(d2);


        }else {
            System.out.println("O el proyecto el desarollador no existen");
        }

    }
}
