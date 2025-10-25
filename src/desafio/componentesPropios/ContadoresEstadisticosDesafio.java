package desafio.componentesPropios;

import des.ContadoresEstadisticos;
import desafio.estadoDelSistema.Cliente;
import desafio.estadoDelSistema.Empleada;
import desafio.estadoDelSistema.Producto;


public class ContadoresEstadisticosDesafio extends ContadoresEstadisticos {
    public int cantClientesProcesados;
    public int cantBebibasSaludables;
    public int cantProductosPanaderia;
    public double tiempoTotalClientesEnKiosco;
    public int acumuladorTamCola = 0;
    public int cantEventos = 0;

    private java.util.Random random = new java.util.Random();


    public void inicializar() {
        // Acá inicializás los contadores al comenzar la simulación
        cantClientesProcesados = 0;
        cantBebibasSaludables=0;
        cantProductosPanaderia=0;
        tiempoTotalClientesEnKiosco=0;
    }
    public void actualizarClientesProcesados() {
        cantClientesProcesados++;
    }

    public void acumularTamCola(int tamCola) {
        this.acumuladorTamCola += tamCola;
    }

    public void actualizarCantEventos() {
        this.cantEventos += 1;
    }

    public void actualizartiempoTotalClientesEnKiosco(Double tiempoTotalClienteEnKiosco) {
        tiempoTotalClientesEnKiosco += tiempoTotalClienteEnKiosco;
    }

    public void actualizarCantidadProductos(Cliente clienteParaAtender){

        if (clienteParaAtender.getTipoDeProducto() == Producto.BEBIDA_SALUDABLE){
            cantBebibasSaludables+= clienteParaAtender.getCantidadDeProductos();
        } else {
            cantProductosPanaderia += clienteParaAtender.getCantidadDeProductos();
        }
        System.out.print("/n Cantidad de bebidas /n" + cantBebibasSaludables);
        System.out.print("/n Cantidad de Panaderia /n" + cantProductosPanaderia);
    }

    //Obtención de salidas

    public double beneficiosObtenidos (){
        return (cantProductosPanaderia * Producto.PANADERIA.getBeneficioUnitario()) + (cantBebibasSaludables * Producto.BEBIDA_SALUDABLE.getBeneficioUnitario());
    }

    public double longitudPromedioClientesEnCola(){
        return (double)acumuladorTamCola / (double) cantEventos;
    }

    public double tiempoPromedioClientesEnKiosco(){
        return (double) (tiempoTotalClientesEnKiosco/  cantClientesProcesados);
    }
    public double tasaAtencionDeClientesPorHoraEmpleada(Empleada empleada){
        return (double) empleada.getCantidadDeClientesAtendidos()/ (double)8; //promedio de atencion de la empleada en la jornada de 8 hs
    }

    public double porcentajeDeTiempoLibreEmpleada (Empleada empleada){
        return (empleada.getTiempoTotalLibre() / 480) *100; // minutos libres de la empleada sobre minutos de la jornada total
    }


}
