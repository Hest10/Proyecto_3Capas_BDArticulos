
package necocioImpl;

import datos.ClienteDAO;
import datosimpl.ClienteDAOImpl;
import entidad.Cliente;
import negocio.ClienteNegocio;
import java.util.List;

public class ClienteNegocioImpl implements ClienteNegocio {
	private ClienteDAO dao = new ClienteDAOImpl();
	
    public List<Cliente> listar() { return dao.listar(); }

    public List<Cliente> listarPaginado(String busqueda, int offset, int limite) {
    	// Los limites de paginacion se validan tambien en el servidor, no solo en la vista.
        if (offset < 0 || limite <= 0) return java.util.Collections.emptyList();
        return dao.listarPaginado(busqueda == null ? "" : busqueda.trim(), offset, Math.min(limite, 100));
                
    }  

    public int contar(String busqueda) { 
    	return dao.contar(busqueda == null ? "" : busqueda.trim());
    }
    
    
    private boolean textoOpcionalValido(String valor) {
        return valor == null || valor.length() <= 45;
    }

    private boolean clienteValido(Cliente c, boolean requiereId) {
    
        if (c == null || (requiereId && c.getIdCliente() <= 0)) return false;
       
        if (c.getDni() <= 0 || c.getTelefono() <= 0) return false;
       
        if (c.getNombre() == null || c.getNombre().trim().isEmpty() || c.getNombre().trim().length() > 45) return false;
       
        if (!textoOpcionalValido(c.getApellido()) || !textoOpcionalValido(c.getDireccion())
                || !textoOpcionalValido(c.getNacionalidad()) || !textoOpcionalValido(c.getProvincia())
                || !textoOpcionalValido(c.getGenero()) || !textoOpcionalValido(c.getEmail())) return false;
       
        String email = c.getEmail();
       
        if (email != null && !email.trim().isEmpty()
                && !email.matches("^[A-Za-z0-9._%+\\-]+@[A-Za-z0-9.\\-]+\\.[A-Za-z]{2,}$")) return false;
        
        return true;
    }
    
    
    public boolean insertar(Cliente c) {
        return clienteValido(c, false) && dao.insertar(c);
    }  
    
    public boolean modificar(Cliente c) {
        return clienteValido(c, true) && dao.modificar(c);
    }

	public boolean eliminar(int id) {
        return id > 0 && dao.eliminar(id);
    }   
    
}
