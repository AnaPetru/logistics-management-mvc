package edu.usal.dao.implementacion;

import edu.usal.dao.interfaces.IDistanciaDAO;
import edu.usal.excepciones.ConexionException;
import java.sql.*;

public class DistanciaDAOImp implements IDistanciaDAO {

    private static DistanciaDAOImp instancia;
    private Connection connection;

    private DistanciaDAOImp() {}
    public static DistanciaDAOImp getInstance() {
        if (instancia == null) {
            instancia = new DistanciaDAOImp();
        }
        return instancia;
    }
    public void setConnection(Connection connection) {
        this.connection = connection;
    }

    /**
     * Busca los kilometros entre dos destinos dados sus id
     */
    @Override
    public int buscarKilometros(int origenId, int destinoId) throws Exception {
        String sql = "SELECT kilometros FROM Distancia WHERE origen_id=? AND destino_id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, origenId);
            ps.setInt(2, destinoId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("kilometros");
                }
                // no la encuentra
                return 0;
            }
        } catch (SQLException e) {
            throw new ConexionException("Error al buscar distancia en la BD", e);
        }
    }
}