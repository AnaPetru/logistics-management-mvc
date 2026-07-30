package edu.usal.servlet;

import edu.usal.dominio.Camion;
import edu.usal.dominio.Chofer;
import edu.usal.dominio.ChoferCamion;
import edu.usal.servicio.ChoferService;
import edu.usal.servicio.CamionService;
import edu.usal.servicio.ChoferCamionService;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/AdminChoferCamionServlet")
public class AdminChoferCamionServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");

        try {
            ChoferService choferService = new ChoferService();

            // la accion por defecto /AdminChoferCamionServlet es listado
            if ("listado".equals(action) || action == null) {
                //mostrar listado inicial de todos los Choferes disponibles para gestionar
                List<Chofer> choferes = choferService.obtenerTodos();
                request.setAttribute("choferes", choferes);
                //manda el listado al listado_autorizaciones.jsp
                request.getRequestDispatcher("/admin/listado_autorizaciones.jsp").forward(request, response);

            } else if ("verAutorizaciones".equals(action)) {
                // muestra la gestion de un Chofer
                int choferId = Integer.parseInt(request.getParameter("choferId"));
                ChoferCamionService ccService = new ChoferCamionService();
                CamionService camionService = new CamionService();

                Chofer chofer = choferService.buscarPorId(choferId);

                // camiones que este chofer YA puede manejar (devuelve ChoferCamion)
                List<ChoferCamion> relaciones = ccService.obtenerRelacionesPorChofer(choferId);

                // TODOS los camiones para el dropdown de 'agregar'
                List<Camion> todosLosCamiones = camionService.obtenerTodos();

                //carga en el request
                request.setAttribute("chofer", chofer);
                request.setAttribute("relacionesExistentes", relaciones);
                request.setAttribute("todosLosCamiones", todosLosCamiones);
                //despacha al gestionar_autorizaciones.jsp
                request.getRequestDispatcher("/admin/gestionar_autorizaciones.jsp").forward(request, response);

            } else if ("revocar".equals(action)) {
                // revocar autorizacion
                int choferId = Integer.parseInt(request.getParameter("choferId"));
                int camionId = Integer.parseInt(request.getParameter("camionId"));

                ChoferCamionService ccService = new ChoferCamionService();

                // objetos solo con IDs para la transacción
                Chofer chofer = new Chofer(); chofer.setId(choferId);
                Camion camion = new Camion(); camion.setId(camionId);
                ChoferCamion relacion = new ChoferCamion(0, chofer, camion);
                //para mensajes de error o exito
                if (ccService.eliminar(relacion)) {
                    request.getSession().setAttribute("success", "Autorización revocada con éxito.");
                } else {
                    request.getSession().setAttribute("error", "Fallo al revocar la autorización.");
                }

                // Redirigir de vuelta a la vista de gestion del chofer
                response.sendRedirect(request.getContextPath() + "/AdminChoferCamionServlet?action=verAutorizaciones&choferId=" + choferId);

            } else {
                response.sendRedirect(request.getContextPath() + "/admin/menu_admin.jsp");
            }

        } catch (Exception e) {
            e.printStackTrace();
            // redireccion para evitar el bucle
            request.getSession().setAttribute("error", "Error al gestionar autorizaciones: " + e.getMessage());
            response.sendRedirect(request.getContextPath() + "/admin/menu_admin.jsp");
        }
    }
    //envia el form para agregar una autorizacion
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("autorizar".equals(action)) {
            try {
                int choferId = Integer.parseInt(request.getParameter("choferId"));
                int camionId = Integer.parseInt(request.getParameter("camionId"));

                ChoferCamionService ccService = new ChoferCamionService();

                Chofer chofer = new Chofer(); chofer.setId(choferId);
                Camion camion = new Camion(); camion.setId(camionId);
                ChoferCamion relacion = new ChoferCamion(0, chofer, camion);
                //para mensaje de error o exito
                if (ccService.agregar(relacion)) {
                    request.getSession().setAttribute("success", "Autorización agregada con éxito.");
                } else {
                    request.getSession().setAttribute("error", "Esa autorización ya existe o falló la inserción.");
                }

                response.sendRedirect(request.getContextPath() + "/AdminChoferCamionServlet?action=verAutorizaciones&choferId=" + choferId);

            } catch (Exception e) {
                e.printStackTrace();
                request.getSession().setAttribute("error", "Error transaccional en autorización: " + e.getMessage());
                response.sendRedirect(request.getContextPath() + "/admin/menu_admin.jsp");
            }
        }
    }
}