package Servlets;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.Date;
import java.util.*;
import entidad.*;
import necocioImpl.FacturaNegocioImpl;
import negocio.FacturaNegocio;
import necocioImpl.ClienteNegocioImpl;
import necocioImpl.ArticuloNegocioImpl;
import necocioImpl.DetalleFacturaNegocioImpl;
import negocio.ClienteNegocio;
import negocio.ArticuloNegocio;
import negocio.DetalleFacturaNegocio;

public class ServletFactura extends HttpServlet {
    private final FacturaNegocio negocio = new FacturaNegocioImpl();
    private final ClienteNegocio clientes = new ClienteNegocioImpl();
    private final ArticuloNegocio articulos = new ArticuloNegocioImpl();
    private final DetalleFacturaNegocio detalles = new DetalleFacturaNegocioImpl();
    
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
        String param = req.getParameter("Param");
        
        if ("previoInsert".equals(param)) {
    	
            req.setAttribute("clientes", clientes.listar());
           
            req.setAttribute("articulos", articulos.listar());
            req.setAttribute("siguienteId", negocio.siguienteId());
            req.getRequestDispatcher("FacturaInsertar.jsp").forward(req, resp);
           
        } else {
       
            List<Factura> lista = negocio.listar();
            
            Map<Integer, List<DetalleFactura>> mapa = new HashMap<>();
            
            for (Factura f : lista) {
            
                mapa.put(f.getIdFactura(), detalles.listarPorFactura(f.getIdFactura()));
                
            }
            req.setAttribute("lista", lista);
           
            req.setAttribute("detallesPorFactura", mapa);
            
            req.setAttribute("clientes", clientes.listar());
            req.setAttribute("articulos", articulos.listar());
            req.getRequestDispatcher("FacturaListar.jsp").forward(req, resp);
            
        }
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        
        try {
        	 if (req.getParameter("btnEliminarDetalle") != null) {
           
                int idDetalle = Integer.parseInt(req.getParameter("idDetalleFactura"));                
                int idFactura = Integer.parseInt(req.getParameter("idFactura"));
               
               boolean ok = detalles.eliminar(idDetalle);
              
                if (ok) ok = negocio.actualizarTotal(idFactura);
                
                resp.sendRedirect(req.getContextPath() + "/ServletFacturas?Param=list&operacion=" + (ok ? "ok" : "error"));
               
                return;
            }

            if (req.getParameter("btnModificarDetalle") != null) {
        	 
                int id = Integer.parseInt(req.getParameter("idDetalleFactura"));
                int idFactura = Integer.parseInt(req.getParameter("idFactura"));
                int idArticulo = Integer.parseInt(req.getParameter("idArticulo"));
                int cantidad = Integer.parseInt(req.getParameter("cantidad"));
                DetalleFactura d = new DetalleFactura();
                
                d.setIdDetalleFactura(id);
                d.setIdFactura(idFactura);
                d.setIdArticulo(idArticulo);
                d.setCantidad(cantidad);
                
                boolean ok = detalles.modificar(d);
               
                if (ok) ok = negocio.actualizarTotal(idFactura);
                resp.sendRedirect(req.getContextPath() + "/ServletFacturas?Param=list&operacion=" + (ok ? "ok" : "error"));
                
                return;
            }

            if (req.getParameter("btnAgregarDetalle") != null) {
        	
                int idFactura = Integer.parseInt(req.getParameter("idFactura"));
                int idArticulo = Integer.parseInt(req.getParameter("idArticulo"));
                int cantidad = Integer.parseInt(req.getParameter("cantidad"));
               
                DetalleFactura d = new DetalleFactura();
                
                d.setIdFactura(idFactura);
                d.setIdArticulo(idArticulo);
                d.setCantidad(cantidad);
               
                boolean ok = detalles.insertar(d);
                
                if (ok) ok = negocio.actualizarTotal(idFactura);
                resp.sendRedirect(req.getContextPath() + "/ServletFacturas?Param=list&operacion=" + (ok ? "ok" : "error"));
               
                return;
            }

            String[] ids = req.getParameterValues("idArticulo");
            
            String[] cantidades = req.getParameterValues("cantidad");
            
            if (ids == null || cantidades == null || ids.length == 0 || ids.length != cantidades.length) {
                throw new IllegalArgumentException("Debe indicar al menos un detalle completo.");
            }
            
            int idCliente = Integer.parseInt(req.getParameter("idCliente"));
            Date fecha = Date.valueOf(req.getParameter("fecha"));
            Factura factura = new Factura();
            factura.setIdCliente(idCliente);
            factura.setFecha(fecha);
            List<DetalleFactura> listaDetalles = new ArrayList<>();
            for (int i = 0; i < ids.length; i++) {
            
                DetalleFactura d = new DetalleFactura();
                
                d.setIdArticulo(Integer.parseInt(ids[i]));
                d.setCantidad(Integer.parseInt(cantidades[i]));
                listaDetalles.add(d);
               
            }

            boolean ok = negocio.insertarConDetalles(factura, listaDetalles);
            
            if (!ok) {
                resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "No se pudo generar la factura. Verifique los datos ingresados.");
                return;
            }
            resp.sendRedirect(req.getContextPath() + "/ServletFacturas?Param=list&operacion=ok");
        } catch (IllegalArgumentException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Falta un dato o tiene un formato inválido. Verifique la fecha, el cliente, los artículos y las cantidades.");
        } catch (Exception e) {
            e.printStackTrace();
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "No se pudo procesar la factura.");
        }
    }
}
