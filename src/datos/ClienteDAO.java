
package datos;

import java.util.List;


import entidad.Cliente;

public interface ClienteDAO {
    List<Cliente> listar();
    List<Cliente> listarPaginado(String busqueda, int offset, int limite);
    int contar(String busqueda);
    boolean insertar(Cliente c);
    boolean modificar(Cliente c);
    boolean eliminar(int id);
}
