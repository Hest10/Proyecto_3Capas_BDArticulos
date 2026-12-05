
package datosimpl;

import datos.ArticuloDAO;
import datos.Conexion; 
import entidad.Articulo;
import entidad.DetalleFactura;
import negocio.ArticuloNegocio;

import java.sql.*;
import java.util.*;


public class ArticuloDAOImpl implements ArticuloDAO {
	
    public List<Articulo> listar() {
    	
    			try {
    				Class.forName("com.mysql.jdbc.Driver");
    			}catch(ClassNotFoundException e) {
    				e.printStackTrace();
    			}
    			
        List<Articulo> lista = new ArrayList<>();
       
        String sql = "SELECT * FROM articulos WHERE estado=1";
       
        try (Connection cn = Conexion.conectar();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
        	
            while (rs.next())
            	
                lista.add(new Articulo(rs.getInt("idArticulo"), rs.getString("nombre"),
                    rs.getDouble("precio"), rs.getInt("idCategoria"), rs.getInt("estado")));
            
        } catch (SQLException e) { e.printStackTrace(); }
        
        return lista;
       
    }

    public boolean insertar(Articulo a) {
    			try {
    				Class.forName("com.mysql.jdbc.Driver");
    			}catch(ClassNotFoundException e) {
    				e.printStackTrace();
    			}
        String sql = "INSERT INTO articulos(nombre,precio,idCategoria,estado) VALUES(?,?,?,1)";
       
        try (Connection cn = Conexion.conectar(); PreparedStatement ps = cn.prepareStatement(sql)) {
        	
            ps.setString(1, a.getNombre()); ps.setDouble(2, a.getPrecio()); ps.setInt(3, a.getIdCategoria());
            
            return ps.executeUpdate() > 0;
           
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }
    
    
    public boolean modificar(Articulo a) {
		try {
			Class.forName("com.mysql.jdbc.Driver");
		}catch(ClassNotFoundException e) {
			e.printStackTrace();
		}
		
        String sql = "UPDATE articulos SET nombre=?, precio=?, idCategoria=? WHERE idArticulo=?";
        try (Connection cn = Conexion.conectar(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, a.getNombre());
            ps.setDouble(2, a.getPrecio());
            ps.setInt(3, a.getIdCategoria());
            ps.setInt(4, a.getIdArticulo());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public boolean eliminar(int id) {
    	
		try {
			Class.forName("com.mysql.jdbc.Driver");
		}catch(ClassNotFoundException e) {
			e.printStackTrace();
		}
    	
		
		String sql = "UPDATE articulos SET estado=0 WHERE idArticulo=?";
		
        try (Connection cn = Conexion.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
        	
            ps.setInt(1, id);
           
            return ps.executeUpdate() > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    



    /*Solamente DetalleFacturaNegocioImpl.java llama a éste método
     * Consulta el precio de un artículo por su identificador y poder calcular el subtotal de DetalleDeFactura. 
     * La llamada está diseñada para hacerse dentro de la capa de negocio.
     * Y para obtener el precio de un artículo al registrar un detalle de factura, la cadena prevista es:
     ******** En DetalleFacturaNegocioImpl.java a traves de (public boolean insertar/modificar(DetalleFactura detalle)) 
     *hay dos lineas que llaman a éste metodo: double precio = articulos.precioPorId(detalle.getIdArticulo()) 
     *Entonces: DetalleFacturaNegocioImpl.java  a través de su atributo Interface ArticuloNegocio llamado "articulos" 
     *llama al método clase ArticuloNegocioImpl "precioPorId(int idArticulo) " 
     *que a su ves este método, por medio de su atributo de Interface ArticuloDAO "dao"  
     *llama a "precioPorId(int idArticulo) " de la clase ArticuloDAOImpl.java que a su ves este se conecta con la base de datos */
    public double precioPorId(int idArticulo) {
        String sql = "SELECT precio FROM articulos WHERE idArticulo=? AND estado=1";
        try (Connection cn = Conexion.conectar(); PreparedStatement ps = cn.prepareStatement(sql)) {
        /*Variable de tipo Connection "cn" = llama al método conectar() de la clase Conexion dentro del paquete datos o DAO
         * variable de tipo PreparacionDeConsulta ps (que admite parametros) = Coneccion.PreparedStatement( parámetro: consulta String sql) */
            ps.setInt(1, idArticulo);
            /*En el PreparedStatement. Le expecifico que el parametro con Subindice 1 = a el entero "idArticulo" que se recibe como parametro */
            try (ResultSet rs = ps.executeQuery()) {
            /*Intento ejecutar la consulta. Variable de tipo ResultadoDeConsulta "rs" = a lo que retorne el método ejecutarConsulta() de PreparedStatement*/
                if (rs.next()) return rs.getDouble("precio");
                /* SI(El resultado de consulta. puede apuntar al siguiente registro/ tiene resultado) retorno a la capa de negocio el precio en tipo Double
                Vuelta: Clase ArticuloDAOImpl.java -->a Interface ArticuloDAO --> a Clase ArticuloNegocioImpl --> a Interface ArticuloNegocio --> a DetalleFacturaNegocioImpl.java */
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
        /*retorno -1 si no se pudo encontrar el precio del articulo*/
    }

}
