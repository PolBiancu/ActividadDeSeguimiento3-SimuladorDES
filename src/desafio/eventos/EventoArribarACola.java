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

public class EventoArribarACola extends Evento {

    public EventoArribarACola(double tiempoDeOcurrencia) {
        super(tiempoDeOcurrencia);
    }

    @Override
    public void rutinaDeEvento(EstadoDelSistema modelo, ContadoresEstadisticos contadores, ListaDeEventos eventos,
                               LibreriaDeRutinas libreria) {

        Desafio modeloActual = (Desafio) modelo;
        LibreriaDeRutinasDesafio libreriaActual = (LibreriaDeRutinasDesafio) libreria;
        ContadoresEstadisticosDesafio contadoresRutina =(ContadoresEstadisticosDesafio) contadores;
        Double tiempoDeArribo = this.getTiempoDeOcurrencia();

        //Agendar el próximo arribo de solicitud.
        EventoArribarACola nuevoEvento = new EventoArribarACola(libreriaActual.tiempoEntreArribosClientes());
        eventos.agregar(nuevoEvento);

        //Procesar este arribo, para lo cual es necesario generar la solicitud que acaba de arribar.
        Cliente cliente = new Cliente(tiempoDeArribo);

        if(modeloActual.estanEmpleadasOcupadas()) {

            contadoresRutina.acumularTamCola(modeloActual.cola.getCantClientesEsperando() ); // Actualizamos acumuladorTamCola
            contadoresRutina.actualizarCantEventos();

            modeloActual.encolarCliente(cliente); // Almacenar Cliente en la Cola
        }

        else {
            double tiempoInicioAtencion = tiempoDeArribo;
            cliente.setTiempoInicioAtencion(tiempoInicioAtencion); // Setear tiempo inicio atencion

            contadoresRutina.actualizarCantEventos();

            double duracionDelProcesamiento = (libreriaActual.tiempoDeProcesamiento(cliente)); // Calcular duracion de atencion cliente

            // Programar TiempoFinAtencion y Almacenar Cliente en Empleada
            Empleada empleada = modeloActual.atenderCliente(cliente);

            empleada.setTiempoTotalLibre(tiempoInicioAtencion-(empleada.getTiempoFinUltimaAtencion()));

            // Agregamos evento FinalizaAtencion
            FinalizaAtencion nuevoEventoAdicional = new FinalizaAtencion(duracionDelProcesamiento, cliente, empleada);
            eventos.agregar(nuevoEventoAdicional);
        }
    }

}
