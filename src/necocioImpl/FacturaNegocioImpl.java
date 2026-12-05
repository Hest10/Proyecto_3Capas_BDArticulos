
package necocioImpl;

import datos.FacturaDAO;
import datosimpl.FacturaDAOImpl;
import entidad.Factura;
import entidad.DetalleFactura;
import negocio.FacturaNegocio;
import java.util.List;

public class FacturaNegocioImpl implements FacturaNegocio {
    private FacturaDAO dao = new FacturaDAOImpl();

    public List<Factura> listar() { return dao.listar(); }

    public boolean insertar(Factura f) {
    	return f != null && f.getIdCliente() > 0 && f.getFecha() != null
                && f.getTotal() >= 0 && dao.insertar(f);
    }
    public boolean modificar(Factura f) {
        return f != null && f.getIdFactura() > 0 && f.getIdCliente() > 0 && f.getTotal() >= 0 && f.getFecha() != null && dao.modificar(f);
    }

	public boolean eliminar(int id) {
        return id > 0 && dao.eliminar(id);
    }
    public int siguienteId() {
        return dao.siguienteId();
       
    }

    public boolean insertarConDetalles(Factura factura, List<DetalleFactura> detalles) {
        if (factura == null || factura.getIdCliente() <= 0 || factura.getFecha() == null
                || detalles == null || detalles.isEmpty()) return false;
        for (DetalleFactura detalle : detalles) {
            if (detalle == null || detalle.getIdArticulo() <= 0 || detalle.getCantidad() <= 0) return false;
         
            if ((long) detalle.getCantidad() > Integer.MAX_VALUE) return false;
           
        }
        return dao.insertarConDetalles(factura, detalles);
        
    }

    public boolean actualizarTotal(int idFactura) {
        return idFactura > 0 && dao.actualizarTotal(idFactura);
        
    }

}
