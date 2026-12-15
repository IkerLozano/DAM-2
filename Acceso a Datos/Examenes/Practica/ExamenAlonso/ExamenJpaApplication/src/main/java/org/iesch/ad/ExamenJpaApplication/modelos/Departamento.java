package org.iesch.ad.ExamenJpaApplication.modelos;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.event.spi.PreDeleteEvent;

import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Builder
@ToString
public class Departamento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private String ubicacion;

    @OneToMany(mappedBy = "departamento")
    @Builder.Default
    @ToString.Exclude
    List<Empleado> empleados = new ArrayList<>();


}
