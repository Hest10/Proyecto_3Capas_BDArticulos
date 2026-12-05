
package datos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

//Acceso a base de datos Clase publica Conexion
public class Conexion {
	//Host en donde se encuentra la base de datos, en que puerto, ruta donde se encuentra
    private static final String URL = "jdbc:mysql://localhost:3306/bdarticulos";
    //Usuario
    private static final String USER = "root";
    //Contraseña
    private static final String PASS = "root";

    public static Connection conectar() throws SQLException {
    	//retornará la conección a la base de datos
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
