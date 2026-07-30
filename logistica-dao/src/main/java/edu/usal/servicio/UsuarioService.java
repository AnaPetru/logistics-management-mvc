package edu.usal.servicio;

import edu.usal.dao.factory.UsuarioFactory;
import edu.usal.dao.implementacion.UsuarioDAOImp;
import edu.usal.dao.interfaces.IUsuarioDAO;
import edu.usal.dominio.Usuario;
import edu.usal.util.MySQLConnection;
import edu.usal.util.PropertiesUtil;
import java.sql.Connection;
import java.util.List;

public class UsuarioService {

    private final IUsuarioDAO usuarioDAO;

    public UsuarioService() {

        String tipo = PropertiesUtil.getInstancia().getProperty("usuario.dao");
        this.usuarioDAO = UsuarioFactory.getUsuarioDAO(tipo);
    }

    boolean agregar(Usuario usuario) throws Exception{

        Connection connection = MySQLConnection.getConnection();
        ((UsuarioDAOImp) usuarioDAO).setConnection(connection);

        try{
            connection.setAutoCommit(false);
            boolean exito = usuarioDAO.agregar(usuario);
            connection.commit();
            return exito;
        }catch(Exception e){
            connection.rollback();
            throw e;
        }finally{
            connection.close();
        }
    }

    boolean eliminar(Usuario usuario) throws Exception{

        Connection connection = MySQLConnection.getConnection();
        ((UsuarioDAOImp) usuarioDAO).setConnection(connection);

        try{
            connection.setAutoCommit(false);
            boolean exito = usuarioDAO.eliminar(usuario);
            connection.commit();
            return exito;
        }catch(Exception e){
            connection.rollback();
            throw e;
        }finally{
            connection.close();
        }
    }

    boolean actualizar(Usuario usuario) throws Exception{

        Connection connection = MySQLConnection.getConnection();
        ((UsuarioDAOImp) usuarioDAO).setConnection(connection);

        try{
            connection.setAutoCommit(false);
            boolean exito = usuarioDAO.actualizar(usuario);
            connection.commit();
            return exito;
        }catch(Exception e){
            connection.rollback();
            throw e;
        }finally{
            connection.close();
        }
    }

    /**
     * en mi interfaz es el metodo buscarPorUsernameYPassword
     * @param username
     * @param password
     * @return
     * @throws Exception
     */
    public Usuario autenticar(String username, String password) throws Exception {
        Connection connection = MySQLConnection.getConnection();
        ((UsuarioDAOImp) usuarioDAO).setConnection(connection);

        try {
            Usuario usuario = usuarioDAO.buscarPorUsernameYPassword(username, password);
            return usuario;
        } finally {
            connection.close();
        }
    }

    public Usuario buscarPorId(int id) throws Exception {
        Connection connection = MySQLConnection.getConnection();
        ((UsuarioDAOImp) usuarioDAO).setConnection(connection);

        try {
            Usuario usuario = usuarioDAO.buscarPorId(id);
            return usuario;
        } finally {
            connection.close();
        }
    }

    public List<Usuario> obtenerTodos() throws Exception {
        Connection connection = MySQLConnection.getConnection();
        ((UsuarioDAOImp) usuarioDAO).setConnection(connection);

        try {
            return usuarioDAO.obtenerTodos();
        } finally {
            connection.close();
        }
    }




}