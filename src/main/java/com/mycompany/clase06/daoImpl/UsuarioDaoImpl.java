
package com.mycompany.clase06.daoImpl;

import com.mycompany.clase06.config.ConexionMariaDB;
import com.mycompany.clase06.dao.UsuarioDao;
import com.mycompany.clase06.entity.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Docente
 */
public class UsuarioDaoImpl implements UsuarioDao{

    @Override
   public boolean create(Usuario usuario) throws SQLException {
        String sql = "INSERT INTO usuario (nombre, email) VALUES (?, ?)";
        try (Connection con = ConexionMariaDB.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getEmail());
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean update(Usuario t) throws SQLException{
        String sql = "UPDATE usuario SET nombre = ?, email = ? WHERE id = ?";

        try (Connection con = ConexionMariaDB.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, t.getNombre());
            ps.setString(2, t.getEmail());
            ps.setInt(3, t.getId());
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean delete(int id) throws SQLException{
        String sql = "DELETE FROM usuario WHERE id = ?";

        try (Connection con = ConexionMariaDB.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public Usuario read(int id) throws SQLException{
        Usuario usuario = null;
        String sql = "SELECT * FROM usuario WHERE id = ?";

        try (Connection con = ConexionMariaDB.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    usuario = new Usuario();
                    usuario.setId(rs.getInt("id"));
                    usuario.setNombre(rs.getString("nombre"));
                    usuario.setEmail(rs.getString("email"));
                }
            }
        }
        return usuario;
    }

    @Override
    public List<Usuario> readAll() throws SQLException{
         List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT * FROM usuario";

        try (Connection con = ConexionMariaDB.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Usuario u = new Usuario();
                u.setId(rs.getInt("id"));
                u.setNombre(rs.getString("nombre"));
                u.setEmail(rs.getString("email"));
                lista.add(u);
            }
        }
        return lista;
    }
}
