package desafio.estadoDelSistema;
import des.EstadoDelSistema;

import java.util.LinkedList;
import java.util.Optional;
import java.util.Queue;

public class Desafio extends EstadoDelSistema {
    public ColaDeClientes cola;
    public Queue<Empleada> empleadasDeTurno;

    public void inicializar(int cantidadEmpleadas){
        // Inicializar la cola y el servidor (servidor libre al inicio)
        cola = new ColaDeClientes();
        empleadasDeTurno = new LinkedList<>();

        for (int i = 0; i < cantidadEmpleadas; i++) {
            Empleada empleadaDeTurno = new Empleada(false);
            empleadasDeTurno.add(empleadaDeTurno);
        }
    }
    public boolean hayClientesEsperando() {
        return !(cola.getColaDeClientes().isEmpty());
    }

    public Cliente obtenerClienteParaAtender(){
        return cola.desencolarCliente();
    }

    public boolean estanEmpleadasOcupadas(){
        return empleadasDeTurno.stream().allMatch(e -> (e.estadoOcupada));
    }

    public void encolarCliente(Cliente clienteParaAgregar){
        if (cola == null) cola = new ColaDeClientes();
        cola.encolarCliente(clienteParaAgregar);


    }
    public Empleada atenderCliente(Cliente clienteParaAtender) {
        return empleadasDeTurno.stream()
                .filter(e -> !e.estadoOcupada)
                .findFirst()
                .map(e -> {
                    e.pasarAOcupada(clienteParaAtender);
                    return e;
                })
                .orElse(null);
    }


    public void desocuparEmpleada (Empleada empleada){
        //empleadasDeTurno.stream().filter(e -> e.estadoOcupada).findAny().ifPresent(e-> e.setEstadoOcupada(false) );
        empleada.setEstadoOcupada(false);
        empleada.actualizarCantidadDeClientesAtendidos();
    }

}
