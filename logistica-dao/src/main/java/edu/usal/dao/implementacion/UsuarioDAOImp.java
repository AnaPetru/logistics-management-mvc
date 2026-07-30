package edu.usal.dao.implementacion;

import edu.usal.dao.interfaces.IUsuarioDAO;
import edu.usal.dominio.Usuario;
import edu.usal.excepciones.ConexionException;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAOImp implements IUsuarioDAO {

    private static UsuarioDAOImp instancia;
    private Connection connection;

    private UsuarioDAOImp() {}

    public static UsuarioDAOImp getInstance() {
        if (instancia == null) instancia = new UsuarioDAOImp();
        return instancia;
    }

    public void setConnection(Connection connection) {
        this.connection = connection;
    }

    @Override
    public boolean agregar(Usuario usuario) throws Exception {
        String sql = "INSERT INTO Usuario (username, password, perfil) VALUES (?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, usuario.getUsername());
            ps.setString(2, usuario.getPassword());
            ps.setString(3, usuario.getPerfil());
            int filas = ps.executeUpdate();
            if (filas > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) usuario.setId(rs.getInt(1));
                }
                return true;
            }
            return false;
        } catch (SQLException e) {
            throw new ConexionException("Error al agregar usuario", e);
        }
    }

    @Override
    public boolean eliminar(Usuario usuario) throws Exception {
        String sql = "DELETE FROM Usuario WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, usuario.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new ConexionException("Error al eliminar usuario", e);
        }
    }

    @Override
    public boolean actualizar(Usuario usuario) throws Exception {
        String sql = "UPDATE Usuario SET username=?, password=?, perfil=? WHERE id=?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, usuario.getUsername());
            ps.setString(2, usuario.getPassword());
            ps.setString(3, usuario.getPerfil());
            ps.setInt(4, usuario.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new ConexionException("Error al actualizar usuario", e);
        }
    }

    @Override
    public Usuario buscarPorUsernameYPassword(String username, String password) throws Exception {
        String sql = "SELECT id, username, password, perfil FROM Usuario WHERE username=? AND password=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Usuario(
                            rs.getInt("id"),
                            rs.getString("username"),
                            rs.getString("password"),
                            rs.getString("perfil")
                    );
                }
            }
            return null;
        } catch (SQLException e) {
            throw new ConexionException("Error al buscar usuario por credenciales", e);
        }
    }

    @Override
    public Usuario buscarPorId(int id) throws Exception {
        String sql = "SELECT id, username, password, perfil FROM Usuario WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Usuario(
                            rs.getInt("id"),
                            rs.getString("username"),
                            rs.getString("password"),
                            rs.getString("perfil")
                    );
                }
            }
            return null;
        } catch (SQLException e) {
            throw new ConexionException("Error al buscar usuario por ID", e);
        }
    }

    @Override
    public List<Usuario> obtenerTodos() throws Exception {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT id, username, password, perfil FROM Usuario";
        try (Statement st = connection.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Usuario(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("perfil")
                ));
            }
        } catch (SQLException e) {
            throw new ConexionException("Error al obtener usuarios", e);
        }
        return lista;
    }
}
