import java.util.List;

public class Porductos {


    private String ID_PEDIDO;
    private String CLIENTE;
    private String CATEGORIA;
    private double IMPORTE;
    private String ESTADO;
    private List<String> ARTICULOS;

    //constructor
    public Porductos(String ID_PEDIDO, String CLIENTE, String CATEGORIA, double IMPORTE, String ESTADO, List<String> ARTICULOS) {
        this.ID_PEDIDO = ID_PEDIDO;
        this.CLIENTE = CLIENTE;
        this.CATEGORIA = CATEGORIA;
        this.IMPORTE = IMPORTE;
        this.ESTADO = ESTADO;
        this.ARTICULOS = ARTICULOS;
    }


    //getter y setter
    public String getID_PEDIDO() {
        return ID_PEDIDO;
    }

    public void setID_PEDIDO(String ID_PEDIDO) {
        this.ID_PEDIDO = ID_PEDIDO;
    }

    public String getCLIENTE() {
        return CLIENTE;
    }

    public void setCLIENTE(String CLIENTE) {
        this.CLIENTE = CLIENTE;
    }

    public String getCATEGORIA() {
        return CATEGORIA;
    }

    public void setCATEGORIA(String CATEGORIA) {
        this.CATEGORIA = CATEGORIA;
    }

    public double getIMPORTE() {
        return IMPORTE;
    }

    public void setIMPORTE(double IMPORTE) {
        this.IMPORTE = IMPORTE;
    }

    public String getESTADO() {
        return ESTADO;
    }

    public void setESTADO(String ESTADO) {
        this.ESTADO = ESTADO;
    }

    public List<String> getARTICULOS() {
        return ARTICULOS;
    }

    public void setARTICULOS(List<String> ARTICULOS) {
        this.ARTICULOS = ARTICULOS;
    }


    //ToString
    @Override
    public String toString() {
        return "Porductos{" +
                "ID_PEDIDO='" + ID_PEDIDO + '\'' +
                ", CLIENTE='" + CLIENTE + '\'' +
                ", CATEGORIA='" + CATEGORIA + '\'' +
                ", IMPORTE=" + IMPORTE +
                ", ESTADO='" + ESTADO + '\'' +
                ", ARTICULOS=" + ARTICULOS +
                '}';
    }
}
