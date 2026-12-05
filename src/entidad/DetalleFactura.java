package entidad;
public class DetalleFactura {
    private int idDetalleFactura, idFactura, idArticulo, cantidad, subtotal, estado;
    private String nombreArticulo;
    public int getIdDetalleFactura(){return idDetalleFactura;} public void setIdDetalleFactura(int v){idDetalleFactura=v;}
    public int getIdFactura(){return idFactura;} public void setIdFactura(int v){idFactura=v;}
    public int getIdArticulo(){return idArticulo;} public void setIdArticulo(int v){idArticulo=v;}
    public int getCantidad(){return cantidad;} public void setCantidad(int v){cantidad=v;}
    public int getSubtotal(){return subtotal;} public void setSubtotal(int v){subtotal=v;}
    public int getEstado(){return estado;} public void setEstado(int v){estado=v;}
    public String getNombreArticulo(){return nombreArticulo;} public void setNombreArticulo(String v){nombreArticulo=v;}
}
