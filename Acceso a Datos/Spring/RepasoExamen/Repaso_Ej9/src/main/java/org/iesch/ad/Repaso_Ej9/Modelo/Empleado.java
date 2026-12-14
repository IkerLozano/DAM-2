package org.iesch.ad.Repaso_Ej9.Modelo;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Empleado {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    Long id;

    private String nombre;
    private String puesto;
    private double salario;


    @ManyToOne()
    @JoinColumn(name = "departamento_id", referencedColumnName = "id")
    @ToString.Exclude
    Departamento departamento;

}
