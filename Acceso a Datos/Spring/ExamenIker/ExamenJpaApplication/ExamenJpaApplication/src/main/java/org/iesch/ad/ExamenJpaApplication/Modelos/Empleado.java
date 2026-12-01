package org.iesch.ad.ExamenJpaApplication.Modelos;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor


public class Empleado {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    Long id;


    private String nombre;
    private String puesto;
    private double salario;


    @ManyToOne()
    @ToString.Exclude
    Departamento departamento;




}
