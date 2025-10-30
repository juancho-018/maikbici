package repository;

import model.Bicicleta;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BicicletaRepository {
    private Connection conexion;

    public BicicletaRepository(Connection conexion) {
        this.conexion = conexion;
    }

    // Insertar nueva bicicleta
    public void insertarBicicleta(Bicicleta b) {
        String sql = "INSERT INTO bicicletas (marca, modelo, tipo, color, precio, cantidad, estado) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setString(1, b.getMarca());
            pstmt.setString(2, b.getModelo());
            pstmt.setString(3, b.getTipo());
            pstmt.setString(4, b.getColor());
            pstmt.setDouble(5, b.getPrecio());
            pstmt.setInt(6, b.getCantidad());
            pstmt.setString(7, b.getEstado());
            pstmt.executeUpdate();
            System.out.println("Bicicleta agregada correctamente.");
        } catch (SQLException e) {
            System.out.println("Error al agregar bicicleta: " + e.getMessage());
        }
    }

    // Listar todas las bicicletas
    public List<Bicicleta> listarBicicletas() {
        List<Bicicleta> lista = new ArrayList<>();
        String sql = "SELECT * FROM bicicletas";
        try (Statement stmt = conexion.createStatement();
            ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Bicicleta b = new Bicicleta(
                        rs.getInt("id"),
                        rs.getString("marca"),
                        rs.getString("modelo"),
                        rs.getString("tipo"),
                        rs.getString("color"),
                        rs.getDouble("precio"),
                        rs.getInt("cantidad"),
                        rs.getString("estado")
                );
                lista.add(b);
            }
        } catch (SQLException e) {
            System.out.println("Error al listar bicicletas: " + e.getMessage());
        }
        return lista;
    }

    // Buscar bicicleta por ID
    public Bicicleta buscarPorId(int id) {
        String sql = "SELECT * FROM bicicletas WHERE id = ?";
        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new Bicicleta(
                        rs.getInt("id"),
                        rs.getString("marca"),
                        rs.getString("modelo"),
                        rs.getString("tipo"),
                        rs.getString("color"),
                        rs.getDouble("precio"),
                        rs.getInt("cantidad"),
                        rs.getString("estado")
                );
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar bicicleta: " + e.getMessage());
        }
        return null;
    }

    public void eliminarBicicleta(int id) {
        String sql = "DELETE FROM bicicletas WHERE id = ?";
        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            int filas = pstmt.executeUpdate();
            if (filas > 0) System.out.println(" Bicicleta eliminada correctamente.");
            else System.out.println(" No se encontró ninguna bicicleta con ese ID.");
        } catch (SQLException e) {
            System.out.println(" Error al eliminar bicicleta: " + e.getMessage());
        }
    }
}
