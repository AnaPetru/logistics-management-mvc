package edu.usal.servicio;

import edu.usal.dao.factory.DestinoFactory;
import edu.usal.dao.interfaces.IDestinoDAO;
import edu.usal.dao.implementacion.DestinoDAOImp;
import edu.usal.dominio.Destino;
import edu.usal.util.MySQLConnection;
import edu.usal.util.PropertiesUtil;
import java.sql.Connection;
import java.util.List;

public class DestinoService {

    private final IDestinoDAO destinoDAO;

    public DestinoService() {
        PropertiesUtil propUtil = PropertiesUtil.getInstancia();
        String tipo = propUtil.getProperty("destino.dao");
        this.destinoDAO = DestinoFactory.getDestinoDAO(tipo);
    }

    public Destino buscarPorId(int id) throws Exception {
        Connection connection = MySQLConnection.getConnection();

        ((DestinoDAOImp) destinoDAO).setConnection(connection);

        try {
            return destinoDAO.buscarPorId(id);
        } finally {
            connection.close();
        }
    }

    public Destino buscarPorNombre(String nombre) throws Exception {
        Connection connection = MySQLConnection.getConnection();

        ((DestinoDAOImp) destinoDAO).setConnection(connection);

        try {
            return destinoDAO.buscarPorNombre(nombre);
        } finally {
            connection.close();
        }
    }

    public List<Destino> obtenerTodos() throws Exception {
        Connection connection = MySQLConnection.getConnection();

        ((DestinoDAOImp) destinoDAO).setConnection(connection);

        try {
            return destinoDAO.obtenerTodos();
        } finally {
            connection.close();
        }
    }
}