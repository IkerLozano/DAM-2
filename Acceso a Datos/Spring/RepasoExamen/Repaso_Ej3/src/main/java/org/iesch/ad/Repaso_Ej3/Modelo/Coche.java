package org.iesch.ad.Repaso_Ej3.Modelo;


import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Coche {


    @Id
    @Column(length = 8)
    String matricula;

    private String marca;
    private String modelo;
    private String color;
    private double precio;

    //RELACION CON CLIENTE
    @ManyToOne()
    @JoinColumn(name = "cliente_id", referencedColumnName = "id")
    Cliente cliente;


    //RELACION CON REVISION
    @OneToMany(mappedBy = "coche")
    @ToString.Exclude
    List<Revision> revision;



}
