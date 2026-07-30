package edu.usal.servicio;

import edu.usal.dao.factory.ChoferFactory;
import edu.usal.dao.factory.UsuarioFactory;
import edu.usal.dao.implementacion.ChoferDAOImp;
import edu.usal.dao.implementacion.UsuarioDAOImp;
import edu.usal.dao.interfaces.IChoferDAO;
import edu.usal.dao.interfaces.IUsuarioDAO;
import edu.usal.dominio.Chofer;
import edu.usal.util.MySQLConnection;
import edu.usal.util.PropertiesUtil;
import java.sql.Connection;
import java.util.List;

/** este tiene dos*/
public class ChoferService {

    private final IChoferDAO choferDAO;
    private final IUsuarioDAO usuarioDAO;

    public ChoferService() {
        PropertiesUtil propUtil = PropertiesUtil.getInstancia();

        this.choferDAO = ChoferFactory.getChoferDAO(propUtil.getProperty("chofer.dao"));
        this.usuarioDAO = UsuarioFactory.getUsuarioDAO(propUtil.getProperty("usuario.dao"));


    }


    public boolean agregar(Chofer chofer) throws Exception {
        Connection connection = MySQLConnection.getConnection();
        ((ChoferDAOImp) choferDAO).setConnection(connection);
        ((UsuarioDAOImp) usuarioDAO).setConnection(connection);

        try {

            connection.setAutoCommit(false);
            boolean usuarioAgregado = usuarioDAO.agregar(chofer.getUsuario());
            boolean choferAgregado = choferDAO.agregar(chofer);
            connection.commit();
            return choferAgregado;
        } catch (Exception e) {
            connection.rollback();
            throw e;
        } finally {
                connection.close();
        }
    }

    public boolean actualizar(Chofer chofer) throws Exception {
        Connection connection = MySQLConnection.getConnection();
        ((ChoferDAOImp) choferDAO).setConnection(connection);
        ((UsuarioDAOImp) usuarioDAO).setConnection(connection);

        try {

            connection.setAutoCommit(false);
            boolean usuarioAgregado = usuarioDAO.actualizar(chofer.getUsuario());
            boolean choferAgregado = choferDAO.actualizar(chofer);
            connection.commit();
            return choferAgregado;
        } catch (Exception e) {
            connection.rollback();
            throw e;
        } finally {
            connection.close();
        }
    }

    public boolean eliminar(Chofer chofer) throws Exception {
        Connection connection = MySQLConnection.getConnection();
        ((ChoferDAOImp) choferDAO).setConnection(connection);
        try {
            connection.setAutoCommit(false);
            boolean exito = choferDAO.eliminar(chofer);
            connection.commit();
            return exito;
        } catch (Exception e) {
            connection.rollback();
            throw e;
        } finally {
            connection.close();
        }
    }

    public Chofer buscarPorId(int id) throws Exception {
        Connection connection = MySQLConnection.getConnection();
        ((ChoferDAOImp) choferDAO).setConnection(connection);
        try {
            return choferDAO.buscarPorId(id);
        } finally {
            connection.close();
        }
    }

    public List<Chofer> obtenerTodos() throws Exception {
        Connection connection = MySQLConnection.getConnection();
        ((ChoferDAOImp) choferDAO).setConnection(connection);
        try {
            return choferDAO.obtenerTodos();
        } finally {
            connection.close();
        }
    }

    public Chofer buscarPorDNI(String dni) throws Exception {
        Connection connection = MySQLConnection.getConnection();
        ((ChoferDAOImp) choferDAO).setConnection(connection);
        try {
            return choferDAO.buscarPorDNI(dni);
        } finally {
            connection.close();
        }
    }
}

