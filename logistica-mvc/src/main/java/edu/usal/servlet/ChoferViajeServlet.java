package edu.usal.servlet;

import edu.usal.dominio.*;
import edu.usal.servicio.CamionService;
import edu.usal.servicio.ChoferService;
import edu.usal.servicio.DestinoService;
import edu.usal.servicio.ViajeService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@WebServlet("/ChoferViajeServlet")
public class ChoferViajeServlet extends HttpServlet {

    // gestiona las acciones de 'iniciar' y 'finalizar'
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        String nuevoEstado = "";

        if ("iniciar".equals(action)) {
            nuevoEstado = "Iniciado";
        } else if ("finalizar".equals(action)) {
            nuevoEstado = "Finalizado";
        }

        if (!nuevoEstado.isEmpty()) {
            try {
                int viajeId = Integer.parseInt(request.getParameter("viajeId"));
                ViajeService viajeService = new ViajeService();
                Viaje viajeAActualizar = viajeService.buscarPorId(viajeId);

                if (viajeAActualizar != null) {
                    viajeAActualizar.setEstado(nuevoEstado);
                    viajeService.actualizar(viajeAActualizar);
                    request.getSession().setAttribute("success", "Viaje: " + viajeId + " actualizado a '" + nuevoEstado + "'.");
                } else {
                    request.getSession().setAttribute("error", "No se encontró el viaje para actualizar.");
                }
            } catch (Exception e) {
                e.printStackTrace();
                request.getSession().setAttribute("error", "Error al actualizar el viaje: " + e.getMessage());
            }
        }
        // redirigir al listado para que se vean los cambios
        response.sendRedirect(request.getContextPath() + "/ChoferViajeServlet?action=listado");
    }


    // muestra la lista de viajes
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        Usuario usuarioLogueado = (Usuario) session.getAttribute("usuario");

        if (usuarioLogueado == null) {
            response.sendRedirect(request.getContextPath() + "/index.jsp");
            return;
        }

        // Se inicializan los servicios que se van a usar
        ViajeService viajeService = new ViajeService();
        ChoferService choferService = new ChoferService();
        DestinoService destinoService = new DestinoService();
        CamionService camionService = new CamionService();

        try {
            // Se busca el perfil del Chofer asociado al Usuario logueado
            List<Chofer> todosLosChoferes = choferService.obtenerTodos();
            Chofer choferActual = null;
            for (Chofer c : todosLosChoferes) {
                if (c.getUsuario() != null && c.getUsuario().getId() == usuarioLogueado.getId()) {
                    choferActual = c;
                    break;
                }
            }
            //si no se encuentra manda mensaje de error y vuelve al menu
            if (choferActual == null) {
                session.setAttribute("error", "No se encontró un perfil de chofer asociado a su usuario.");
                response.sendRedirect(request.getContextPath() + "/chofer/menu_chofer.jsp");
                return;
            }

            // obtener los viajes asignados al chofer que inicio session
            List<Viaje> viajesAsignados = viajeService.obtenerViajesAsignados(choferActual.getId());
            List<Viaje> viajesCompletos = new ArrayList<>();
            //completo los viajes con los objetos completos de origen, destino y camion
            for (Viaje viaje : viajesAsignados) {
                viaje.setOrigen(destinoService.buscarPorId(viaje.getOrigen().getId()));
                viaje.setDestino(destinoService.buscarPorId(viaje.getDestino().getId()));
                viaje.setCamion(camionService.buscarPorId(viaje.getCamion().getId()));
                viajesCompletos.add(viaje);
            }

            // filtro para mostrar solo los viajes 'Pendiente' o 'Iniciado'(api stream)
            List<Viaje> viajesFiltrados = viajesCompletos.stream()
                    .filter(v -> "Pendiente".equals(v.getEstado()) || "Iniciado".equals(v.getEstado()))
                    .collect(Collectors.toList());

            // envia la lista ya filtrada y completa a la vista correcta
            request.setAttribute("viajes", viajesFiltrados);
            request.getRequestDispatcher("/chofer/viajes_chofer.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            session.setAttribute("error", "Error crítico al cargar sus viajes: " + e.getMessage());
            response.sendRedirect(request.getContextPath() + "/chofer/menu_chofer.jsp");
        }
    }
}

