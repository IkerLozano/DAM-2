package org.iesch.ad.ExamenJpaApplication.Modelos;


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


    @OneToMany()
    @JoinColumn(name = "departamento_id", referencedColumnName = "id")
    List<Empleado> empleado;




}
