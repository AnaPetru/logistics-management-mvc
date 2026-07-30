package edu.usal.dao.implementacion;

import edu.usal.dao.interfaces.IViajeDAO;
import edu.usal.dominio.*;
import edu.usal.excepciones.ConexionException;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ViajeDAOImp implements IViajeDAO {

    private static ViajeDAOImp instancia;
    private Connection connection;

    private ViajeDAOImp() {}

    public static ViajeDAOImp getInstance() {
        if (instancia == null) instancia = new ViajeDAOImp();
        return instancia;
    }

    public void setConnection(Connection connection) {
        this.connection = connection;
    }

    @Override
    public boolean agregar(Viaje viaje) throws Exception {
        String sql = "INSERT INTO Viaje (chofer_id, camion_id, origen_id, destino_id, distancia_km, tiempo_estimado_dias, tanques_a_llenar, estado) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, viaje.getChofer().getId());
            ps.setInt(2, viaje.getCamion().getId());
            ps.setInt(3, viaje.getOrigen().getId());
            ps.setInt(4, viaje.getDestino().getId());
            ps.setInt(5, viaje.getDistancia());
            ps.setDouble(6, viaje.getTiempoEstimadoDias());
            ps.setInt(7, viaje.getTanquesALlenar());
            ps.setString(8, viaje.getEstado());
            int filas = ps.executeUpdate();
            if (filas > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) viaje.setId(rs.getInt(1));
                }
                return true;
            }
            return false;
        } catch (SQLException e) {
            throw new ConexionException("Error al agregar viaje", e);
        }
    }

    @Override
    public boolean actualizar(Viaje viaje) throws Exception {
        String sql = "UPDATE Viaje SET chofer_id=?, camion_id=?, origen_id=?, destino_id=?, distancia_km=?, tiempo_estimado_dias=?, tanques_a_llenar=?, estado=? WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, viaje.getChofer().getId());
            ps.setInt(2, viaje.getCamion().getId());
            ps.setInt(3, viaje.getOrigen().getId());
            ps.setInt(4, viaje.getDestino().getId());
            ps.setInt(5, viaje.getDistancia());
            ps.setDouble(6, viaje.getTiempoEstimadoDias());
            ps.setInt(7, viaje.getTanquesALlenar());
            ps.setString(8, viaje.getEstado());
            ps.setInt(9, viaje.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new ConexionException("Error al actualizar viaje", e);
        }
    }

    @Override
    public boolean eliminar(Viaje viaje) throws Exception {
        String sql = "DELETE FROM Viaje WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, viaje.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new ConexionException("Error al eliminar viaje", e);
        }
    }

    @Override
    public Viaje buscarPorId(int id) throws Exception {
        String sql = "SELECT * FROM Viaje WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Viaje v = new Viaje();
                    v.setId(rs.getInt("id"));
                    v.setDistancia(rs.getInt("distancia_km"));
                    v.setTiempoEstimadoDias(rs.getDouble("tiempo_estimado_dias"));
                    v.setTanquesALlenar(rs.getInt("tanques_a_llenar"));
                    v.setEstado(rs.getString("estado"));
                    // solo ids
                    Chofer c = new Chofer();
                    c.setId(rs.getInt("chofer_id"));
                    v.setChofer(c);
                    Camion cam = new Camion();
                    cam.setId(rs.getInt("camion_id"));
                    v.setCamion(cam);
                    Destino o = new Destino();
                    o.setId(rs.getInt("origen_id"));
                    v.setOrigen(o);
                    Destino d = new Destino();
                    d.setId(rs.getInt("destino_id"));
                    v.setDestino(d);
                    return v;
                }
            }
            return null;
        } catch (SQLException e) {
            throw new ConexionException("Error al buscar viaje por ID", e);
        }
    }

    @Override
    public List<Viaje> obtenerTodos() throws Exception {
        List<Viaje> lista = new ArrayList<>();
        String sql = "SELECT * FROM Viaje";
        try (Statement st = connection.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Viaje v = new Viaje();
                v.setId(rs.getInt("id"));
                v.setDistancia(rs.getInt("distancia_km"));
                v.setTiempoEstimadoDias(rs.getDouble("tiempo_estimado_dias"));
                v.setTanquesALlenar(rs.getInt("tanques_a_llenar"));
                v.setEstado(rs.getString("estado"));
                //solo ids
                Chofer c = new Chofer();
                c.setId(rs.getInt("chofer_id"));
                v.setChofer(c);
                Camion cam = new Camion();
                cam.setId(rs.getInt("camion_id"));
                v.setCamion(cam);
                Destino o = new Destino();
                o.setId(rs.getInt("origen_id"));
                v.setOrigen(o);
                Destino d = new Destino();
                d.setId(rs.getInt("destino_id"));
                v.setDestino(d);
                lista.add(v);
            }
        } catch (SQLException e) {
            throw new ConexionException("Error al obtener todos los viajes", e);
        }
        return lista;
    }

    @Override
    public List<Viaje> obtenerViajesAsignados(int choferId) throws Exception {
        List<Viaje> lista = new ArrayList<>();
        String sql = "SELECT * FROM Viaje WHERE chofer_id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, choferId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Viaje v = new Viaje();
                    v.setId(rs.getInt("id"));
                    v.setDistancia(rs.getInt("distancia_km"));
                    v.setTiempoEstimadoDias(rs.getDouble("tiempo_estimado_dias"));
                    v.setTanquesALlenar(rs.getInt("tanques_a_llenar"));
                    v.setEstado(rs.getString("estado"));
                    //solo ids
                    Camion cam = new Camion();
                    cam.setId(rs.getInt("camion_id"));
                    v.setCamion(cam);
                    Destino o = new Destino();
                    o.setId(rs.getInt("origen_id"));
                    v.setOrigen(o);
                    Destino d = new Destino();
                    d.setId(rs.getInt("destino_id"));
                    v.setDestino(d);
                    lista.add(v);
                }
            }
        } catch (SQLException e) {
            throw new ConexionException("Error al obtener viajes asignados", e);
        }
        return lista;
    }
}
