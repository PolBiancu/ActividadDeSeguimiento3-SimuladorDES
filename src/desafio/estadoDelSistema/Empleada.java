package desafio.estadoDelSistema;
import java.util.NoSuchElementException;
import java.util.Optional;


public class Empleada {
    Cliente clienteEnAtencion;
    Boolean estadoOcupada;
    Double tiempoFinUltimaAtencion;
    Double tiempoTotalLibre;
    int cantidadDeClientesAtendidos;


    public Empleada(Boolean estadoOcupada) {
        super();
        this.estadoOcupada = estadoOcupada;
        this.clienteEnAtencion = null;
        this.tiempoFinUltimaAtencion = 0.0;
        this.tiempoTotalLibre = 0.0;
        this.cantidadDeClientesAtendidos=0;
    }

    public void pasarAOcupada(Cliente cliente) {
        estadoOcupada = true;
        clienteEnAtencion = cliente;
        // this.tiempoTotalLibre += (tiempoActual - this.tiempoFinUltimaAtencion);
        // this.tiempoFinUltimaAtencion = tiempoFinUltimaAtencion;
    }



    public Double getTiempoTotalLibre() {
        return tiempoTotalLibre;
    }

    public Double getTiempoFinUltimaAtencion() {
        return tiempoFinUltimaAtencion;
    }

    public void setTiempoTotalLibre(Double tiempo) {
        this.tiempoTotalLibre += tiempo;
    }

    public void setEstadoOcupada(boolean estado) {
        estadoOcupada = estado;
    }

    public void setTiempoFinUltimaAtencion(Double tiempoFinUltimaAtencion) {
        this.tiempoFinUltimaAtencion = tiempoFinUltimaAtencion;
    }
    public void actualizarCantidadDeClientesAtendidos() {
        cantidadDeClientesAtendidos++;
    }

    public int getCantidadDeClientesAtendidos() {
        return cantidadDeClientesAtendidos;
    }
}
