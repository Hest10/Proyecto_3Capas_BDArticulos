
package datosimpl;

import datos.FacturaDAO;
import datos.Conexion;
import entidad.Factura;
import entidad.DetalleFactura;
import java.sql.*;
import java.util.*;

public class FacturaDAOImpl implements FacturaDAO {
    public List<Factura> listar() {
    			try {
    				Class.forName("com.mysql.jdbc.Driver");
    			}catch(ClassNotFoundException e) {
    				e.printStackTrace();
    			}
    			
    	
        List<Factura> lista = new ArrayList<>();
        String sql = "SELECT * FROM facturas WHERE estado=1";
        try (Connection cn = Conexion.conectar();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Factura f = new Factura();
                f.setIdFactura(rs.getInt("idFactura")); f.setIdCliente(rs.getInt("idCliente"));
                f.setFecha(rs.getDate("fecha")); f.setTotal(rs.getInt("total"));
                f.setEstado(rs.getInt("estado")); lista.add(f);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return lista;
    }

    public boolean insertar(Factura f) {
    			try {
    				Class.forName("com.mysql.jdbc.Driver");
    			}catch(ClassNotFoundException e) {
    				e.printStackTrace();
    			}
    			
    	
        String sql = "INSERT INTO facturas(idCliente,fecha,total,estado) VALUES(?,?,?,1)";
        try (Connection cn = Conexion.conectar(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1,f.getIdCliente()); ps.setDate(2,f.getFecha()); ps.setInt(3,f.getTotal());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }
	
	
    public boolean modificar(Factura f) {
		try {
			Class.forName("com.mysql.jdbc.Driver");
		}catch(ClassNotFoundException e) {
			e.printStackTrace();
		}
		
        String sql = "UPDATE facturas SET idCliente=?, fecha=?, total=? WHERE idFactura=?";
        try (Connection cn = Conexion.conectar(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, f.getIdCliente());
            if (f.getFecha() == null) ps.setNull(2, java.sql.Types.DATE); else ps.setDate(2, f.getFecha());
            ps.setInt(3, f.getTotal());
            ps.setInt(4, f.getIdFactura());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

	public boolean eliminar(int id) {
		try {
			Class.forName("com.mysql.jdbc.Driver");
		}catch(ClassNotFoundException e) {
			e.printStackTrace();
		}
		
        String sql = "UPDATE facturas SET estado=0 WHERE idFactura=?";
        try (Connection cn = Conexion.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
	
	
	

    public int siguienteId() {
        String sql = "SELECT COALESCE(MAX(idFactura),0)+1 AS siguiente FROM facturas";
        try (Connection cn = Conexion.conectar();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
        	
            return rs.next() ? rs.getInt("siguiente") : 1;
            
        } catch (SQLException e) {
            e.printStackTrace();
           
            return 1;
        }
    }

    
    public boolean insertarConDetalles(Factura factura, List<DetalleFactura> detalles) {
   
        String sqlFactura = "INSERT INTO facturas(idCliente,fecha,total,estado) VALUES(?,?,?,1)";
        String sqlPrecio = "SELECT precio FROM articulos WHERE idArticulo=? AND estado=1";
        String sqlDetalle = "INSERT INTO detallefactura(idFactura,idArticulo,cantidad,subtotal) VALUES(?,?,?,?)";
        
        try (Connection cn = Conexion.conectar()) {
        
            cn.setAutoCommit(false);
           
            try {
            
	                int total = 0;
	               
	                try (PreparedStatement psPrecio = cn.prepareStatement(sqlPrecio)) {
	               
		                    for (DetalleFactura d : detalles) {
		                   
		                        if (d.getIdArticulo() <= 0 || d.getCantidad() <= 0) {
		                            throw new SQLException("ArtÃ­culo o cantidad invÃ¡lidos");
		                        }
		                        
		                        psPrecio.setInt(1, d.getIdArticulo());
		                        
		                        try (ResultSet rs = psPrecio.executeQuery()) {
		                        
		                            if (!rs.next()) 		                           
		                            	throw new SQLException("ArtÃ­culo inexistente");
		                            	
		                            double precioDecimal = rs.getDouble("precio");
		                            
                            if (Double.isNaN(precioDecimal) || Double.isInfinite(precioDecimal)
                                    || precioDecimal < 0 || precioDecimal > Integer.MAX_VALUE) {
                                throw new SQLException("Precio de artículo inválido");
                            }
                            long subtotalCalculado = Math.round(precioDecimal * (double) d.getCantidad());
                            
                            if (subtotalCalculado < 0 || subtotalCalculado > Integer.MAX_VALUE
                                    || (long) total + subtotalCalculado > Integer.MAX_VALUE) {
                                throw new SQLException("El importe de la factura excede el máximo permitido");
                            }
                           
                            int precio = (int) Math.round(precioDecimal);
		                          
		                            d.setSubtotal(precio * d.getCantidad());
		                           
		                            total += d.getSubtotal();
		                           
		                        }
	                    }
                }
                factura.setTotal(total);
                 
                
                try (PreparedStatement ps = cn.prepareStatement(sqlFactura, Statement.RETURN_GENERATED_KEYS)) {
                
                    ps.setInt(1, factura.getIdCliente());
                    ps.setDate(2, factura.getFecha());
                    ps.setInt(3, factura.getTotal());
                   
                    if (ps.executeUpdate() == 0) throw new SQLException("No se insertÃ³ la factura");
                    
                    try (ResultSet keys = ps.getGeneratedKeys()) {
                    	
                        if (!keys.next()) throw new SQLException("No se generÃ³ el ID de factura");
                        
                        factura.setIdFactura(keys.getInt(1));
                       
                    }
                }
                try (PreparedStatement ps = cn.prepareStatement(sqlDetalle)) {
                  
                	for (DetalleFactura d : detalles) {
                        ps.setInt(1, factura.getIdFactura());
                        ps.setInt(2, d.getIdArticulo());
                        ps.setInt(3, d.getCantidad());
                        ps.setInt(4, d.getSubtotal());
                        ps.addBatch();
                    }
                	
                    ps.executeBatch();
                   
                }
                cn.commit();
                return true;
               
            } catch (Exception e) {
                cn.rollback();
                e.printStackTrace();
                return false;
                
            } finally {
                cn.setAutoCommit(true);
               
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
           
        }
    }

    // Recalcula el total de una factura a partir de sus detalles guardados.
    public boolean actualizarTotal(int idFactura) {
        String sql = "UPDATE facturas SET total=(SELECT COALESCE(SUM(subtotal),0) FROM detallefactura WHERE idFactura=?) WHERE idFactura=?";
        try (Connection cn = Conexion.conectar(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, idFactura);
            ps.setInt(2, idFactura);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    } 
}
