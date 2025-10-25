package desafio.eventos;

import des.ContadoresEstadisticos;
import des.EstadoDelSistema;
import des.Evento;
import des.LibreriaDeRutinas;
import des.ListaDeEventos;
import desafio.componentesPropios.ContadoresEstadisticosDesafio;
import desafio.componentesPropios.LibreriaDeRutinasDesafio;
import desafio.estadoDelSistema.Desafio;
import desafio.estadoDelSistema.Cliente;
import desafio.estadoDelSistema.Empleada;

public class FinalizaAtencion extends Evento {
    Cliente cliente;
    Empleada empleada;

    public FinalizaAtencion(double tiempoDeOcurrencia, Cliente cliente, Empleada empleada) {
        super(tiempoDeOcurrencia);
        this.cliente = cliente;
        this.empleada = empleada;
    }

    @Override
    public void rutinaDeEvento(EstadoDelSistema modelo, ContadoresEstadisticos contadores, ListaDeEventos eventos,
                               LibreriaDeRutinas libreria) {

        ContadoresEstadisticosDesafio contadoresRutina = (ContadoresEstadisticosDesafio) contadores;
        Desafio modeloActual = (Desafio) modelo;
        LibreriaDeRutinasDesafio libreriaActual = (LibreriaDeRutinasDesafio) libreria;

        Double tiempoFinAtencion = getTiempoDeOcurrencia();
        cliente.setTiempoFinDeAtencion(tiempoFinAtencion); // Seteamos tiempo fin de atencion

        contadoresRutina.actualizarClientesProcesados(); // Calcular cantidad de clientes atendidos
        contadoresRutina.actualizartiempoTotalClientesEnKiosco((cliente.tiempoFinDeAtencion)-(cliente.tiempoDeArribo));

        contadoresRutina.actualizarCantidadProductos(cliente); // Actualizamos Cantidad Total de Productos
        modeloActual.desocuparEmpleada(empleada);



        if(modeloActual.hayClientesEsperando()) {

            contadoresRutina.acumularTamCola(modeloActual.cola.getCantClientesEsperando() ); // Actualizamos acumuladorTamCola
            contadoresRutina.actualizarCantEventos();

            Cliente clienteParaAtender = modeloActual.obtenerClienteParaAtender();  // Remover cliente para atender

            Double tiempoInicioAtencion = tiempoFinAtencion;
            clienteParaAtender.setTiempoInicioAtencion(tiempoInicioAtencion); // Setear tiempo inicio atencion

            //contadoresRutina.actualizarCantidadProductos(cliente); // Actualizamos Cantidad Total de Productos


            double duracionDelProcesamiento = (libreriaActual.tiempoDeProcesamiento(cliente)); // Calcular duracion de atencion cliente

            // Programar TiempoFinAtencion y Almacenar Cliente en Empleada
            Empleada empleada = modeloActual.atenderCliente(clienteParaAtender);

            // Agregamos evento FinalizaAtencion
            FinalizaAtencion nuevoEvento = new FinalizaAtencion(duracionDelProcesamiento, clienteParaAtender, empleada);
            eventos.agregar(nuevoEvento);
        }
        else {

            this.empleada.setTiempoFinUltimaAtencion(tiempoFinAtencion);

        }
    }

}
