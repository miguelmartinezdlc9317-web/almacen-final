package com.almacenfinal.dao;

import com.almacenfinal.conexion.Conexion;
import com.almacenfinal.modelo.Usuario;
import com.almacenfinal.seguridad.PasswordUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    // Registrar un usuario
    public boolean registrar(Usuario usuario) throws SQLException {

        String sql = """
            INSERT INTO dbo.usuarios
            (UserName, Nombre, Apellido, Telefono,
             Email, [Password], created_at)
            VALUES (?, ?, ?, ?, ?, ?, SYSDATETIME())
            """;

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, usuario.getUserName());
            ps.setString(2, usuario.getNombre());
            ps.setString(3, usuario.getApellido());
            ps.setString(4, usuario.getTelefono());
            ps.setString(5, usuario.getEmail());
            ps.setString(6, usuario.getPasswordHash());

            return ps.executeUpdate() > 0;
        }
    }

    // Iniciar sesión
    public Usuario iniciarSesion(String userName, String password)
            throws SQLException, GeneralSecurityException {

        String sql = """
            SELECT idUser, UserName, Nombre, Apellido,
                   Telefono, Email, [Password]
            FROM dbo.usuarios
            WHERE UserName = ?
            """;

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, userName);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    String hash = rs.getString("Password");

                    if (!PasswordUtil.verificar(password, hash)) {
                        return null;
                    }

                    Usuario usuario = new Usuario();

                    usuario.setIdUser(rs.getInt("idUser"));
                    usuario.setUserName(rs.getString("UserName"));
                    usuario.setNombre(rs.getString("Nombre"));
                    usuario.setApellido(rs.getString("Apellido"));
                    usuario.setTelefono(rs.getString("Telefono"));
                    usuario.setEmail(rs.getString("Email"));

                    return usuario;
                }
            }
        }

        return null;
    }

    // Obtener todos los usuarios
    public List<Usuario> listar() throws SQLException {

        List<Usuario> usuarios = new ArrayList<>();

        String sql = """
            SELECT idUser, UserName, Nombre, Apellido,
                   Telefono, Email
            FROM dbo.usuarios
            ORDER BY idUser DESC
            """;

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Usuario usuario = new Usuario();

                usuario.setIdUser(rs.getInt("idUser"));
                usuario.setUserName(rs.getString("UserName"));
                usuario.setNombre(rs.getString("Nombre"));
                usuario.setApellido(rs.getString("Apellido"));
                usuario.setTelefono(rs.getString("Telefono"));
                usuario.setEmail(rs.getString("Email"));

                usuarios.add(usuario);
            }
        }

        return usuarios;
    }

    // Actualizar usuario
    public boolean actualizar(Usuario usuario) throws SQLException {

        String sql = """
            UPDATE dbo.usuarios
            SET UserName = ?, Nombre = ?, Apellido = ?,
                Telefono = ?, Email = ?
            WHERE idUser = ?
            """;

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, usuario.getUserName());
            ps.setString(2, usuario.getNombre());
            ps.setString(3, usuario.getApellido());
            ps.setString(4, usuario.getTelefono());
            ps.setString(5, usuario.getEmail());
            ps.setInt(6, usuario.getIdUser());

            return ps.executeUpdate() > 0;
        }
    }

    // Eliminar usuario
    public boolean eliminar(int idUser) throws SQLException {

        String sql = "DELETE FROM dbo.usuarios WHERE idUser = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idUser);

            return ps.executeUpdate() > 0;
        }
    }
}
