package edu.usal.dao.implementacion;

import edu.usal.dao.interfaces.IChoferDAO;
import edu.usal.dominio.CategoriaChofer;
import edu.usal.dominio.Chofer;
import edu.usal.dominio.Usuario;
import edu.usal.excepciones.ConexionException;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**SOLO EN ESTA USE EL CALLABLE STATEMENT*/
public class ChoferDAOImp implements IChoferDAO {

    private static ChoferDAOImp instancia;
    private Connection connection;

    private ChoferDAOImp() {}

    public static ChoferDAOImp getInstance() {
        if (instancia == null) instancia = new ChoferDAOImp();
        return instancia;
    }

    public void setConnection(Connection connection) {
        this.connection = connection;
    }

    @Override
    public boolean agregar(Chofer chofer) throws Exception {
        String sql = "INSERT INTO Chofer (dni, nombre, apellido, fecha_nacimiento, categoria_id, telefono, usuario_id) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, chofer.getDni());
            ps.setString(2, chofer.getNombre());
            ps.setString(3, chofer.getApellido());
            ps.setDate(4, Date.valueOf(chofer.getFechaNacimiento()));
            ps.setInt(5, chofer.getCategoria().getId());
            ps.setString(6, chofer.getTelefono());
            ps.setInt(7, chofer.getUsuario().getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new ConexionException("Error al agregar chofer", e);
        }
    }

    @Override
    public boolean eliminar(Chofer chofer) throws Exception {
        String sql = "DELETE FROM Chofer WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, chofer.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new ConexionException("Error al eliminar chofer", e);
        }
    }

    @Override
    public boolean actualizar(Chofer chofer) throws Exception {
        String sql = "UPDATE Chofer SET nombre=?, apellido=?, telefono=?, categoria_id=? WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, chofer.getNombre());
            ps.setString(2, chofer.getApellido());
            ps.setString(3, chofer.getTelefono());
            ps.setInt(4, chofer.getCategoria().getId());
            ps.setInt(5, chofer.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new ConexionException("Error al actualizar chofer", e);
        }
    }


    @Override
    public Chofer buscarPorId(int id) throws Exception {
        String sql = "SELECT c.id, c.dni, c.nombre, c.apellido, c.fecha_nacimiento, c.telefono, " +
                "cat.id AS categoria_id, cat.nombre AS categoria_nombre, cat.toneladas_maximas, " +
                "u.id AS usuario_id, u.username, u.password, u.perfil " +
                "FROM Chofer c " +
                "JOIN CategoriaChofer cat ON c.categoria_id = cat.id " +
                "JOIN Usuario u ON c.usuario_id = u.id " +
                "WHERE c.id = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    CategoriaChofer categoria = new CategoriaChofer(
                            rs.getInt("categoria_id"),
                            rs.getString("categoria_nombre"),
                            rs.getDouble("toneladas_maximas")
                    );
                    Usuario usuario = new Usuario(
                            rs.getInt("usuario_id"),
                            rs.getString("username"),
                            rs.getString("password"),
                            rs.getString("perfil")
                    );
                    return new Chofer(
                            rs.getInt("id"),
                            rs.getString("dni"),
                            rs.getString("nombre"),
                            rs.getString("apellido"),
                            rs.getDate("fecha_nacimiento").toLocalDate(),
                            categoria,
                            rs.getString("telefono"),
                            usuario
                    );
                }
            }
            return null;
        } catch (SQLException e) {
            throw new ConexionException("Error al buscar chofer por ID", e);
        }
    }

    @Override
    public Chofer buscarPorDNI(String dni) throws Exception {
        String call = "{CALL obtenerChoferPorDni(?)}"; // uso del callableStatement
        try (CallableStatement cs = connection.prepareCall(call)) {
            cs.setString(1, dni);
            try (ResultSet rs = cs.executeQuery()) {
                if (rs.next()) {
                    CategoriaChofer categoria = new CategoriaChofer(
                            rs.getInt("categoria_id"),
                            rs.getString("categoria_nombre"),
                            rs.getDouble("toneladas_maximas")
                    );
                    Usuario usuario = new Usuario(
                            rs.getInt("usuario_id"),
                            rs.getString("usuario_username"),
                            rs.getString("password"),
                            rs.getString("usuario_perfil")
                    );
                    return new Chofer(
                            rs.getInt("id"),
                            rs.getString("dni"),
                            rs.getString("nombre"),
                            rs.getString("apellido"),
                            rs.getDate("fecha_nacimiento").toLocalDate(),
                            categoria,
                            rs.getString("telefono"),
                            usuario
                    );
                }
            }
            return null;
        } catch (SQLException e) {
            throw new ConexionException("Error al buscar chofer por DNI", e);
        }
    }



    @Override
    public List<Chofer> obtenerTodos() throws Exception {
        List<Chofer> lista = new ArrayList<>();
        String sql = "SELECT c.id, c.dni, c.nombre, c.apellido, c.fecha_nacimiento, c.telefono, " +
                "cat.id AS categoria_id, cat.nombre AS categoria_nombre, cat.toneladas_maximas, " +
                "u.id AS usuario_id, u.username, u.password, u.perfil " +
                "FROM Chofer c " +
                "JOIN CategoriaChofer cat ON c.categoria_id = cat.id " +
                "JOIN Usuario u ON c.usuario_id = u.id";

        try (Statement st = connection.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                CategoriaChofer categoria = new CategoriaChofer(
                        rs.getInt("categoria_id"),
                        rs.getString("categoria_nombre"),
                        rs.getDouble("toneladas_maximas")
                );
                Usuario usuario = new Usuario(
                        rs.getInt("usuario_id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("perfil")
                );
                lista.add(new Chofer(
                        rs.getInt("id"),
                        rs.getString("dni"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getDate("fecha_nacimiento").toLocalDate(),
                        categoria,
                        rs.getString("telefono"),
                        usuario
                ));
            }
        } catch (SQLException e) {
            throw new ConexionException("Error al obtener todos los choferes", e);
        }
        return lista;
    }
}