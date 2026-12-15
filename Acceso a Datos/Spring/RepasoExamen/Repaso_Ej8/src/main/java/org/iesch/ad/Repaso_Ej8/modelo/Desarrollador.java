package org.iesch.ad.Repaso_Ej8.modelo;


import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Desarrollador {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    Long id;

    private String nombre;
    private String especialidad;
    private double salario;


    @ManyToMany()
    @JoinTable(
            name = "proyecto_desarrollador",
            joinColumns = @JoinColumn(name = "desarrollador_id", referencedColumnName = "id"),
            inverseJoinColumns = @JoinColumn(name = "proyecto_id", referencedColumnName = "id")
    )
    @ToString.Exclude
    List<Proyecto> proyectos;

}
