package edu.usal.servicio;

import edu.usal.dao.factory.CamionFactory;
import edu.usal.dao.factory.ChoferCamionFactory;
import edu.usal.dao.implementacion.CamionDAOImp;
import edu.usal.dao.implementacion.ChoferCamionDAOImp;
import edu.usal.dao.interfaces.ICamionDAO;
import edu.usal.dao.interfaces.IChoferCamionDAO;
import edu.usal.dominio.Camion;
import edu.usal.dominio.ChoferCamion;
import edu.usal.util.MySQLConnection;
import edu.usal.util.PropertiesUtil;

import java.sql.Connection;
import java.util.List;
/** este tiene dos*/
public class ChoferCamionService {

    private final IChoferCamionDAO choferCamionDAO;
    private final ICamionDAO camionDAO;

    public ChoferCamionService() {
        PropertiesUtil propertiesUtil = PropertiesUtil.getInstancia();
        this.choferCamionDAO = ChoferCamionFactory.getChoferCamionDAO(propertiesUtil.getInstancia().getProperty("chofercamion.dao"));
        this.camionDAO = CamionFactory.getCamionDAO(propertiesUtil.getInstancia().getProperty("camion.dao"));
    }

    public boolean agregar(ChoferCamion choferCamion) throws Exception {

        Connection connection = MySQLConnection.getConnection();

        ((ChoferCamionDAOImp)choferCamionDAO).setConnection(connection);

        try{
            connection.setAutoCommit(false);
            boolean exito = choferCamionDAO.agregar(choferCamion);
            connection.commit();
            return exito;
        } catch (Exception e) {
            connection.rollback();
            throw e;
        }finally{
            connection.close();
        }

    }

    public boolean eliminar(ChoferCamion choferCamion) throws Exception {

        Connection connection = MySQLConnection.getConnection();

        ((ChoferCamionDAOImp)choferCamionDAO).setConnection(connection);

        try{
            connection.setAutoCommit(false);
            boolean exito = choferCamionDAO.eliminar(choferCamion);
            connection.commit();
            return exito;
        } catch (Exception e) {
            connection.rollback();
            throw e;
        }finally{
            connection.close();
        }

    }

    public List<ChoferCamion> obtenerRelacionesPorChofer(int choferId) throws Exception{

        Connection connection = MySQLConnection.getConnection();

        ((ChoferCamionDAOImp)choferCamionDAO).setConnection(connection);

        try{
            return choferCamionDAO.obtenerRelacionesPorChofer(choferId);
        }finally{
            connection.close();
        }

    }

    public List<Camion> obtenerCamionesAutorizados(int choferId) throws Exception{

        Connection connection = MySQLConnection.getConnection();

        ((ChoferCamionDAOImp)choferCamionDAO).setConnection(connection);

        try{
            return choferCamionDAO.obtenerCamionesAutorizados(choferId);
        }finally{
            connection.close();
        }

    }

    /**
     * este es agregado
     */
    public List<Camion> obtenerCamionesDisponiblesYAutorizados(int choferId) throws Exception {
        Connection connection = MySQLConnection.getConnection();

        ((ChoferCamionDAOImp) choferCamionDAO).setConnection(connection);
        ((CamionDAOImp) camionDAO).setConnection(connection);

        try {
            // camiones disponibles
            List<Camion> disponibles = camionDAO.obtenerDisponibles();

            // lista de camiones q el chofer esta autorizado
            List<Camion> autorizados = choferCamionDAO.obtenerCamionesAutorizados(choferId);

            // autorizados y disponibles
            disponibles.retainAll(autorizados);

            return disponibles;

        } finally {
            connection.close();
        }
    }

}