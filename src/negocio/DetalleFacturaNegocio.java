package negocio;

import java.util.List;
import entidad.DetalleFactura;

public interface DetalleFacturaNegocio {
    List<DetalleFactura> listarPorFactura(int idFactura);
    boolean insertar(DetalleFactura detalle);
    boolean modificar(DetalleFactura detalle);
    boolean eliminar(int idDetalleFactura);
}
