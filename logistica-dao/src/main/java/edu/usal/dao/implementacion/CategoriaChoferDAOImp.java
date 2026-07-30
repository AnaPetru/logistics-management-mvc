package edu.usal.dao.implementacion;

import edu.usal.dao.interfaces.ICategoriaChoferDAO;
import edu.usal.dominio.CategoriaChofer;
import edu.usal.excepciones.ConexionException;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CategoriaChoferDAOImp implements ICategoriaChoferDAO {

    private static CategoriaChoferDAOImp instancia;
    private Connection connection;

    private CategoriaChoferDAOImp() {}

    public static CategoriaChoferDAOImp getInstance() {
        if (instancia == null) {
            instancia = new CategoriaChoferDAOImp();
        }
        return instancia;
    }

    public void setConnection(Connection connection) {
        this.connection = connection;
    }


    @Override
    public CategoriaChofer buscarPorId(int id) throws ConexionException {
        String sql = "SELECT id, nombre, toneladas_maximas FROM CategoriaChofer WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new CategoriaChofer(
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getDouble("toneladas_maximas")
                    );
                }
            }
            return null;
        } catch (SQLException e) {
            throw new ConexionException("Error al buscar categoría por ID", e);
        }
    }

    @Override
    public List<CategoriaChofer> obtenerTodos() throws ConexionException {
        List<CategoriaChofer> lista = new ArrayList<>();
        String sql = "SELECT id, nombre, toneladas_maximas FROM CategoriaChofer";
        try (Statement st = connection.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new CategoriaChofer(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getDouble("toneladas_maximas")
                ));
            }
            return lista;
        } catch (SQLException e) {
            throw new ConexionException("Error al obtener todas las categorías", e);
        }
    }
}