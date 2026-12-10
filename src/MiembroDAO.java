import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MiembroDAO {

    // CREATE
    public void crearMiembro(Miembro miembro) {
        String sql = "INSERT INTO miembros (nombre, plan) VALUES (?, ?)";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, miembro.getNombre());
            stmt.setString(2, miembro.getPlan());
            stmt.executeUpdate();
            System.out.println("Miembro registrado.");
        } catch (SQLException e) {
            System.out.println("Error al crear: " + e.getMessage());
        }
    }

    // READ
    public List<Miembro> listarMiembros() {
        List<Miembro> lista = new ArrayList<>();
        String sql = "SELECT id, nombre, plan FROM miembros";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                lista.add(new Miembro(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("plan")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar: " + e.getMessage());
        }
        return lista;
    }

    // UPDATE
    public void actualizarPlan(int id, String nuevoPlan) {
        String sql = "UPDATE miembros SET plan = ? WHERE id = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nuevoPlan);
            stmt.setInt(2, id);
            stmt.executeUpdate();
            System.out.println("Plan actualizado.");
        } catch (SQLException e) {
            System.out.println("Error al actualizar: " + e.getMessage());
        }
    }

    // DELETE
    public void eliminarMiembro(int id) {
        String sql = "DELETE FROM miembros WHERE id = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
            System.out.println("Miembro eliminado.");
        } catch (SQLException e) {
            System.out.println("Error al eliminar: " + e.getMessage());
        }
    }
}