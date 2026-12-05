
package Servlets;

import javax.servlet.ServletException;
import javax.servlet.http.*;

import datos.ClienteDAO;
import datosimpl.ClienteDAOImpl;

import java.io.IOException;
import java.sql.Date;
import entidad.Cliente;
import necocioImpl.ClienteNegocioImpl;
import negocio.ClienteNegocio;

public class ServletCliente extends HttpServlet {

    private final ClienteNegocio negocio = new ClienteNegocioImpl();
  
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
    	
        String param = req.getParameter("Param");
        
        if ("previoInsert".equals(param)) {
        
            req.getRequestDispatcher("ClienteInsertar.jsp").forward(req, resp);
           
        } else {
            
            String busqueda = req.getParameter("busqueda");
            if (busqueda == null) busqueda = "";
            int pagina = 1;
            
            try { pagina = Integer.parseInt(req.getParameter("pagina")); } catch (Exception ex) { pagina = 1; }
           
            if (pagina < 1) pagina = 1;
             int porPagina = 10;
             int totalRegistros = negocio.contar(busqueda);
            int totalPaginas = Math.max(1, (int) Math.ceil(totalRegistros / (double) porPagina));
             if (pagina > totalPaginas) pagina = totalPaginas; 
            req.setAttribute("lista", negocio.listarPaginado(busqueda, (pagina - 1) * porPagina, porPagina));
            
            req.setAttribute("busqueda", busqueda);
            req.setAttribute("pagina", pagina);
            req.setAttribute("totalPaginas", totalPaginas);
            req.setAttribute("totalRegistros", totalRegistros);
                       
            req.getRequestDispatcher("ClienteListar.jsp").forward(req, resp);
        }
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
    	
        req.setCharacterEncoding("UTF-8");
        
        if (req.getParameter("btnModificar") != null) {
       
            try {
            
                Cliente c = new Cliente();
               
                c.setIdCliente(Integer.parseInt(req.getParameter("idCliente")));
               
                c.setDni(Integer.parseInt(req.getParameter("dni")));
                c.setNombre(req.getParameter("nombre"));
                c.setApellido(req.getParameter("apellido"));
                String fecha = req.getParameter("fechaNacimiento");
                
                c.setFechaNacimiento(fecha == null || fecha.trim().isEmpty() ? null : Date.valueOf(fecha));
                
                c.setDireccion(req.getParameter("direccion"));
                c.setNacionalidad(req.getParameter("nacionalidad"));
                c.setProvincia(req.getParameter("provincia"));
                c.setGenero(req.getParameter("genero"));
                c.setEmail(req.getParameter("email"));
                c.setTelefono(Integer.parseInt(req.getParameter("telefono")));
                boolean ok = negocio.modificar(c);
                
                resp.sendRedirect(req.getContextPath() + "/ServletClientes?Param=list&modificado=" + ok);
                
            } catch (IllegalArgumentException ex) {
                resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Datos de cliente invÃ¡lidos.");
            }
            return;
        }
        if (req.getParameter("btnEliminar") != null) {
        	
            int id = Integer.parseInt(req.getParameter("idCliente"));
            
            boolean ok = negocio.eliminar(id);
            
            resp.sendRedirect(req.getContextPath() + "/ServletClientes?Param=list&eliminado=" + ok);
            
            return;
        }

       
        Cliente c = new Cliente();
         c.setDni(Integer.parseInt(req.getParameter("dni")));
       
        c.setNombre(req.getParameter("nombre"));
        c.setApellido(req.getParameter("apellido"));
        String fechaNacimiento = req.getParameter("fechaNacimiento");
        c.setFechaNacimiento(fechaNacimiento == null || fechaNacimiento.trim().isEmpty()
                ? null : Date.valueOf(fechaNacimiento));
        c.setDireccion(req.getParameter("direccion"));
        c.setNacionalidad(req.getParameter("nacionalidad"));
        c.setProvincia(req.getParameter("provincia"));
        c.setGenero(req.getParameter("genero"));
        c.setEmail(req.getParameter("email"));
        c.setTelefono(Integer.parseInt(req.getParameter("telefono")));
        negocio.insertar(c);
       
        resp.sendRedirect(req.getContextPath() + "/ServletClientes?Param=list");
        
    }
}
