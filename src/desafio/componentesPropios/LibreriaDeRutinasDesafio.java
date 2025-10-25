package desafio.componentesPropios;
import des.LibreriaDeRutinas;
import desafio.estadoDelSistema.Producto;
import desafio.estadoDelSistema.Cliente;

public class LibreriaDeRutinasDesafio extends LibreriaDeRutinas {

    private java.util.Random random = new java.util.Random();

    public double   tiempoEntreArribosClientes() {
        double media = 4;
        double u = random.nextDouble();  // número aleatorio uniforme entre 0 y 1
        // fórmula para variable aleatoria exponencial: -media * ln(1 - u)
        return -media * Math.log(1 - u);
    }

    public double tiempoDeProcesamiento(Cliente cliente) {
        double media;
        double porcentajePorCantidad = 0.0;
        double u = random.nextDouble();  // número aleatorio uniforme entre 0 y 1

        if (cliente.getTipoDeProducto() == Producto.BEBIDA_SALUDABLE) {
            media = 2.4;
            switch (cliente.getCantidadDeProductos()) {
                case 1: porcentajePorCantidad = 0.0; break;
                case 2: porcentajePorCantidad = 0.1; break;
                case 3: porcentajePorCantidad = 0.13; break;
            }
        }
        else {
            media = 3.5;
            switch (cliente.getCantidadDeProductos()) {
                case 1: porcentajePorCantidad = 0.0; break;
                case 2: porcentajePorCantidad = 0.12; break;
                case 3: porcentajePorCantidad = 0.15; break;
                case 4: porcentajePorCantidad = 0.2; break;
            }
        }
        return (-media * Math.log(1 - u)) + porcentajePorCantidad*(-media * Math.log(1 - u));
    }


}

