import desafio.estadoDelSistema.Producto;

public class SolicitudSeguimiento{
    private Integer cantidadDeProductos;
    private Producto producto;
    private Double tiempoDeArribo;

    public SolicitudSeguimiento(Double tiempoDeArribo, Producto producto, Integer cantidadDeProductos) {
        this.cantidadDeProductos = cantidadDeProductos;
        this.producto = producto;
        this.tiempoDeArribo = tiempoDeArribo;
    }
    public int getCantidadDeProductos() {
        return cantidadDeProductos;
    }
    public Producto getProducto() {
        return producto;
    }
    public Double getTiempoDeArribo() {
        return tiempoDeArribo;
    }

    
}
