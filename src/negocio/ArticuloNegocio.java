
package negocio;
import java.util.List;
import entidad.Articulo;

public interface ArticuloNegocio {
    List<Articulo> listar();
    boolean insertar(Articulo a);
    boolean modificar(Articulo a);
    boolean eliminar(int id);
    
    double precioPorId(int idArticulo); 
}
