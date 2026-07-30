package edu.usal.servlet;

import edu.usal.dominio.Chofer;
import edu.usal.dominio.Camion;
import edu.usal.dominio.Destino;
import edu.usal.dominio.Viaje;
import edu.usal.servicio.ChoferService;
import edu.usal.servicio.DestinoService;
import edu.usal.servicio.ChoferCamionService;
import edu.usal.servicio.CamionService;
import edu.usal.servicio.ViajeService;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/AdminViajeServlet")
public class AdminViajeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String action = request.getParameter("action");//lee la accion

        try {
            //carga destinos
            DestinoService destinoService = new DestinoService();
            List<Destino> destinos = destinoService.obtenerTodos();
            request.setAttribute("destinos", destinos);

            //muestra el formulario vacio
            if ("cargarForm".equalsIgnoreCase(action)) {
                request.getRequestDispatcher("/admin/carga_viaje.jsp").forward(request, response);
                //busca el chofer por dni
            } else if ("buscarChofer".equals(action)) {
                String dni = request.getParameter("dniBusqueda");
                ChoferService choferService = new ChoferService();

                Chofer choferEncontrado = choferService.buscarPorDNI(dni);
                //si no encuentro, mesaje de error
                if (choferEncontrado == null) {
                    request.setAttribute("error", "Chofer no encontrado con DNI: " + dni + ".");
                } else {//si lo encuentra, prepara los datos para el 2do form
                    ChoferCamionService ccService = new ChoferCamionService();
                    List<Camion> camionesDisponibles = ccService.obtenerCamionesDisponiblesYAutorizados(choferEncontrado.getId());

                    request.setAttribute("choferSeleccionado", choferEncontrado);
                    request.setAttribute("camionesDisponibles", camionesDisponibles);
                }
                //envia al mismo jsp para que arme el 2do form
                request.getRequestDispatcher("/admin/carga_viaje.jsp").forward(request, response);

            } else {//si no por las dudas mando al menu admin devuelta
                response.sendRedirect(request.getContextPath() + "/admin/menu_admin.jsp");
            }

        } catch (Exception e) {//errores tipo connection
            e.printStackTrace();
            request.setAttribute("error", "Error interno al procesar la carga de viaje: " + e.getMessage());
            request.getRequestDispatcher("/admin/carga_viaje.jsp").forward(request, response);
        }
    }


    // POST: calculo y alta del viaje
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            // ids y objetos de servicio
            int choferId = Integer.parseInt(request.getParameter("choferId"));
            int camionId = Integer.parseInt(request.getParameter("camionId"));
            int origenId = Integer.parseInt(request.getParameter("origenId"));
            int destinoId = Integer.parseInt(request.getParameter("destinoId"));

            // objetos completos de la db
            ChoferService choferService = new ChoferService();
            DestinoService destinoService = new DestinoService();
            CamionService camionService = new CamionService();

            Chofer chofer = choferService.buscarPorId(choferId);
            Camion camion = camionService.buscarPorId(camionId);
            Destino origen = destinoService.buscarPorId(origenId);
            Destino destino = destinoService.buscarPorId(destinoId);

            // validacion de capacidad de carga
            if (chofer.getCategoria().getToneladasMaximas() < camion.getToneladasMaximas()) {
                throw new Exception("Error de autorización: La categoría '" + chofer.getCategoria().getNombre() +
                        "' no permite manejar el camión de " + camion.getToneladasMaximas() + " toneladas.");
            }

            // objeto viaje
            ViajeService viajeService = new ViajeService();
            // metodo del servicio para calcular Distancia, Tiempo, y Tanques
            Viaje nuevoViaje = viajeService.calcularYPrepararViaje(chofer, camion, origen, destino, "Pendiente");

            // lo guardo en la db
            boolean exito = viajeService.agregar(nuevoViaje);
            // set de success y error para sweetAlert
            if (exito) {
                request.getSession().setAttribute("success", "Viaje a " + destino.getNombre() + " calculado y cargado con éxito. Tanques a llenar: " + nuevoViaje.getTanquesALlenar());
            } else {
                request.getSession().setAttribute("error", "Error: Fallo al guardar el viaje.");
            }
            //redirigir
            response.sendRedirect(request.getContextPath() + "/admin/menu_admin.jsp");

        } catch (Exception e) {
            e.printStackTrace();
            request.getSession().setAttribute("error", "Error en el cálculo/guardado del viaje: " + e.getMessage());
            response.sendRedirect(request.getContextPath() + "/AdminViajeServlet?action=cargarForm");
        }
    }
}