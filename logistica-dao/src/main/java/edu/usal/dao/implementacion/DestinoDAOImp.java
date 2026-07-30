package edu.usal.dao.implementacion;

import edu.usal.dao.interfaces.IDestinoDAO;
import edu.usal.dominio.Destino;
import edu.usal.excepciones.ConexionException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DestinoDAOImp implements IDestinoDAO {

    private static DestinoDAOImp instancia;
    private Connection connection;

    private DestinoDAOImp() {}
    public static DestinoDAOImp getInstance() {
        if (instancia == null) {
            instancia = new DestinoDAOImp();
        }
        return instancia;
    }
    public void setConnection(Connection connection) {
        this.connection = connection;
    }

    @Override
    public Destino buscarPorId(int id) throws Exception {
        String sql = "SELECT id, nombre FROM Destino WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Destino(rs.getInt("id"), rs.getString("nombre"));
                }
            }
            return null;
        } catch (SQLException e) {
            throw new ConexionException("Error al buscar destino por ID", e);
        }
    }

    @Override
    public Destino buscarPorNombre(String nombre) throws Exception {
        String sql = "SELECT id, nombre FROM Destino WHERE nombre=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, nombre);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Destino(rs.getInt("id"), rs.getString("nombre"));
                }
            }
            return null;
        } catch (SQLException e) {
            throw new ConexionException("Error al buscar destino por nombre", e);
        }
    }

    @Override
    public List<Destino> obtenerTodos() throws Exception {
        List<Destino> lista = new ArrayList<>();
        String sql = "SELECT id, nombre FROM Destino";
        try (Statement st = connection.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Destino(rs.getInt("id"), rs.getString("nombre")));
            }
            return lista;
        } catch (SQLException e) {
            throw new ConexionException("Error al obtener todos los destinos", e);
        }
    }
}