package datos;
import java.util.List;
import entidad.DetalleFactura;
public interface DetalleFacturaDAO {
    List<DetalleFactura> listarPorFactura(int idFactura);
    /*Lista de <objetos DetalleFactura> de la Factura cuyo idFactura se recibe como parámetro en este método*/
    boolean insertar(DetalleFactura d);
    boolean modificar(DetalleFactura d);
    boolean eliminar(int idDetalleFactura);
}
