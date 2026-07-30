package edu.usal.dao.implementacion;

import edu.usal.dao.interfaces.IChoferCamionDAO;
import edu.usal.dominio.Camion;
import edu.usal.dominio.Chofer;
import edu.usal.dominio.ChoferCamion;
import edu.usal.excepciones.ConexionException;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ChoferCamionDAOImp implements IChoferCamionDAO {

    private static ChoferCamionDAOImp instancia;
    private Connection connection;

    private ChoferCamionDAOImp() {
    }

    public static ChoferCamionDAOImp getInstance() {
        if (instancia == null) {
            instancia = new ChoferCamionDAOImp();
        }
        return instancia;
    }

    public void setConnection(Connection connection) {
        this.connection = connection;
    }

    @Override
    public boolean agregar(ChoferCamion choferCamion) throws Exception {
        String sql = "INSERT INTO ChoferCamion (chofer_id, camion_id) VALUES (?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, choferCamion.getChofer().getId());
            ps.setInt(2, choferCamion.getCamion().getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new ConexionException("Error al asignar camion a chofer", e);
        }
    }

    @Override
    public boolean eliminar(ChoferCamion choferCamion) throws Exception {
        String sql = "DELETE FROM ChoferCamion WHERE chofer_id = ? AND camion_id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, choferCamion.getChofer().getId());
            ps.setInt(2, choferCamion.getCamion().getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new ConexionException("Error al eliminar relacion Chofer-Camion", e);
        }
    }

    @Override
    public List<ChoferCamion> obtenerRelacionesPorChofer(int choferId) throws Exception {
        List<ChoferCamion> lista = new ArrayList<>();
        String sql = "SELECT cc.id, c.id AS camion_id, c.dominio, c.marca, c.modelo, c.toneladas_maximas, c.capacidad_nafta, c.consumo_por_km " +
                "FROM ChoferCamion cc JOIN Camion c ON cc.camion_id = c.id WHERE cc.chofer_id = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, choferId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Camion camion = new Camion(
                            rs.getInt("camion_id"),
                            rs.getString("dominio"),
                            rs.getString("marca"),
                            rs.getString("modelo"),
                            rs.getDouble("toneladas_maximas"),
                            rs.getInt("capacidad_nafta"),
                            rs.getDouble("consumo_por_km")
                    );

                    Chofer chofer = new Chofer();
                    chofer.setId(choferId);

                    lista.add(new ChoferCamion(rs.getInt("id"), chofer, camion));
                }
            }
        } catch (SQLException e) {
            throw new ConexionException("Error al obtener relaciones Chofer-Camión", e);
        }
        return lista;
    }

    @Override
    public List<Camion> obtenerCamionesAutorizados(int choferId) throws Exception {
        List<Camion> lista = new ArrayList<>();
        String sql = "SELECT c.id, c.dominio, c.marca, c.modelo, c.toneladas_maximas, c.capacidad_nafta, c.consumo_por_km " +
                "FROM ChoferCamion cc JOIN Camion c ON cc.camion_id = c.id WHERE cc.chofer_id = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, choferId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(new Camion(
                            rs.getInt("id"),
                            rs.getString("dominio"),
                            rs.getString("marca"),
                            rs.getString("modelo"),
                            rs.getDouble("toneladas_maximas"),
                            rs.getInt("capacidad_nafta"),
                            rs.getDouble("consumo_por_km")
                    ));
                }
            }
        } catch (SQLException e) {
            throw new ConexionException("Error al obtener camiones autorizados", e);
        }
        return lista;
    }
}