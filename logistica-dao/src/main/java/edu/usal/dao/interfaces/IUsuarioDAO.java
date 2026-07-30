package edu.usal.dao.interfaces;

import edu.usal.dominio.Usuario;
import java.util.List;

public interface IUsuarioDAO {

    boolean agregar(Usuario usuario) throws Exception;
    boolean eliminar(Usuario usuario) throws Exception;
    boolean actualizar(Usuario usuario) throws Exception;
    // para el inicio de sesion
    Usuario buscarPorUsernameYPassword(String username, String password) throws Exception;
    Usuario buscarPorId(int id) throws Exception;
    List<Usuario> obtenerTodos() throws Exception;

}