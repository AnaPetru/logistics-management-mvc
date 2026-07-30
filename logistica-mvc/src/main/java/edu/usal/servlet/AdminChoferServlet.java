package edu.usal.servlet;

import edu.usal.dominio.Chofer;
import edu.usal.dominio.CategoriaChofer;
import edu.usal.dominio.Usuario;
import edu.usal.servicio.ChoferService;
import edu.usal.servicio.CategoriaChoferService;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/AdminChoferServlet")
public class AdminChoferServlet extends HttpServlet {

    // muestra formularios y listados
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");//lee la accion a realizar

        try {
            //listado completo de choferes
            CategoriaChoferService catService = new CategoriaChoferService();
            List<CategoriaChofer> categorias = catService.obtenerTodos();
            request.setAttribute("categorias", categorias);

            ChoferService choferService = new ChoferService();
            //si la accion es alta lo despacha al form de alta
            if ("altaForm".equalsIgnoreCase(action)) {
                request.getRequestDispatcher("/admin/alta_chofer.jsp").forward(request, response);
            } //si es modificar, al form modificar mandandole el objeto chofer
            else if ("modificarForm".equalsIgnoreCase(action)) {
                int choferId = Integer.parseInt(request.getParameter("id"));
                Chofer choferAEditar = choferService.buscarPorId(choferId);
                if (choferAEditar != null) {
                    request.setAttribute("chofer", choferAEditar);
                    request.getRequestDispatcher("/admin/modificar_chofer.jsp").forward(request, response);
                } else {
                    request.getSession().setAttribute("error", "Chofer no encontrado para modificar.");
                    response.sendRedirect(request.getContextPath() + "/AdminChoferServlet?action=listado");
                }
                //elimina el chofer y vuelve al listado
            } else if ("eliminar".equalsIgnoreCase(action)) {
                int choferId = Integer.parseInt(request.getParameter("id"));
                Chofer choferAEliminar = new Chofer();
                choferAEliminar.setId(choferId);

                if (choferService.eliminar(choferAEliminar)) {
                    request.getSession().setAttribute("success", "Chofer ID " + choferId + " eliminado con éxito.");
                } else {
                    request.getSession().setAttribute("error", "Error al intentar eliminar el chofer.");
                }
                response.sendRedirect(request.getContextPath() + "/AdminChoferServlet?action=listado");
            } else { // listado accion por defecto
                List<Chofer> choferes = choferService.obtenerTodos();
                request.setAttribute("choferes", choferes);
                request.getRequestDispatcher("/admin/listado_choferes.jsp").forward(request, response);
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.getSession().setAttribute("error", "Error DB/Logico: " + e.getMessage());
            response.sendRedirect(request.getContextPath() + "/AdminChoferServlet?action=listado");
        }
    }

    // altas y modificaciones
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        ChoferService choferService = new ChoferService();

        try {
            // Datos comunes para alta y modificacion
            String dni = request.getParameter("dni");
            String nombre = request.getParameter("nombre");
            String apellido = request.getParameter("apellido");
            LocalDate fechaNacimiento = LocalDate.parse(request.getParameter("fechaNacimiento"));
            String telefono = request.getParameter("telefono");
            int categoriaId = Integer.parseInt(request.getParameter("categoriaId"));
            String username = request.getParameter("username");
            String password = request.getParameter("password"); // contra del formulario

            CategoriaChoferService catService = new CategoriaChoferService();
            CategoriaChofer categoria = catService.buscarPorId(categoriaId);

            if ("agregar".equalsIgnoreCase(action)) {
                Usuario nuevoUsuario = new Usuario(0, username, password, "Chofer");
                Chofer nuevoChofer = new Chofer(0, dni, nombre, apellido, fechaNacimiento, categoria, telefono, nuevoUsuario);

                if (choferService.agregar(nuevoChofer)) {
                    request.getSession().setAttribute("success", "Chofer " + nombre + " agregado con éxito.");
                } else {
                    request.getSession().setAttribute("error", "Error al agregar. DNI/Usuario duplicado.");
                }

            } else if ("modificar".equalsIgnoreCase(action)) {
                int choferId = Integer.parseInt(request.getParameter("id"));
                int usuarioId = Integer.parseInt(request.getParameter("usuarioId"));

                String passwordFinal = password; // por defecto, usa la nueva contra

                // si la contra del formulario esta vacia, mantiene la anterior.
                if (password == null || password.trim().isEmpty()) {
                    // Buscamos el chofer original para obtener su contra actual
                    Chofer choferOriginal = choferService.buscarPorId(choferId);
                    if (choferOriginal != null) {
                        passwordFinal = choferOriginal.getUsuario().getPassword();
                    }
                }

                Usuario usuarioActualizado = new Usuario(usuarioId, username, passwordFinal, "Chofer");
                Chofer choferActualizado = new Chofer(choferId, dni, nombre, apellido, fechaNacimiento, categoria, telefono, usuarioActualizado);

                if (choferService.actualizar(choferActualizado)) {
                    request.getSession().setAttribute("success", "Chofer ID " + choferId + " modificado con éxito.");
                } else {
                    request.getSession().setAttribute("error", "Error al modificar.");
                }
            }
            //vuelve al listado
            response.sendRedirect(request.getContextPath() + "/AdminChoferServlet?action=listado");

        } catch (Exception e) {
            e.printStackTrace();
            request.getSession().setAttribute("error", "Error Lógico o de Formato: " + e.getMessage());
            // Redirigir de vuelta al formulario correcto en caso de error
            String redirectUrl = "agregar".equalsIgnoreCase(action) ? "/AdminChoferServlet?action=altaForm" : "/AdminChoferServlet?action=modificarForm&id=" + request.getParameter("id");
            response.sendRedirect(request.getContextPath() + redirectUrl);
        }
    }
}
