package org.iesch.ad.Repaso_Ej8.modelo;


import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Proyecto {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    Long id;

    private String nombre;
    private double presupuesto;
    private String estado;

    @ManyToMany(mappedBy = "proyectos")
    @ToString.Exclude
    List<Desarrollador> desarrolladors;

}
