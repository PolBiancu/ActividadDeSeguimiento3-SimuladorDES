package des;

import desafio.componentesPropios.ContadoresEstadisticosDesafio;
import desafio.componentesPropios.GeneradorDeReportesDesafio;
import desafio.componentesPropios.LibreriaDeRutinasDesafio;
import desafio.estadoDelSistema.Desafio;
import desafio.eventos.EventoArribarACola;

/* Subprograma que invoca a la Rutina de Tiempo para determinar evento inminente, 
 * transfiriendo el control a la Rutina de Evento asociada para que actualice el
 * Estado del Sistema. */

public class ProgramaPrincipal {

	//NO MODIFICAR! Creación de los componentes propios del ejemplo.
	private static Desafio modelo;
	private static ContadoresEstadisticos contadores;
	private static GeneradorDeReportes reporte;
	private static LibreriaDeRutinas libreria;
	private static ListaDeEventos eventos;

	// NO MODIFICAR!
	public static void main(String[] args) {

		int cantEmpleadas = 2;

		//Creación de los componentes propios del ejemplo a ejecutar.
		crearComponentesDependientes();

		//Creación de los componentes generales.
		RutinaDeInicializacion inicializacion = new RutinaDeInicializacion();
		RutinaDeTiempo manejoDeTiempo = new RutinaDeTiempo();
		RelojDeSimulacion reloj = new RelojDeSimulacion();

		System.out.println("------------------------------------------------------");
		System.out.println("***INICIALIZACION Con " + cantEmpleadas);
		System.out.println("------------------------------------------------------");

		//Flujo de control
		inicializacion.run(reloj,modelo,contadores,eventos,libreria, cantEmpleadas);

		do {

			System.out.println("------------------------------------------------------");
			System.out.println("***PROGRAMA PRINCIPAL *** t=" + reloj.getValor());
			System.out.println("------------------------------------------------------");

			//Invocar a la rutina de tiempo.
			Evento eventoPorEjecutar = manejoDeTiempo.run(eventos,reloj);

			System.out.println("\t\t-- El SIMULADOR determina que el EVENTO MAS INMINENTE se dará en " + eventoPorEjecutar.getTiempoQueFaltaParaQueOcurra() + " unidades de tiempo.");
			System.out.println("\t\t-- El SIMULADOR actualiza el RELOJ para ejecutar el EVENTO MAS INMINENTE del tipo " + eventoPorEjecutar.getClass().getSimpleName() + ".");

			//Invocar a la rutina de evento.
			eventoPorEjecutar.rutinaDeEvento(modelo,contadores,eventos,libreria);

		} while(!terminoLaSimulacion(reloj,contadores));

		reporte.run(contadores, modelo);

	}

	//MODIFICAR para indicar el Estado del Sistema a Simular
	private static void crearComponentesDependientes() {
		//TODO Aca se crean los componentes propios del modelo a ejecutar.
		modelo = new Desafio();
		contadores = new ContadoresEstadisticosDesafio();
		reporte = new GeneradorDeReportesDesafio();
		libreria = new LibreriaDeRutinasDesafio();
		Evento primerEvento = new EventoArribarACola(((LibreriaDeRutinasDesafio) libreria).tiempoEntreArribosClientes());
		eventos = new ListaDeEventos(primerEvento);
	}

	//MODIFICAR para indicar el estado de Fin de Simulación
	private static boolean terminoLaSimulacion(RelojDeSimulacion reloj, ContadoresEstadisticos contadores) {
		//TODO Aca se debe programar según el fin sea por tiempo o cantidad.

		//Ejemplo por tiempo
		int tiempoDeSimulacion = 480;
		if(reloj.getValor() >= tiempoDeSimulacion) return true;
		return false;

	}


}
