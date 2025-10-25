package des;

/* Subprograma que inicializa el modelo en t=0.*/

/***************************************/
/* NO MODIFICAR PARA USAR EL SIMULADOR */

import desafio.estadoDelSistema.Desafio;

/***************************************/

public class RutinaDeInicializacion {
	
	public void run(RelojDeSimulacion reloj, EstadoDelSistema modelo, ContadoresEstadisticos contadores, ListaDeEventos eventos, LibreriaDeRutinas libreria, int cantEmpleados) {

		Desafio modeloDesafio = (Desafio) modelo;

		//Setear el reloj de simulación en 0.
		reloj.inicializar();
		
		//Inicializar el estado del sistema.
		modeloDesafio.inicializar(cantEmpleados);
		
		//Inicializar  los contadores estadísticos.
		contadores.inicializar();
		
		//Inicializar la lista de eventos.
		eventos.inicializar();
		
	}

}
