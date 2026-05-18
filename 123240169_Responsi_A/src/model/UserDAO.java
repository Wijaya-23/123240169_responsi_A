/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import util.DatabaseConnection;
import java.sql.*;

/**
 *
 * @author Lab Informatika
 */
public class UserDAO {
    public User login(String username, String password) {
        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";

        try (Connection      conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapUser(rs);

        } catch (SQLException e) {
            System.err.println("[UserDAO] login error: " + e.getMessage());
        }
        return null;
    }

    // ══════════════════════════════════════════════════════════
    //  REGISTER
    // ══════════════════════════════════════════════════════════

   
    public boolean register(User user) {
        if (isUsernameExists(user.getUsername())) {
            throw new RuntimeException(
                "Username '" + user.getUsername() + "' sudah digunakan. Pilih username lain."
            );
        }

        String sql = "INSERT INTO users (nama_lengkap, username, password) VALUES (?, ?, ?)";

        try (Connection      conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, user.getNamaLengkap());
            ps.setString(2, user.getUsername());
            ps.setString(3, user.getPassword());

            if (ps.executeUpdate() > 0) {
                ResultSet keys = ps.getGeneratedKeys();
                if (keys.next()) user.setId(keys.getInt(1));
                return true;
            }
        } catch (SQLException e) {
            System.err.println("[UserDAO] register error: " + e.getMessage());
        }
        return false;
    }

    // ══════════════════════════════════════════════════════════
    //  HELPER
    // ══════════════════════════════════════════════════════════

    
    public boolean isUsernameExists(String username) {
        String sql = "SELECT COUNT(*) FROM users WHERE username = ?";

        try (Connection      conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1) > 0;

        } catch (SQLException e) {
            System.err.println("[UserDAO] isUsernameExists error: " + e.getMessage());
        }
        return false;
    }

    // ══════════════════════════════════════════════════════════
    //  INISIALISASI TABEL
    // ══════════════════════════════════════════════════════════

  
    public static void initTable() {
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             Statement  stmt = conn.createStatement()) {

            stmt.executeUpdate(
                "CREATE TABLE IF NOT EXISTS users (" +
                "  id           INT AUTO_INCREMENT PRIMARY KEY," +
                "  nama_lengkap VARCHAR(100) NOT NULL," +
                "  username     VARCHAR(50)  NOT NULL UNIQUE," +
                "  password     VARCHAR(255) NOT NULL," +
                "  created_at   TIMESTAMP    DEFAULT CURRENT_TIMESTAMP" +
                ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb4"
            );

            System.out.println("[UserDAO] Tabel users siap.");

        } catch (SQLException e) {
            throw new RuntimeException("Gagal membuat tabel users: " + e.getMessage(), e);
        }
    }

    // ══════════════════════════════════════════════════════════
    //  MAPPING ResultSet → Objek
    // ══════════════════════════════════════════════════════════

    private User mapUser(ResultSet rs) throws SQLException {
        return new User(
            rs.getInt   ("id"),
            rs.getString("nama_lengkap"),
            rs.getString("username"),
            rs.getString("password")
        );
    }
}
