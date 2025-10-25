package desafio.componentesPropios;

import des.ContadoresEstadisticos;
import des.EstadoDelSistema;
import des.GeneradorDeReportes;
import desafio.estadoDelSistema.Desafio;
import desafio.estadoDelSistema.Empleada;

import java.util.concurrent.atomic.AtomicInteger;

public class GeneradorDeReportesDesafio extends GeneradorDeReportes {

    @Override
    public void run(ContadoresEstadisticos contadores, EstadoDelSistema modelo) {

        Desafio modeloDesafio = (Desafio) modelo;

        System.out.println("----- REPORTE FINAL -----");

        // Si querés mostrar datos específicos de tu simulación:
        // Casteás a tu clase concreta de contadores:
        if (contadores instanceof ContadoresEstadisticosDesafio) {
            ContadoresEstadisticosDesafio ce = (ContadoresEstadisticosDesafio) contadores;


            System.out.println("Beneficios Obtenidos: $ "
                    + ce.beneficiosObtenidos());
            System.out.println("Longitud promedio de Clientes en cola: "
                    + ce.longitudPromedioClientesEnCola());
            System.out.println("Tiempo Promedio de los clientes en el kiosco: " + ce.tiempoPromedioClientesEnKiosco());

            System.out.println("Cantidad de clientes procesados: " + ce.cantClientesProcesados);

            AtomicInteger contador = new AtomicInteger(1);

            modeloDesafio.empleadasDeTurno.forEach(e -> {
                System.out.println("Tasa de atención de la empleada " + contador.get() + ": "
                        + ce.tasaAtencionDeClientesPorHoraEmpleada(e) + " Clientes/Hora");
                System.out.println("Porcentaje de tiempo libre de la empleada " + contador.getAndIncrement() + ": "
                        + ce.porcentajeDeTiempoLibreEmpleada(e) + " %");
                System.out.println(); // línea en blanco para separar visualmente
            });




        }

        System.out.println("--------------------------");
    }
}
