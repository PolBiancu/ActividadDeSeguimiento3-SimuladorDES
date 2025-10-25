package desafio.estadoDelSistema;
import desafio.estadoDelSistema.Cliente;
import java.util.LinkedList;
import java.util.Queue;

public class ColaDeClientes{
    private Queue<Cliente> colaDeClientes;



    public ColaDeClientes (){
        colaDeClientes=new LinkedList<Cliente>();
    }

    public Queue<Cliente> getColaDeClientes() {
        return colaDeClientes;
    }

    public void encolarCliente(Cliente clienteParaAgregar){
        colaDeClientes.add(clienteParaAgregar);
    }
    public int getCantClientesEsperando(){
        return colaDeClientes.size();
    }
    public Cliente desencolarCliente() {
        return colaDeClientes.poll();
    }

}
