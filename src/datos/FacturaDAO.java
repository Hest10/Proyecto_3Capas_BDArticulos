
package datos;

import java.util.List;


import entidad.Factura;
import entidad.DetalleFactura;

public interface FacturaDAO {
    List<Factura> listar();
    boolean insertar(Factura f);
    boolean modificar(Factura f);
    boolean eliminar(int id);
    int siguienteId();
    /*Devuelve el siguiente ID de factura*/
    boolean insertarConDetalles(Factura factura, List<DetalleFactura> detalles);
    /*Inserta una Factura con todos su Lista de  <DetalleFactura> en una sola transacción*/
    boolean actualizarTotal(int idFactura);
    /*Recalcula el total de una factura a partir de sus detalles guardados*/
}
