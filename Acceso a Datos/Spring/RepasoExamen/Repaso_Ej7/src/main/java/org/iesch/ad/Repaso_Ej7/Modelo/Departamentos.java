package org.iesch.ad.Repaso_Ej7.Modelo;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Departamentos {


    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    Long id;

    private String nombre;
    private String ubicacion;
    private LocalDate fechaCreacion;

    @OneToMany(mappedBy = "departamentos", fetch = FetchType.EAGER)
    @ToString.Exclude
    List<Empleados> empleados;
}
