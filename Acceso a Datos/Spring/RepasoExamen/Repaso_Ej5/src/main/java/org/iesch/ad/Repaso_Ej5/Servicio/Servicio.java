package org.iesch.ad.Repaso_Ej5.Servicio;

import jakarta.transaction.Transactional;
import org.iesch.ad.Repaso_Ej5.Modelo.Categoria;
import org.iesch.ad.Repaso_Ej5.Modelo.Libro;
import org.iesch.ad.Repaso_Ej5.Repositorios.CategoriaRepo;
import org.iesch.ad.Repaso_Ej5.Repositorios.LibroRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.CharArrayReader;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.stream.LongStream;

@Service
public class Servicio {

    @Autowired
    LibroRepo libroRepo;

    @Autowired
    CategoriaRepo categoriaRepo;

    Scanner sc = new Scanner(System.in);


    public void crearCategoria(String nombre) {

        Categoria c = Categoria.builder().nombre(nombre).build();

        categoriaRepo.save(c);

    }

    public void crearLibro(String titulo, String autor, long idCategoria) {

        Categoria c = categoriaRepo.findById(idCategoria).get();

        Libro l = Libro.builder().titulo(titulo).autor(autor).categoria(c).build();

        libroRepo.save(l);

    }

    public List<Categoria> listarCategorias() {

        List<Categoria> categoriaList = categoriaRepo.findAll();

        for (Categoria c : categoriaList){
            //System.out.println(c);
        }

        return categoriaList;

    }

    public List<Libro> listarLibros(Long aLong) {

        List<Libro> libroList = libroRepo.findAll();

        for (Libro l : libroList){
            //System.out.println(l);
        }

        return libroList;
    }

    public void borrarLibro(long idLibro) {

        Optional<Libro> l = libroRepo.findById(idLibro);

        if (l.isPresent()){

            Libro l2 = l.get();

            l2.setCategoria(null);

            libroRepo.save(l2);

            libroRepo.delete(l2);

        }

    }

    @Transactional
    public void borrarCategoria(long idCategoria) {

        Categoria c = categoriaRepo.findById(idCategoria).get();

        if (!c.getLibros().isEmpty()){

            System.out.println("No se puede borrar una categoria que aun tiene libros");
            System.out.println("¿Quires pasar los libros a otra categoria? (S|N)");
            String resp = sc.nextLine();

            if (resp.equals("S")){

                List<Libro> libroList = c.getLibros();

                for (Libro l : libroList){
                    l.setCategoria(null);
                    libroRepo.save(l);
                }

                System.out.println("Id de la nueva caregoria");
                Long idNuevaCategoria = sc.nextLong();

                Categoria cNueva = categoriaRepo.findById(idNuevaCategoria).get();

                for (Libro l: libroList){
                    l.setCategoria(cNueva);
                    libroRepo.save(l);
                }

            }


        }else{

            categoriaRepo.delete(c);
        }

    }

    public void cambiarCategoria(long idLibro, long idLCategoria) {

        Libro l = libroRepo.findById(idLibro).get();

        Categoria c = categoriaRepo.findById(idLCategoria).get();

        l.setCategoria(null);
        l.setCategoria(c);

        libroRepo.save(l);

    }
}