package necocioImpl;

import datos.DetalleFacturaDAO;
import datosimpl.DetalleFacturaDAOImpl;
import entidad.DetalleFactura;
import negocio.DetalleFacturaNegocio;
import negocio.ArticuloNegocio;
import java.util.List;

public class DetalleFacturaNegocioImpl implements DetalleFacturaNegocio {
    private final DetalleFacturaDAO dao = new DetalleFacturaDAOImpl();
    private final ArticuloNegocio articulos = new ArticuloNegocioImpl();

    public List<DetalleFactura> listarPorFactura(int idFactura) {
        if (idFactura <= 0) return java.util.Collections.emptyList();
        return dao.listarPorFactura(idFactura);
       
    }

    public boolean insertar(DetalleFactura detalle) {
        if (detalle == null || detalle.getIdFactura() <= 0 || detalle.getIdArticulo() <= 0 || detalle.getCantidad() <= 0) return false;
        double precio = articulos.precioPorId(detalle.getIdArticulo());
        
        if (Double.isNaN(precio) || Double.isInfinite(precio) || precio < 0) return false;
        
        double subtotalCalculado = precio * (double) detalle.getCantidad();
        
        if (Double.isNaN(subtotalCalculado) || 
    		Double.isInfinite(subtotalCalculado) || 
    		subtotalCalculado > Integer.MAX_VALUE) 
        			return false;
       
        detalle.setSubtotal((int) Math.round(subtotalCalculado));
        
        return dao.insertar(detalle);
        
    }

    public boolean modificar(DetalleFactura detalle) {
        if (detalle == null || detalle.getIdDetalleFactura() <= 0 || detalle.getIdFactura() <= 0
                || detalle.getIdArticulo() <= 0 || detalle.getCantidad() <= 0) return false;
        double precio = articulos.precioPorId(detalle.getIdArticulo());
        
        if (Double.isNaN(precio) || Double.isInfinite(precio) || precio < 0) return false;
       
        double subtotalCalculado = precio * (double) detalle.getCantidad();
        
        if (Double.isNaN(subtotalCalculado) || Double.isInfinite(subtotalCalculado)
                || subtotalCalculado > Integer.MAX_VALUE) return false;
       
        detalle.setSubtotal((int) Math.round(subtotalCalculado));
        
        return dao.modificar(detalle);
        
    }

    public boolean eliminar(int idDetalleFactura) {
        return idDetalleFactura > 0 && dao.eliminar(idDetalleFactura);
    }
}
