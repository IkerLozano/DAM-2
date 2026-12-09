package org.iesch.ad.ExamenJpaApplication.Modelo;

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
    private Double salario;

    @ManyToOne()
    @JoinColumn(name = "departamento_id", referencedColumnName = "id")
    @ToString.Exclude
    Departamento departamento;

}
