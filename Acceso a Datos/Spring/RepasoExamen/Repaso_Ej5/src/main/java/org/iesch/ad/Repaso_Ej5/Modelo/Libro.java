package org.iesch.ad.Repaso_Ej5.Modelo;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Libro {


    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    Long id;

    private String titulo;
    private String autor;

    @ManyToOne
    //@JoinColumn(name = "categoria_id", referencedColumnName = "id")
    @ToString.Exclude
    Categoria categoria;


    //en el manyto one se pone el join colun y en el oneTomany el mapped

}
