package org.iesch.ad.__EV1_EJ3.Modelo;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Videojuego {


    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    Long id;

    private String titulo;
    private String genero;
    private double precio;
    private boolean multiplataforma;
    private LocalDateTime fecha_alta;



    //antes de insertar un videojuego se pondra la fecha actual
    @PrePersist
    public void fechaAntes(){

        //if (this.fecha_alta.)

        this.fecha_alta = LocalDateTime.now();

    }

    @ManyToOne()
    @JoinColumn(name = "estudio_id")
    @ToString.Exclude
    Estudio estudio;
}
