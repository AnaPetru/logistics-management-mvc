package edu.usal.servicio;

import edu.usal.dao.factory.CategoriaChoferFactory;
import edu.usal.dao.implementacion.CategoriaChoferDAOImp;
import edu.usal.dao.interfaces.ICategoriaChoferDAO;
import edu.usal.dominio.CategoriaChofer;
import edu.usal.util.MySQLConnection;
import edu.usal.util.PropertiesUtil;
import java.sql.Connection;
import java.util.List;
/**este tmb es simple*/
public class CategoriaChoferService {

    private final ICategoriaChoferDAO categoriaDAO;

    public CategoriaChoferService() {
        String tipo = PropertiesUtil.getInstancia().getProperty("categoriachofer.dao");
        this.categoriaDAO = CategoriaChoferFactory.getCategoriaChoferDAO(tipo);
    }

    public CategoriaChofer buscarPorId(int id) throws Exception {
        Connection connection = MySQLConnection.getConnection();

        ((CategoriaChoferDAOImp) categoriaDAO).setConnection(connection);

        try {
            return categoriaDAO.buscarPorId(id);
        } finally {
            connection.close();
        }
    }


    public List<CategoriaChofer> obtenerTodos() throws Exception {
        Connection connection = MySQLConnection.getConnection();

        ((CategoriaChoferDAOImp) categoriaDAO).setConnection(connection);

        try {
            return categoriaDAO.obtenerTodos();
        } finally {
            connection.close();
        }
    }

}