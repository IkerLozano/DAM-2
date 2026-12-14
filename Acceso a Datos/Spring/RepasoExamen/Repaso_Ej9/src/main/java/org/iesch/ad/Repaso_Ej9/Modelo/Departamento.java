package org.iesch.ad.Repaso_Ej9.Modelo;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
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
