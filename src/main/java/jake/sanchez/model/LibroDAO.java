package jake.sanchez.model;

import jake.sanchez.util.ConexionDB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LibroDAO {
    public List<Libro> listar() throws SQLException {
        String sql = "SELECT id, titulo, autor, categoria, anio, stock FROM libros ORDER BY id";
        List<Libro> libros = new ArrayList<>();

        try (Connection conexion = ConexionDB.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {
            while (resultado.next()) {
                libros.add(new Libro(
                        resultado.getInt("id"),
                        resultado.getString("titulo"),
                        resultado.getString("autor"),
                        resultado.getString("categoria"),
                        resultado.getInt("anio"),
                        resultado.getInt("stock")
                ));
            }
        }
        return libros;
    }

    public void insertar(Libro libro) throws SQLException {
        String sql = "INSERT INTO libros (titulo, autor, categoria, anio, stock) VALUES (?, ?, ?, ?, ?)";
        try (Connection conexion = ConexionDB.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setString(1, libro.getTitulo());
            sentencia.setString(2, libro.getAutor());
            sentencia.setString(3, libro.getCategoria());
            sentencia.setInt(4, libro.getAnio());
            sentencia.setInt(5, libro.getStock());
            sentencia.executeUpdate();
        }
    }

    public void actualizar(Libro libro) throws SQLException {
        String sql = "UPDATE libros SET titulo = ?, autor = ?, categoria = ?, anio = ?, stock = ? WHERE id = ?";
        try (Connection conexion = ConexionDB.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setString(1, libro.getTitulo());
            sentencia.setString(2, libro.getAutor());
            sentencia.setString(3, libro.getCategoria());
            sentencia.setInt(4, libro.getAnio());
            sentencia.setInt(5, libro.getStock());
            sentencia.setInt(6, libro.getId());
            sentencia.executeUpdate();
        }
    }

    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM libros WHERE id = ?";
        try (Connection conexion = ConexionDB.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, id);
            sentencia.executeUpdate();
        }
    }
}
