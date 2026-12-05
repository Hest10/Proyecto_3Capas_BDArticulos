
package entidad;

import java.sql.Date;

public class Factura {
    private int idFactura, idCliente, total, estado;
    private Date fecha;

    public Factura() {}

    public int getIdFactura() { return idFactura; }
    public void setIdFactura(int v) { idFactura = v; }
    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int v) { idCliente = v; }
    public Date getFecha() { return fecha; }
    public void setFecha(Date v) { fecha = v; }
    public int getTotal() { return total; }
    public void setTotal(int v) { total = v; }
    public int getEstado() { return estado; }
    public void setEstado(int v) { estado = v; }
}
