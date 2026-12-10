package org.iesch.ad.Repaso_Ej6.Servicio;

import jakarta.transaction.Transactional;
import org.iesch.ad.Repaso_Ej6.Modelo.Asignatura;
import org.iesch.ad.Repaso_Ej6.Modelo.Estudiante;
import org.iesch.ad.Repaso_Ej6.Repositorio.AsignaturaRepo;
import org.iesch.ad.Repaso_Ej6.Repositorio.EstudianteRepo;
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

        Estudiante e = Estudiante.builder().nombre(nombre).email(email).build();

        estudianteRepo.save(e);

    }



    public void crearAsignatura(String nombre) {

        Asignatura a = Asignatura.builder().nombre(nombre).build();

        asignaturaRepo.save(a);
    }

    public void matricular(Long idEstudiante, Long idAsignatura) {

        Optional<Estudiante> e = estudianteRepo.findById(idEstudiante);
        Optional<Asignatura> a = asignaturaRepo.findById(idAsignatura);

        if (e.isPresent() && a.isPresent()){

            Estudiante e2 = e.get();
            Asignatura a2 = a.get();

            a2.setEstudiantes(List.of(e2));
            e2.setAsignaturas(List.of(a2));

            asignaturaRepo.save(a2);
            estudianteRepo.save(e2);

            System.out.println("El estudinate " + e2.getNombre() + " se a matriculado en " + a2.getNombre());

        }else{
            System.out.println("La asignatura o el estudiante no existen");
        }

    }


    @Transactional
    public void desmatricular(Long idEstudiante, Long idAsignatura) {

        Optional<Estudiante> e = estudianteRepo.findById(idEstudiante);
        Optional<Asignatura> a = asignaturaRepo.findById(idAsignatura);

        if (e.isPresent() && a.isPresent()){

            Estudiante e2 = e.get();
            Asignatura a2 = a.get();

            List<Asignatura> asignaturas = e2.getAsignaturas();

            asignaturas.remove(a2);

            estudianteRepo.save(e2);
            asignaturaRepo.save(a2);


            System.out.println("El estudinate " + e2.getNombre() + " se a desmatriculado de " + a2.getNombre());

        }else{
            System.out.println("La asignatura o el estudiante no existen");
        }

    }

    @Transactional
    public List<Estudiante> listarEstudiantes() {

        List<Estudiante> estudianteList = estudianteRepo.findAll();


        return estudianteList;

    }

    @Transactional
    public List<Asignatura> listarAsignaturas() {

        List<Asignatura> asignaturaList = asignaturaRepo.findAll();


        return asignaturaList;

    }

    public void borrarEstudiante(long idEstudiante) {

        Optional<Estudiante> e = estudianteRepo.findById(idEstudiante);

        if (e.isPresent()){

            Estudiante e2 = e.get();

            //para que cuando se borre el estudinate no se quede con la relacion con asignatura
            e2.setAsignaturas(null);
            estudianteRepo.save(e2);

            estudianteRepo.delete(e2);

        }else{
            System.out.println("El estudiante no existe");
        }

    }

    public void borrarAsignatura(long idAsignatura) {

        Optional<Asignatura> a = asignaturaRepo.findById(idAsignatura);

        if (a.isPresent()){

            Asignatura a2 = a.get();

            List<Estudiante> estudianteList = a2.getEstudiantes();

            //quito la relacion con estudiante
            for (Estudiante e : estudianteList){

                e.getAsignaturas().remove(a2);
                estudianteRepo.save(e);
            }


            asignaturaRepo.delete(a2);

        }else{
            System.out.println("La asignatura no existe");
        }
    }



}
