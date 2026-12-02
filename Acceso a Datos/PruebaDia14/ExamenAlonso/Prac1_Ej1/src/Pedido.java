import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private String pedido;
    private String cliente;
    private String categoria;
    private Double importe;
    private String estado;
    private List<String> articulos;

    public Pedido(String pedido, String cliente, String categoria, Double importe, String estado, List<String> articulos) {
        this.pedido = pedido;
        this.cliente = cliente;
        this.categoria = categoria;
        this.importe = importe;
        this.estado = estado;
        this.articulos = articulos;
    }

    public String getPedido() {
        return pedido;
    }

    public void setPedido(String pedido) {
        this.pedido = pedido;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public Double getImporte() {
        return importe;
    }

    public void setImporte(Double importe) {
        this.importe = importe;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public List<String> getArticulos() {
        return articulos;
    }

    public void setArticulos(List<String> articulos) {
        this.articulos = articulos;
    }

    public Pedido() {
    }

    @Override
    public String toString() {
        return "Pedido{" +
                "pedido='" + pedido + '\'' +
                ", cliente='" + cliente + '\'' +
                ", categoria='" + categoria + '\'' +
                ", importe=" + importe +
                ", estado='" + estado + '\'' +
                ", articulos=" + articulos +
                '}';
    }
}


