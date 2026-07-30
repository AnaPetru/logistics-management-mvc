package edu.usal.servlet;

import edu.usal.dominio.Camion;
import edu.usal.servicio.CamionService;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/AdminCamionServlet")
public class AdminCamionServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");//lee accion
        CamionService camionService = new CamionService();//servicio

        try {
            //si accion es listado manda el listado a la pagina del listado
            if ("listado".equals(action)) {
                List<Camion> camiones = camionService.obtenerTodos();
                request.setAttribute("camiones", camiones);
                // Usamos la vista unificada
                request.getRequestDispatcher("/admin/listado_camiones.jsp").forward(request, response);
            } else if ("altaForm".equals(action) || "modificarForm".equals(action)) {
                // mismo form para alta y modificacion
                //si es modificar
                if ("modificarForm".equals(action)) {
                    int id = Integer.parseInt(request.getParameter("id"));
                    Camion camion = camionService.buscarPorId(id);
                    request.setAttribute("camion", camion); // Pasa el objeto para llenar el form
                }
                //para las alta y modificacion manda al mismo jsp
                request.getRequestDispatcher("/admin/alta_camion.jsp").forward(request, response);
                //si es eliminar boora el camion de la bd
            } else if ("eliminar".equals(action)) {
                int id = Integer.parseInt(request.getParameter("id"));
                Camion camion = camionService.buscarPorId(id);
                if (camion != null && camionService.eliminar(camion)) {
                    request.getSession().setAttribute("success", "Camión " + camion.getDominio() + " eliminado.");
                } else {
                    request.getSession().setAttribute("error", "Error al eliminar camión.");
                }
                //vuelve al listado
                response.sendRedirect(request.getContextPath() + "/AdminCamionServlet?action=listado");

            } else {//si no es ninguna va al menu admin
                response.sendRedirect(request.getContextPath() + "/admin/menu_admin.jsp");
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.getSession().setAttribute("error", "Error en ABM Camiones: " + e.getMessage());
            response.sendRedirect(request.getContextPath() + "/admin/menu_admin.jsp");
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        CamionService camionService = new CamionService();

        try {
            // Recoleccion de datos del form
            String dominio = request.getParameter("dominio");
            String marca = request.getParameter("marca");
            String modelo = request.getParameter("modelo");
            double toneladas = Double.parseDouble(request.getParameter("toneladasMaximas"));
            int capacidad = Integer.parseInt(request.getParameter("capacidadNafta"));
            double consumo = Double.parseDouble(request.getParameter("consumoPorKm"));
            //si accion=modificar agarra el id, si es falso lo setea en 0
            int id = ("modificar".equals(action)) ? Integer.parseInt(request.getParameter("id")) : 0;

            Camion camion = new Camion(id, dominio, marca, modelo, toneladas, capacidad, consumo);

            //para mensajes de exito o error
            boolean exito = false;
            String msg = "";

            if ("agregar".equals(action)) {
                exito = camionService.agregar(camion);
                msg = "Camión registrado con éxito.";
            } else if ("modificar".equals(action)) {
                exito = camionService.actualizar(camion);
                msg = "Camión modificado con éxito.";
            }

            if (exito) {
                request.getSession().setAttribute("success", msg);
            } else {
                request.getSession().setAttribute("error", "Fallo al ejecutar operación. Dominio duplicado.");
            }
            //vuelve al listado
            response.sendRedirect(request.getContextPath() + "/AdminCamionServlet?action=listado");

        } catch (Exception e) {
            e.printStackTrace();
            request.getSession().setAttribute("error", "Error de formato/DB en POST: " + e.getMessage());
            //si estaba modificando vualve al form modificar, si estaba agrgando vualve al form de alta
            String redirectUrl = (action.equals("modificar")) ?
                    "/AdminCamionServlet?action=modificarForm&id=" + request.getParameter("id") :
                    "/AdminCamionServlet?action=altaForm";
            response.sendRedirect(request.getContextPath() + redirectUrl);
        }
    }
}