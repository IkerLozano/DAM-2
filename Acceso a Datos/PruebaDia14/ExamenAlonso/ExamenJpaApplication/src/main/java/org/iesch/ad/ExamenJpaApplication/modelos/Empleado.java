package org.iesch.ad.ExamenJpaApplication.modelos;

import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Builder
@ToString
public class Empleado {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private String puesto;
    private Double salario;

    @ManyToOne
    @JoinColumn(name = "departamento_id")
    @ToString.Exclude
    Departamento departamento;
}
