package org.iesch.ad.demoSpringDataMongoProductor.modelos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LineaPedido {

    private String skuProducto;
    private String nombreProducto;
    private Integer cantidad;
    private double precioUnitario;

    public  Double getSubtotal(){
        return cantidad*precioUnitario;
    }


}
