package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SpecialiteDao {
    private final String url = "jdbc:mysql://localhost:3306/tp_specialite?useSSL=false&serverTimezone=UTC";
    private final String user = "root";
    private final String pass = ""; // mets ton mot de passe si nécessaire

    public SpecialiteDao() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Driver JDBC non trouvé", e);
        }
    }

    public Specialite getById(int id) {
        String sql = "SELECT * FROM specialite WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(url, user, pass);
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Specialite(rs.getInt("id"), rs.getString("nom"),
                            rs.getString("description"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Ajoute et renvoie l'objet avec id renseigné
    public Specialite add(Specialite specialite) {
        String sql = "INSERT INTO specialite (nom, description) VALUES (?, ?)";
        try (Connection conn = DriverManager.getConnection(url, user, pass);
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, specialite.getNom());
            ps.setString(2, specialite.getDescription());
            int affected = ps.executeUpdate();
            if (affected == 0) {
                throw new SQLException("Insertion échouée, aucune ligne affectée.");
            }
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    specialite.setId(keys.getInt(1));
                }
            }
            return specialite;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void update(Specialite specialite) {
        String sql = "UPDATE specialite SET nom = ?, description = ? WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(url, user, pass);
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, specialite.getNom());
            ps.setString(2, specialite.getDescription());
            ps.setInt(3, specialite.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void delete(int id) {
        String sql = "DELETE FROM specialite WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(url, user, pass);
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Lister toutes les spécialités
    public List<Specialite> listAll() {
        List<Specialite> liste = new ArrayList<>();
        String sql = "SELECT * FROM specialite ORDER BY id";
        try (Connection conn = DriverManager.getConnection(url, user, pass);
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                liste.add(new Specialite(rs.getInt("id"), rs.getString("nom"),
                        rs.getString("description")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return liste;
    }
}
