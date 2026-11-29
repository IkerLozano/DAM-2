package org.iesch.ad.Repaso_Ej4.Servicio;


import jakarta.transaction.Transactional;
import org.iesch.ad.Repaso_Ej4.Modulos.Asignatura;
import org.iesch.ad.Repaso_Ej4.Modulos.Estudiante;
import org.iesch.ad.Repaso_Ej4.Repositorios.AsignaturaRepo;
import org.iesch.ad.Repaso_Ej4.Repositorios.EstudianteRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class Servicio {

    @Autowired
    EstudianteRepo estudianteRepo;

    @Autowired
    AsignaturaRepo asignaturaRepo;


    public void crearEstudiante(String nombre, String email) {

        Estudiante e1 = Estudiante.builder().nombre(nombre).email(email).build();

        estudianteRepo.save(e1);

    }

    public void crearAsignatura(String nombre) {

        Asignatura a1 = Asignatura.builder().nombre(nombre).build();

        asignaturaRepo.save(a1);

    }

    public void matricular(Long estudianteId, Long asignaturaId) {


        Estudiante e1 = estudianteRepo.findById(estudianteId).get();
        Asignatura a1 = asignaturaRepo.findById(asignaturaId).get();

        e1.setAsignaturas(List.of(a1));
        a1.setEstudiantes(List.of(e1));

        estudianteRepo.save(e1);
        asignaturaRepo.save(a1);

    }

    @Transactional
    public void desmatricular(Long estudianteId, Long asignaturaId) {

        Estudiante e1 = estudianteRepo.findById(estudianteId).get();
        Asignatura a1 = asignaturaRepo.findById(asignaturaId).get();

        e1.getAsignaturas().remove(a1);
        a1.getEstudiantes().remove(e1);

        estudianteRepo.save(e1);
        asignaturaRepo.save(a1);

    }

    @Transactional
    public List<Estudiante> listarEstudiantes() {

        List<Estudiante> estudiantesList = estudianteRepo.findAll();

        for (Estudiante e: estudiantesList){

            System.out.println("--> " + e);
        }

        return estudiantesList;

    }

    @Transactional
    public List<Asignatura> listarAsignaturas() {

        List<Asignatura> asignaturaList = asignaturaRepo.findAll();

        for (Asignatura a: asignaturaList){

            System.out.println("--> " + a);

        }

        return asignaturaList;

    }

    @Transactional
    public void borrarEstudiante(Long id) {

        Optional<Estudiante> e1 = estudianteRepo.findById(id);

        if (e1.isPresent()){

            Estudiante e2 = e1.get();

            for (Asignatura a : e2.getAsignaturas()){

                a.getEstudiantes().remove(e2);
                asignaturaRepo.save(a);

            }

            estudianteRepo.delete(e2);

        }

    }

    public void borrarAsignatura(long id) {

        Optional<Asignatura> a1 = asignaturaRepo.findById(id);

        if (a1.isPresent()){

            Asignatura a2 = a1.get();
            asignaturaRepo.delete(a2);

        }

    }
}
