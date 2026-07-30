package edu.usal.servicio;

import edu.usal.dao.factory.CamionFactory;
import edu.usal.dao.implementacion.CamionDAOImp;
import edu.usal.dao.interfaces.ICamionDAO;
import edu.usal.dominio.Camion;
import edu.usal.util.MySQLConnection;
import edu.usal.util.PropertiesUtil;
import java.sql.Connection;
import java.util.List;
/** este es simple*/
public class CamionService {

    private final ICamionDAO camionDAO;

    public CamionService() {

        String tipo = PropertiesUtil.getInstancia().getProperty("camion.dao");
        this.camionDAO = CamionFactory.getCamionDAO(tipo);
    }


    public boolean agregar(Camion camion) throws Exception {
        Connection connection = MySQLConnection.getConnection();

        ((CamionDAOImp) camionDAO).setConnection(connection);

        try {
            connection.setAutoCommit(false);
            boolean exito = camionDAO.agregar(camion);
            connection.commit();
            return exito;

        } catch (Exception e) {
            connection.rollback();
            throw e;
        } finally {
            connection.close();
        }
    }

    public boolean eliminar(Camion camion) throws Exception {
        Connection connection = MySQLConnection.getConnection();

        ((CamionDAOImp) camionDAO).setConnection(connection);

        try {
            connection.setAutoCommit(false);
            boolean exito = camionDAO.eliminar(camion);
            connection.commit();
            return exito;

        } catch (Exception e) {
            connection.rollback();
            throw e;
        } finally {
            connection.close();
        }
    }

    public boolean actualizar(Camion camion) throws Exception {
        Connection connection = MySQLConnection.getConnection();

        ((CamionDAOImp) camionDAO).setConnection(connection);

        try {
            connection.setAutoCommit(false);
            boolean exito = camionDAO.actualizar(camion);
            connection.commit();
            return exito;

        } catch (Exception e) {
            connection.rollback();
            throw e;
        } finally {
            connection.close();
        }
    }


    public Camion buscarPorId(int id) throws Exception {
        Connection connection = MySQLConnection.getConnection();

        ((CamionDAOImp) camionDAO).setConnection(connection);

        try {
            return camionDAO.buscarPorId(id);
        } finally {
            connection.close();
        }
    }

    public Camion buscarPorDominio(String dominio) throws Exception {
        Connection connection = MySQLConnection.getConnection();

        ((CamionDAOImp) camionDAO).setConnection(connection);

        try {
            return camionDAO.buscarPorDominio(dominio);
        } finally {
            connection.close();
        }
    }


    public List<Camion> obtenerDisponibles() throws Exception {
        Connection connection = MySQLConnection.getConnection();

        ((CamionDAOImp) camionDAO).setConnection(connection);

        try {
            return camionDAO.obtenerDisponibles();
        } finally {
            connection.close();
        }
    }

    public List<Camion> obtenerTodos() throws Exception {
        Connection connection = MySQLConnection.getConnection();

        ((CamionDAOImp) camionDAO).setConnection(connection);

        try {
            return camionDAO.obtenerTodos();
        } finally {
            connection.close();
        }
    }

}