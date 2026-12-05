
package negocio;
import java.util.List;
import entidad.Factura;
import entidad.DetalleFactura;


public interface FacturaNegocio {
    List<Factura> listar();
    boolean insertar(Factura f);
    boolean modificar(Factura f);
	boolean eliminar(int id);
    int siguienteId();
    boolean insertarConDetalles(Factura factura, List<DetalleFactura> detalles);
    boolean actualizarTotal(int idFactura);
}
