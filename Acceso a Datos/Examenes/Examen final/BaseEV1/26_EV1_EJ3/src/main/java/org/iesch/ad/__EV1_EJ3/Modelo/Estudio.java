package org.iesch.ad.__EV1_EJ3.Modelo;


import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.EmbeddedTable;
import org.springframework.aop.target.LazyInitTargetSource;

import java.util.List;

@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Estudio {


    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    Long id;

    private String nombre;
    private String pais;


    @OneToMany(mappedBy = "estudio")
    @ToString.Exclude
    List<Videojuego> videojuegos;

}
