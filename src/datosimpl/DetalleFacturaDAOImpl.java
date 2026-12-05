package datosimpl;
import datos.DetalleFacturaDAO;
import datos.Conexion;
import entidad.DetalleFactura;
import java.sql.*;
import java.util.*;
public class DetalleFacturaDAOImpl implements DetalleFacturaDAO {
    public List<DetalleFactura> listarPorFactura(int idFactura) {
    
        try { Class.forName("com.mysql.jdbc.Driver"); } catch(ClassNotFoundException e) { e.printStackTrace(); }
        List<DetalleFactura> lista = new ArrayList<>();
       
        String sql = "SELECT d.*, a.nombre AS nombreArticulo FROM detallefactura d JOIN articulos a ON d.idArticulo=a.idArticulo WHERE d.idFactura=?";
       
        try(Connection cn=Conexion.conectar(); PreparedStatement ps=cn.prepareStatement(sql)) {
    	
            ps.setInt(1,idFactura); 
            
            try(ResultSet rs=ps.executeQuery()) { 
           
            	while(rs.next()) {
            	
	                DetalleFactura d=new DetalleFactura(); 
	                d.setIdDetalleFactura(rs.getInt("idDetalleFactura")); 
	                d.setIdFactura(rs.getInt("idFactura"));
	                d.setIdArticulo(rs.getInt("idArticulo")); 
	                d.setCantidad(rs.getInt("cantidad")); 
	                d.setSubtotal(rs.getInt("subtotal"));
	                d.setNombreArticulo(rs.getString("nombreArticulo")); 
	                lista.add(d);
	                
            	}
            }
        } catch(SQLException e){e.printStackTrace();} return lista;
    }
    
    
    public boolean insertar(DetalleFactura d) {
        try { Class.forName("com.mysql.jdbc.Driver"); } catch(ClassNotFoundException e) { e.printStackTrace(); }
        String sql="INSERT INTO detallefactura(idFactura,idArticulo,cantidad,subtotal) VALUES(?,?,?,?)";
        try(Connection cn=Conexion.conectar(); PreparedStatement ps=cn.prepareStatement(sql)){
            ps.setInt(1,d.getIdFactura()); ps.setInt(2,d.getIdArticulo()); ps.setInt(3,d.getCantidad()); ps.setInt(4,d.getSubtotal()); return ps.executeUpdate()>0;
        }catch(SQLException e){e.printStackTrace();return false;}
    }
    public boolean modificar(DetalleFactura d) {
        try { Class.forName("com.mysql.jdbc.Driver"); } catch(ClassNotFoundException e) { e.printStackTrace(); }
        String sql="UPDATE detallefactura SET idArticulo=?,cantidad=?,subtotal=? WHERE idDetalleFactura=? AND idFactura=?";
        try(Connection cn=Conexion.conectar(); PreparedStatement ps=cn.prepareStatement(sql)){
            ps.setInt(1,d.getIdArticulo()); ps.setInt(2,d.getCantidad()); ps.setInt(3,d.getSubtotal()); ps.setInt(4,d.getIdDetalleFactura()); ps.setInt(5,d.getIdFactura()); return ps.executeUpdate()>0;
        }catch(SQLException e){e.printStackTrace();return false;}
    }
    public boolean eliminar(int id) {
        try { Class.forName("com.mysql.jdbc.Driver"); } catch(ClassNotFoundException e) { e.printStackTrace(); }
        try(Connection cn=Conexion.conectar(); PreparedStatement ps=cn.prepareStatement("DELETE FROM detallefactura WHERE idDetalleFactura=?")){
            ps.setInt(1,id); return ps.executeUpdate()>0;
        }catch(SQLException e){e.printStackTrace();return false;}
    }
}
