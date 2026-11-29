package org.iesch.ad.Repaso_Ej3.Modelo;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Revision {


    @Id
    private String codigo;

    private boolean cambio_filtro;
    private boolean cambio_aceite;
    private double coste;

    @ManyToOne()
    @JoinColumn(name = "coche_id", referencedColumnName = "matricula")
    Coche coche;








}
