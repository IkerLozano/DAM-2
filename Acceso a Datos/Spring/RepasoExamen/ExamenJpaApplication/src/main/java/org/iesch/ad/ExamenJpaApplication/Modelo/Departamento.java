package org.iesch.ad.ExamenJpaApplication.Modelo;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Departamento {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    Long id;

    private String nombre;
    private String ubicacion;

    @OneToMany(mappedBy = "departamento")
    @ToString.Exclude
    List<Empleado> empleados;

}
