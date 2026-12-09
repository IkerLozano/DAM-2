package org.iesch.ad.demoSpringDataMongoProductor.modelos;


import jdk.jfr.Enabled;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Document(collation = "pedidos")
public class Pedido {


    @Id
    private String id;
    private String codigoPedido;
    private String emailCliente;
    private LocalDateTime fecha;
    private String estado; //pendiente, enviado, entregado

    private Direccion direccionEnvio; //subdocumento enbebido (1:1) (mongo)

    //lista de subdocumnetos enbebidos(1:N)
    @Builder.Default
    private List<LineaPedido> lineas = new ArrayList<>();


}
