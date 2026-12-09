package org.iesch.ad.Repaso_Ej5.Modelo;


import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Categoria {


    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    Long id;


    private String nombre;

    @OneToMany(mappedBy = "categoria")
    @ToString.Exclude
    List<Libro> libros;
}
