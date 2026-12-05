
package necocioImpl;

import datos.ArticuloDAO;
import datosimpl.ArticuloDAOImpl;
import entidad.Articulo;
import negocio.ArticuloNegocio;
import java.util.List;

public class ArticuloNegocioImpl implements ArticuloNegocio {
	private ArticuloDAO dao = new ArticuloDAOImpl(); 
    public List<Articulo> listar() { return dao.listar(); }


    private boolean articuloValido(Articulo a, boolean requiereId) {
        return a != null
            && (!requiereId || a.getIdArticulo() > 0)
            && a.getNombre() != null
            && !a.getNombre().trim().isEmpty()
            && a.getNombre().trim().length() <= 45
            && !Double.isNaN(a.getPrecio())
            && !Double.isInfinite(a.getPrecio())
            && a.getPrecio() >= 0
            && a.getIdCategoria() > 0;
    }
    
   
    public boolean insertar(Articulo a) {
    	return articuloValido(a, false) && dao.insertar(a);
        
    }
    
    
    public boolean modificar(Articulo a) {
    	return articuloValido(a, true) && dao.modificar(a);
    }

    
   
    public boolean eliminar(int id) {
        return id > 0 && dao.eliminar(id);
    }
    
    
    public double precioPorId(int idArticulo) {
        if (idArticulo <= 0) return -1;
        double precio = dao.precioPorId(idArticulo);
        return Double.isNaN(precio) || Double.isInfinite(precio) || precio < 0 ? -1 : precio;
    }
}
