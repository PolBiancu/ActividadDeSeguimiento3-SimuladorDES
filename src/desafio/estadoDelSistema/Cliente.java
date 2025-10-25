package desafio.estadoDelSistema;

public class Cliente{

    public Double tiempoDeArribo;
    public Double tiempoFinDeAtencion;
    public Double tiempoInicioAtencion;
    int cantidadDeProductos;
    Producto tipoDeProducto;
    private java.util.Random random = new java.util.Random();

    public Cliente(Double tiempoDeArribo) {

        this.tiempoDeArribo = tiempoDeArribo;
        this.tiempoFinDeAtencion = 0.0;
        this.tiempoInicioAtencion = 0.0;

        if (random.nextDouble() <= 0.7){
            this.tipoDeProducto = Producto.BEBIDA_SALUDABLE;
            double u = random.nextDouble();

            if (u <= 0.57) {
                this.cantidadDeProductos = 1;
            } else if (u <= 0.90) {
                this.cantidadDeProductos = 2;
            } else {
                this.cantidadDeProductos = 3;
            }

        } else {
            double u = random.nextDouble();
            this.tipoDeProducto = Producto.PANADERIA;
            if (u <= 0.27) {
                this.cantidadDeProductos = 1;
            } else if (u <= 0.52) {
                this.cantidadDeProductos = 2;
            } else if (u <= 0.87) {
                this.cantidadDeProductos = 3;
            } else {
                this.cantidadDeProductos = 4;
            }
        }

    }

    public Double getTiempoDeArribo() {
        return tiempoDeArribo;
    }

    public Double getTiempoFinDeAtencion() {
        return tiempoFinDeAtencion;
    }

    public Double getTiempoInicioAtencion() {
        return tiempoInicioAtencion;
    }

    public void setTiempoDeArribo(Double tiempoDeArribo) {
        this.tiempoDeArribo = tiempoDeArribo;
    }

    public void setTiempoFinDeAtencion(Double tiempoFinDeAtencion) {
        this.tiempoFinDeAtencion = tiempoFinDeAtencion;
    }

    public void setTiempoInicioAtencion(Double tiempoInicioAtencion) {
        this.tiempoInicioAtencion = tiempoInicioAtencion;
    }

    public void setCantidadDeProductos(int cantidadDeProductos) {
        this.cantidadDeProductos = cantidadDeProductos;
    }

    public int getCantidadDeProductos() {
        return cantidadDeProductos;
    }

    public void setTipoDeProducto(Producto tipoDeProducto) {
        this.tipoDeProducto = tipoDeProducto;
    }

    public Producto getTipoDeProducto() {
        return tipoDeProducto;
    }
}

