package org.iesch.ad.Repaso_Ej3.Modelo;


import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Cliente {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    Long id;

    private String nif;
    private String nombre;
    private String direccion;
    private String ciudad;
    private String telefono;

    @OneToMany(mappedBy = "cliente")
    @ToString.Exclude
    List<Coche> coches;




}
