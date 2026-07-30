package edu.usal.servlet;

import edu.usal.dominio.Usuario;
import edu.usal.servicio.UsuarioService;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * este esta configurado por web.xml (es el unico)
 */
public class LoginServlet extends HttpServlet {

    //from de login envia datos mediate post
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        //saco los datos del form del request --> atributo name!
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        //crea la session del usuario
        HttpSession session = request.getSession(true);

        //validacion de campos vacios
        if (username == null || password == null || username.trim().isEmpty() || password.trim().isEmpty()) {
            //el error para la funcion js
            request.setAttribute("error", "Debe ingresar usuario y contraseña.");
            //le paso el error al index para q muestre el mensaje de error
            request.getRequestDispatcher("/index.jsp").forward(request, response);
            return;
        }

        //validacion de usuario y contra
        try {
            UsuarioService usuarioService = new UsuarioService();
            Usuario usuario = usuarioService.autenticar(username, password);
            //usuario correcto
            if (usuario != null) {
                session.setAttribute("usuario", usuario); //guardo el usuario en una session
                session.setAttribute("perfil", usuario.getPerfil()); //duardo el tipo de perfil en una session
                //si es admin, transfiere al menu admin
                if ("Admin".equalsIgnoreCase(usuario.getPerfil())) {
                    request.getRequestDispatcher("/admin/menu_admin.jsp").forward(request, response);
                }
                //si es admin, transfiere al menu chofer
                else if ("Chofer".equalsIgnoreCase(usuario.getPerfil())) {
                    request.getRequestDispatcher("/chofer/menu_chofer.jsp").forward(request, response);
                } else {//si usuario es correcto pero no el perfil
                    request.setAttribute("error", "Perfil de usuario no reconocido.");
                    request.getRequestDispatcher("/index.jsp").forward(request, response);
                }

            } else {//si usuario es incorrecto (null)
                request.setAttribute("error", "Usuario o contraseña inválidos.");
                request.getRequestDispatcher("/index.jsp").forward(request, response);
            }
        //errores de conection u otra cosa
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error interno del sistema durante la autenticación: " + e.getMessage());
            request.getRequestDispatcher("/index.jsp").forward(request, response);
        }
    }
}