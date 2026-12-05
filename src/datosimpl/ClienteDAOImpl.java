
package datosimpl;

import datos.ClienteDAO;
import datos.Conexion;
import entidad.Cliente;
import java.sql.*;
import java.util.*;

public class ClienteDAOImpl implements ClienteDAO {

	
	
    public List<Cliente> listar() {
	
    			try {
    				Class.forName("com.mysql.jdbc.Driver");
    			}catch(ClassNotFoundException e) {
    				e.printStackTrace();
    			}
    			
    	
        List<Cliente> lista = new ArrayList<>();
        
        String sql = "SELECT * FROM cliente WHERE estado=1";
       
        try (Connection cn = Conexion.conectar();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
        	
            while (rs.next()) {       
                Cliente c = new Cliente();               
                c.setIdCliente(rs.getInt("idCliente")); c.setDni(rs.getInt("dni"));
                c.setNombre(rs.getString("nombre")); c.setApellido(rs.getString("apellido"));
                c.setFechaNacimiento(rs.getDate("fecha_nacimiento"));
                c.setDireccion(rs.getString("direccion")); c.setNacionalidad(rs.getString("nacionalidad"));
                c.setProvincia(rs.getString("provincia")); c.setGenero(rs.getString("genero"));
                c.setEmail(rs.getString("email")); c.setTelefono(rs.getInt("telefono"));
                c.setEstado(rs.getInt("estado")); 
                lista.add(c);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return lista;
    }

    public boolean insertar(Cliente c) {
    			try {
    				Class.forName("com.mysql.jdbc.Driver");
    			}catch(ClassNotFoundException e) {
    				e.printStackTrace();
    			}
    			
    	
        String sql = "INSERT INTO cliente(dni,nombre,apellido,fecha_nacimiento,direccion,nacionalidad,provincia,genero,email,telefono,estado) VALUES(?,?,?,?,?,?,?,?,?,?,1)";
       
        try (Connection cn = Conexion.conectar(); PreparedStatement ps = cn.prepareStatement(sql)) {
    	
            ps.setInt(1,c.getDni()); ps.setString(2,c.getNombre()); ps.setString(3,c.getApellido());
            ps.setDate(4,c.getFechaNacimiento()); ps.setString(5,c.getDireccion());
            ps.setString(6,c.getNacionalidad()); ps.setString(7,c.getProvincia());
            ps.setString(8,c.getGenero()); ps.setString(9,c.getEmail()); ps.setInt(10,c.getTelefono());
           
            return ps.executeUpdate() > 0;
           
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }
	
	
    public boolean modificar(Cliente c) {
		try {
			Class.forName("com.mysql.jdbc.Driver");
		}catch(ClassNotFoundException e) {
			e.printStackTrace();
		}
    	
        String sql = "UPDATE cliente SET dni=?, nombre=?, apellido=?, fecha_nacimiento=?, direccion=?, nacionalidad=?, provincia=?, genero=?, email=?, telefono=? WHERE idCliente=?";
        try (Connection cn = Conexion.conectar(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, c.getDni());
            ps.setString(2, c.getNombre());
            ps.setString(3, c.getApellido());
            if (c.getFechaNacimiento() == null) ps.setNull(4, java.sql.Types.DATE); else ps.setDate(4, c.getFechaNacimiento());
            ps.setString(5, c.getDireccion());
            ps.setString(6, c.getNacionalidad());
            ps.setString(7, c.getProvincia());
            ps.setString(8, c.getGenero());
            ps.setString(9, c.getEmail());
            ps.setInt(10, c.getTelefono());
            ps.setInt(11, c.getIdCliente());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

	public boolean eliminar(int id) {
		try {
			Class.forName("com.mysql.jdbc.Driver");
		}catch(ClassNotFoundException e) {
			e.printStackTrace();
		}
		
        String sql = "UPDATE cliente SET estado=0 WHERE idCliente=?";
        try (Connection cn = Conexion.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
        	
            ps.setInt(1, id);
          
            return ps.executeUpdate() > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
	
	
	
	
	


    public List<Cliente> listarPaginado(String busqueda, int offset, int limite) {
	 /****** negocio > listarPaginado(busqueda, (pagina menos 1) * porPagina, porPagina)
	  * busqueda: Criterio de busqueda que el usuario explica
     *int offser >  (pagina menos 1) * porPagina: el desplazamiento, es decir, cuántos registros hay que saltarse antes de empezar a devolver resultados.
     * porPagina: la cantidad máxima de registros que se quieren recuperar.
     * Calculo de desplazamiento:
     * Página solicitada	Cálculo	             Desplazamiento	Registros que se piden
			1                       	(1 − 1) × 10	                 0	                           Primeros 10
			2	                        (2 − 1) × 10	               10	                          Siguientes 10
			3	                        (3 − 1) × 10	               20	                          Siguientes 10
     * Si se solicitan la página 3 y diez clientes por página, la llamada es equivalente a:
		negocio.listarPaginado(busqueda, 20, 10);
		Esto significa: «Buscá los clientes que coincidan con el filtro, saltate los primeros veinte resultados y devolveme como máximo diez».*/
        List<Cliente> lista = new ArrayList<>();
        /*Instancio un nuevo objeto Lista que contendrá  <Clientes> llamado lista vacio*/
        String sql = "SELECT * FROM cliente WHERE estado=1 AND (CAST(idCliente AS CHAR) LIKE ? OR CAST(dni AS CHAR) LIKE ? OR nombre LIKE ? OR apellido LIKE ? OR email LIKE ?) ORDER BY idCliente LIMIT ?, ?";
        /*Consulta sql contenido en String:
         * es una consulta SQL que permite buscar clientes por distintos campos, mostrar solamente los que están 
         * activos, ordenarlos por ID y devolver únicamente los registros correspondientes a una página.
          
         * SELECT * FROM cliente Significa: obtener todas las columnas de la tabla cliente.
		* WHERE estado=1  Significa: considerar solamente los clientes cuyo estado sea 1, que en este proyecto representa un cliente activo.
		* AND (...) Exige que el cliente esté activo y, además, que coincida con al menos uno de los campos de
		 búsqueda que están dentro de los paréntesis.
		 
		 * AND (
    		CAST(idCliente AS CHAR) LIKE ?
		    OR CAST(dni AS CHAR) LIKE ?
		    OR nombre LIKE ?
		    OR apellido LIKE ?
		    OR email LIKE ?
		)
		Esta es la parte que permite buscar un cliente por diferentes campos.
				? significa que los campos de los registros a seleccionar en la consulta tienen que ser
		= a con el LIKE al parámetro "?". El signo ? es un parámetro que se completará cuando el código Java prepare 
		y ejecute la consulta mediante PreparedStatement. No es un carácter que el usuario tenga que escribir.
				CAST(idCliente AS CHAR) LIKE ? : Normalmente, el ID del cliente es un número. La función CAST(... AS CHAR) convierte 
		temporalmente ese número en texto para poder compararlo con un criterio de búsqueda textual.
		Por ejemplo, si el ID es 125, se compara como el texto "125".
		La instrucción "for (int i = 1; i <= 5; i++) ps.setString(i, filtro);" antes de ejecutar la consulta establece el valor del parámetro
		en la variable String filtro. Esto evita tener que hacer el siguiente código:
		ps.setString(1, filtro); // ID
		ps.setString(2, filtro); // DNI
		ps.setString(3, filtro); // Nombre
		ps.setString(4, filtro); // Apellido
		ps.setString(5, filtro); // Email
				La misma idea se aplica al DNI porque al usar LIKE este compara entre cadena de caracteres, no numeros.
		 
		 * ORDER BY idCliente  Ordena los resultados por el identificador del cliente, de menor a mayor de forma predeterminada
		 * LIMIT ?, ? Limita la cantidad de filas devueltas y permite seleccionar el tramo de registros correspondiente a la página solicitada.*/
        
        String filtro = "%" + (busqueda == null ? "" : busqueda.trim()) + "%";
        /*String filtro de busqueda = a 
         "%" comodín, significa que el criterio de busqueda puede empezar el String con cualquier cosa antes
         + busqueda == null ? "" : busqueda: si no hay búsqueda, utiliza una cadena vacía "".
		caso contrario   .trim(): quita los espacios al principio y al final.
		"%" + ... + "%": agrega comodines antes y después del texto.indicando que el criterio de busqueda puede contener 
		cualquier cosa despues hasta terminar el String de busqueda */
        
        try (Connection cn = Conexion.conectar(); PreparedStatement ps = cn.prepareStatement(sql)) {
    	/*Variable de tipo Connection "cn" = llama al método conectar() de la clase Conexion dentro del paquete datos o DAO
    	 * variable de tipo PreparacionDeConsulta ps = Coneccion.PreparedStatement( parámetro: consulta String sql) */
            for (int i = 1; i <= 5; i++) ps.setString(i, filtro);
            /*Le establezco el valor de los primeros 5 parámetros ? a través de  String filtro 
            * O sea ese "filtro" se suplantará en todos los parámetros ? de String sql*/
            ps.setInt(6, Math.max(0, offset));
            ps.setInt(7, Math.max(1, limite));
            /*Le establezco el valor de los últimos 2 parámetros ? del String sql a través del método setInt de la clase preparedStatement
            		Math.max() devuelve el mayor de los dos números que recibe.
            compara el número 0 con el valor de offset y devuelve el mayor.
            Ejemplos de Math.max(0, offset)
			Si offset vale -5       Devuelve 0
			Si offset vale10       Devuelve 10
			¿Por qué se hace esto? Porque un desplazamiento negativo no tiene sentido para la paginación. 
			Con Math.max(0, offset), si por algún error llega un valor negativo, se utiliza 0.*/
            try (ResultSet rs = ps.executeQuery()) {
             /*Intento ( Declaro una variable ResultadoDeConsulta "rs" que le asignaré =
              * la ejecución de la consulta ) */
                while (rs.next()) {
                /* Mientras ResultSet pueda apuntar a un siguiente registro */
                    Cliente c = new Cliente();
                    c.setIdCliente(rs.getInt("idCliente")); c.setDni(rs.getInt("dni"));
                    c.setNombre(rs.getString("nombre")); c.setApellido(rs.getString("apellido"));
                    c.setFechaNacimiento(rs.getDate("fecha_nacimiento"));
                    c.setDireccion(rs.getString("direccion")); c.setNacionalidad(rs.getString("nacionalidad"));
                    c.setProvincia(rs.getString("provincia")); c.setGenero(rs.getString("genero"));
                    c.setEmail(rs.getString("email")); c.setTelefono(rs.getInt("telefono"));
                    c.setEstado(rs.getInt("estado")); 
                    lista.add(c);
                    /*Instancio una nuevo objeto de clase Cliente y le voy cargando en sus atributos
                    los atributos  del registro que está siendo leido actualmente por el While() mediante las funciones
                    rs.getInt(), getString() y getDate()
                    y luego ese Cliente nuevo lo agrego a la lista*/
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return lista; /*Luego de expecificar las exepciones retorno la lista creada con un While()*/
    }

    public int contar(String busqueda) {
	/*El método contar(busqueda) devuelve el número total de clientes que coinciden con el criterio de búsqueda.
    En el Servlet: Entero totalRegistros= a lo que retorne el metodo de la capa de negocio contar( pasandole "el criterio de búsqueda") */
        String sql = "SELECT COUNT(*) FROM cliente WHERE estado=1 AND (CAST(idCliente AS CHAR) LIKE ? OR CAST(dni AS CHAR) LIKE ? OR nombre LIKE ? OR apellido LIKE ? OR email LIKE ?)";
        /*Consulta sql contenido en String:
          
         * SELECT  COUNT(*) FROM cliente Significa: Contar todos los registros de la tabla cliente.
		* WHERE estado=1  Significa: considerar solamente los clientes cuyo estado sea 1, que en este proyecto representa un cliente activo.
		* AND (...) Exige que el cliente esté activo y, además, que coincida con al menos uno de los campos de
		 búsqueda que están dentro de los paréntesis.
		 
		 * AND (
    		CAST(idCliente AS CHAR) LIKE ?
		    OR CAST(dni AS CHAR) LIKE ?
		    OR nombre LIKE ?
		    OR apellido LIKE ?
		    OR email LIKE ?
		)
		Esta es la parte que permite buscar un cliente por diferentes campos.
				? significa que los campos de los registros a seleccionar en la consulta tienen que ser
		= a con el LIKE al parámetro "?". El signo ? es un parámetro que se completará cuando el código Java prepare 
		y ejecute la consulta mediante PreparedStatement. No es un carácter que el usuario tenga que escribir.
				CAST(idCliente AS CHAR) LIKE ? : Normalmente, el ID del cliente es un número. La función CAST(... AS CHAR) convierte 
		temporalmente ese número en texto para poder compararlo con un criterio de búsqueda textual.
		Por ejemplo, si el ID es 125, se compara como el texto "125".
		La instrucción "for (int i = 1; i <= 5; i++) ps.setString(i, filtro);" antes de ejecutar la consulta establece el valor del parámetro
		en la variable String filtro. Esto evita tener que hacer el siguiente código:
		ps.setString(1, filtro); // ID
		ps.setString(2, filtro); // DNI
		ps.setString(3, filtro); // Nombre
		ps.setString(4, filtro); // Apellido
		ps.setString(5, filtro); // Email
				La misma idea se aplica al DNI porque al usar LIKE este compara entre cadena de caracteres, no numeros.  */
        
        String filtro = "%" + (busqueda == null ? "" : busqueda.trim()) + "%";
        /*String filtro de busqueda = a 
        "%" comodín, significa que el criterio de busqueda puede empezar el String con cualquier cosa antes
        + busqueda == null ? "" : busqueda: si no hay búsqueda, utiliza una cadena vacía "".
		caso contrario   .trim(): quita los espacios al principio y al final.
		"%" + ... + "%": agrega comodines antes y después del texto.indicando que el criterio de busqueda puede contener 
		cualquier cosa despues hasta terminar el String de busqueda */
        try (Connection cn = Conexion.conectar(); PreparedStatement ps = cn.prepareStatement(sql)) {
    	/*Variable de tipo Connection "cn" = llama al método conectar() de la clase Conexion dentro del paquete datos o DAO
    	 * variable de tipo PreparacionDeConsulta ps = Coneccion.PreparedStatement( parámetro: consulta String sql) */
            for (int i = 1; i <= 5; i++) ps.setString(i, filtro);
            /*Le establezco el valor de los 5 parámetros ? de la consulta String sql a través de  String filtro 
             * O sea ese "filtro" se suplantará en todos los parámetros ? de String sql*/
            try (ResultSet rs = ps.executeQuery()) { 
            	if (rs.next()) 
            		return rs.getInt(1); 
            }
            /*Intento ( Declaro una variable ResultadoDeConsulta "rs" que le asignaré = la ejecución de la consulta ) 
            {SI ResultadoDeLaConsulta puede apuntar a un siguiente registro     
            	obtenngo sólo el número y lo devolverlo }
            	Lee el valor de una columna del resultado y lo convierte a un número entero (int).
            	RECORDAR: SELECT COUNT(*) Es una consulta de agrupación por lo que devolverá 1 solo resultado, un número*/
        } catch (SQLException e) { e.printStackTrace(); }
        return 0; /*Caso contrario si nada coincide con el criterio de busqueda o hay algun error retorna 0*/
    }
}
