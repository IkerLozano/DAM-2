package org.iesch.ad.Repaso_Ej4.Modulos;


import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Data
@Builder
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class Estudiante {



    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    Long id;

    private String nombre;
    private String email;


    @ManyToMany(mappedBy = "estudiantes", fetch = FetchType.EAGER)
    @ToString.Exclude
    List<Asignatura> asignaturas;

}
