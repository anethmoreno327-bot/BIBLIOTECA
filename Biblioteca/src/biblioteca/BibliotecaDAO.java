/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteca;
import java.sql.*;
/**
 *
 * @author aneth
 */
public class BibliotecaDAO {

    public void agregarLibro(String titulo, String autor) {
        String sql = "INSERT INTO libros (titulo, autor) VALUES (?, ?)";

        try (Connection con = ConexionBD.conectar()) {

            if (con == null) {
                System.out.println("No hay conexión a la BD");
                return;
            }

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, titulo);
            ps.setString(2, autor);
            ps.executeUpdate();

            System.out.println("Libro agregado correctamente");

        } catch (Exception e) {
            System.out.println("Error al agregar: " + e.getMessage());
        }
    }

    public void eliminarLibro(String titulo) {
        String sql = "DELETE FROM libros WHERE titulo = ?";

        try (Connection con = ConexionBD.conectar()) {

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, titulo);
            ps.executeUpdate();

            System.out.println("Libro eliminado");

        } catch (Exception e) {
            System.out.println("Error al eliminar: " + e.getMessage());
        }
    }

    public void buscarLibro(String titulo) {
        String sql = "SELECT * FROM libros WHERE titulo = ?";

        try (Connection con = ConexionBD.conectar()) {

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, titulo);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println(rs.getInt("id") + " - " +
                                   rs.getString("titulo") + " - " +
                                   rs.getString("autor"));
            } else {
                System.out.println("No encontrado");
            }

        } catch (Exception e) {
            System.out.println("Error al buscar: " + e.getMessage());
        }
    }

    public void listarLibros() {
        String sql = "SELECT * FROM libros";

        try (Connection con = ConexionBD.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println(rs.getInt("id") + " - " +
                                   rs.getString("titulo") + " - " +
                                   rs.getString("autor"));
            }

        } catch (Exception e) {
            System.out.println("Error al listar: " + e.getMessage());
        }
    }
}