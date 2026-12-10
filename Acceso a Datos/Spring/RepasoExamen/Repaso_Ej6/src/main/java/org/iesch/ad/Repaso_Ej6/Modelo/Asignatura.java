package org.iesch.ad.Repaso_Ej6.Modelo;


import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Asignatura {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    Long id;

    private String nombre;

    @ManyToMany(mappedBy = "asignaturas", fetch = FetchType.EAGER)
    @ToString.Exclude
    List<Estudiante> estudiantes;

}
