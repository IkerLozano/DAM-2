package org.iesch.ad.Repaso_Ej7.Modelo;


import jakarta.persistence.*;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Empleados {


    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    Long id;

    private String nombre;
    private String apellidos;
    private String email;
    private double salario;

    @ManyToOne()
    @JoinColumn(name = "departamento_id", referencedColumnName = "id")
    @ToString.Exclude
    Departamentos departamentos;
}
