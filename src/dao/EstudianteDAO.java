package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.Estudiante;
import util.ConexionBD;

public class EstudianteDAO {

    // Registrar estudiante
    public boolean registrarEstudiante(Estudiante estudiante) {
        String sql = "INSERT INTO estudiantes (nombre, apellido, tipo_documento, documento, telefono, correo, grado) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexionBD.obtenerConexion();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, estudiante.getNombre());
            stmt.setString(2, estudiante.getApellido());
            stmt.setString(3, estudiante.getTipoDocumento());
            stmt.setString(4, estudiante.getDocumento());
            stmt.setString(5, estudiante.getTelefono());
            stmt.setString(6, estudiante.getCorreo());
            stmt.setString(7, estudiante.getGrado());

            stmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("❌ Error al registrar estudiante: " + e.getMessage());
            return false;
        }
    }

    // Listar todos los estudiantes
    public List<Estudiante> listarEstudiantes() {
        List<Estudiante> lista = new ArrayList<>();

        String sql = "SELECT * FROM estudiantes";

        try (Connection conn = ConexionBD.obtenerConexion();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Estudiante est = new Estudiante(
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("tipo_documento"),
                        rs.getString("documento"),
                        rs.getString("telefono"),
                        rs.getString("correo"),
                        rs.getString("grado"));
                lista.add(est);
            }

        } catch (SQLException e) {
            System.out.println("❌ Error al listar estudiantes: " + e.getMessage());
        }

        return lista;
    }

    // Obtener un estudiante por documento
    public Estudiante obtenerEstudiantePorDocumento(String documento) {
        Estudiante estudiante = null;

        String sql = "SELECT * FROM estudiantes WHERE documento = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, documento);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                estudiante = new Estudiante();
                estudiante.setDocumento(rs.getString("documento"));
                estudiante.setNombre(rs.getString("nombre"));
                estudiante.setApellido(rs.getString("apellido"));
                estudiante.setTipoDocumento(rs.getString("tipo_documento"));
                estudiante.setTelefono(rs.getString("telefono"));
                estudiante.setCorreo(rs.getString("correo"));
                estudiante.setGrado(rs.getString("grado"));
            }

            rs.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return estudiante;
    }

    // Actualizar estudiante
    public boolean actualizarEstudiante(Estudiante estudiante) {
        String sql = "UPDATE estudiantes SET nombre = ?, apellido = ?, tipo_documento = ?, telefono = ?, correo = ?, grado = ? "
                +
                "WHERE documento = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, estudiante.getNombre());
            stmt.setString(2, estudiante.getApellido());
            stmt.setString(3, estudiante.getTipoDocumento());
            stmt.setString(4, estudiante.getTelefono());
            stmt.setString(5, estudiante.getCorreo());
            stmt.setString(6, estudiante.getGrado());
            stmt.setString(7, estudiante.getDocumento()); // Documento en el WHERE

            int filasAfectadas = stmt.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.out.println("❌ Error al actualizar estudiante: " + e.getMessage());
            return false;
        }
    }

}
