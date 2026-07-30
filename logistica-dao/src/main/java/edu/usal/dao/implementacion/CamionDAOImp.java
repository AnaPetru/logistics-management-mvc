package edu.usal.dao.implementacion;

import edu.usal.dao.interfaces.ICamionDAO;
import edu.usal.dominio.Camion;
import edu.usal.excepciones.ConexionException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CamionDAOImp implements ICamionDAO {

    private static CamionDAOImp instancia;
    private Connection connection;

    private CamionDAOImp() {}


    public static CamionDAOImp getInstance() {
        if (instancia == null) {
            instancia = new CamionDAOImp();
        }
        return instancia;
    }

    public void setConnection(Connection connection) {
        this.connection = connection;
    }


    @Override
    public boolean agregar(Camion camion) throws Exception {
        String sql = "INSERT INTO Camion (dominio, marca, modelo, toneladas_maximas, capacidad_nafta, consumo_por_km) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, camion.getDominio());
            ps.setString(2, camion.getMarca());
            ps.setString(3, camion.getModelo());
            ps.setDouble(4, camion.getToneladasMaximas());
            ps.setInt(5, camion.getCapacidadNafta());
            ps.setDouble(6, camion.getConsumoPorKm());

            int filas = ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    camion.setId(rs.getInt(1));
                }
            }
            return filas > 0;
        } catch (SQLException e) {
            throw new ConexionException("Error al agregar camion", e);
        }
    }

    @Override
    public boolean eliminar(Camion camion) throws Exception {
        String sql = "DELETE FROM Camion WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, camion.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new ConexionException("Error al eliminar camion", e);
        }
    }

    @Override
    public boolean actualizar(Camion camion) throws Exception {
        String sql = "UPDATE Camion SET dominio=?, marca=?, modelo=?, toneladas_maximas=?, capacidad_nafta=?, consumo_por_km=? WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, camion.getDominio());
            ps.setString(2, camion.getMarca());
            ps.setString(3, camion.getModelo());
            ps.setDouble(4, camion.getToneladasMaximas());
            ps.setInt(5, camion.getCapacidadNafta());
            ps.setDouble(6, camion.getConsumoPorKm());
            ps.setInt(7, camion.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new ConexionException("Error al actualizar camion", e);
        }
    }


    @Override
    public Camion buscarPorId(int id) throws Exception {
        String sql = "SELECT id, dominio, marca, modelo, toneladas_maximas, capacidad_nafta, consumo_por_km FROM Camion WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Camion(
                            rs.getInt("id"),
                            rs.getString("dominio"),
                            rs.getString("marca"),
                            rs.getString("modelo"),
                            rs.getDouble("toneladas_maximas"),
                            rs.getInt("capacidad_nafta"),
                            rs.getDouble("consumo_por_km")
                    );
                }
            }
            return null;
        } catch (SQLException e) {
            throw new ConexionException("Error al buscar camión por ID", e);
        }
    }

    @Override
    public Camion buscarPorDominio(String dominio) throws Exception {
        String sql = "SELECT id, dominio, marca, modelo, toneladas_maximas, capacidad_nafta, consumo_por_km FROM Camion WHERE dominio=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, dominio);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Camion(
                            rs.getInt("id"),
                            rs.getString("dominio"),
                            rs.getString("marca"),
                            rs.getString("modelo"),
                            rs.getDouble("toneladas_maximas"),
                            rs.getInt("capacidad_nafta"),
                            rs.getDouble("consumo_por_km")
                    );
                }
            }
            return null;
        } catch (SQLException e) {
            throw new ConexionException("Error al buscar camión por Dominio", e);
        }
    }

    @Override
    public List<Camion> obtenerTodos() throws Exception {
        List<Camion> lista = new ArrayList<>();
        String sql = "SELECT id, dominio, marca, modelo, toneladas_maximas, capacidad_nafta, consumo_por_km FROM Camion";
        try (Statement st = connection.createStatement(); ResultSet rs = st.executeQuery(sql)) {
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
            return lista;
        } catch (SQLException e) {
            throw new ConexionException("Error al obtener todos los camiones", e);
        }
    }

    /**
     * para obtener camiones que no estan en Viaje, estado 'Pendiente' o 'Iniciado'.
     */
    @Override
    public List<Camion> obtenerDisponibles() throws Exception {
        List<Camion> lista = new ArrayList<>();
        // camiones q NO estan en viaje (estado != 'Finalizado')
        String sql = "SELECT c.* FROM Camion c " +
                "WHERE c.id NOT IN ( " +
                "  SELECT camion_id FROM Viaje v " +
                "  WHERE v.estado IN ('Pendiente', 'Iniciado') " +
                ")";
        try (Statement st = connection.createStatement(); ResultSet rs = st.executeQuery(sql)) {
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
            return lista;
        } catch (SQLException e) {
            throw new ConexionException("Error al obtener camiones disponibles", e);
        }
    }
}