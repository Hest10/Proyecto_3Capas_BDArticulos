
package Servlets;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.*;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import entidad.Articulo;
import necocioImpl.ArticuloNegocioImpl;
import negocio.ArticuloNegocio;

public class ServletArticulo extends HttpServlet {
	
    private final ArticuloNegocio negocio = new ArticuloNegocioImpl();
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
    	
        String param = req.getParameter("Param");
       
        if ("previoInsert".equals(param)) {
        	
            req.getRequestDispatcher("ArticuloInsertar.jsp").forward(req, resp);
            
        } else {
            req.setAttribute("lista", negocio.listar());
           
            req.getRequestDispatcher("ArticuloListar.jsp").forward(req, resp);
           
        }
    }

    
    
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
    	
        req.setCharacterEncoding("UTF-8");
        
        try {
        	if (req.getParameter("btnModificar") != null) {
            	
                Articulo a = new Articulo();
                
                a.setIdArticulo(Integer.parseInt(req.getParameter("idArticulo")));
                
                a.setNombre(req.getParameter("nombre"));
                a.setPrecio(Double.parseDouble(req.getParameter("precio")));
                a.setIdCategoria(Integer.parseInt(req.getParameter("idCategoria")));
                boolean ok = negocio.modificar(a);
                
                resp.sendRedirect(req.getContextPath() + "/ServletArticulos?Param=list&modificado=" + ok);
                
                return; 
            }
            if (req.getParameter("btnEliminar") != null) {
            	
                int id = Integer.parseInt(req.getParameter("idArticulo"));
                
                boolean ok = negocio.eliminar(id);
                
                resp.sendRedirect(req.getContextPath() + "/ServletArticulos?Param=list&eliminado=" + ok);
                
                return;
            }
            
            Articulo a = new Articulo();
           a.setNombre(req.getParameter("nombre"));
            
            a.setPrecio(Double.parseDouble(req.getParameter("precio")));
            
            a.setIdCategoria(Integer.parseInt(req.getParameter("idCategoria")));
            negocio.insertar(a);
                        
            resp.sendRedirect(req.getContextPath() + "/ServletArticulos?Param=list");
            
        } catch (NumberFormatException ex) {
        	
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Falta un dato numérico o tiene un formato inválido.");
           
        }
    }

}
