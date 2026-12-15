import java.util.List;
import java.util.Objects;

public class Pedido {

//    ID_PEDIDO;CLIENTE;CATEGORIA;IMPORTE;ESTADO;ARTICULOS
//    PED-101;Ana Gómez;Electrónica;320.50;ENTREGADO;Monitor 27"|Cable HDMI|Soporte VESA

    private String id;
    private String cliente;
    private String categoria;
    private double importe;
    private String estado;
    private List<String> articulos;

    public Pedido(String id, String cliente, String categoria, double importe, String estado, List<String> articulos) {
        this.id = id;
        this.cliente = cliente;
        this.categoria = categoria;
        this.importe = importe;
        this.estado = estado;
        this.articulos = articulos;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public double getImporte() {
        return importe;
    }

    public void setImporte(double importe) {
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

    @Override
    public String toString() {
        return "Pedido{" +
                "id='" + id + '\'' +
                ", cliente='" + cliente + '\'' +
                ", categoria='" + categoria + '\'' +
                ", importe=" + importe +
                ", estado='" + estado + '\'' +
                ", articulos=" + articulos +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Pedido pedido = (Pedido) o;
        return Double.compare(importe, pedido.importe) == 0 && Objects.equals(id, pedido.id) && Objects.equals(cliente, pedido.cliente) && Objects.equals(categoria, pedido.categoria) && Objects.equals(estado, pedido.estado) && Objects.equals(articulos, pedido.articulos);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, cliente, categoria, importe, estado, articulos);
    }
}
