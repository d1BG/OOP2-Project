package bg.tu_varna.sit.oop2project.dao;

import bg.tu_varna.sit.oop2project.db.DatabaseConnection;
import bg.tu_varna.sit.oop2project.models.User;

import java.sql.*;

public class UserDAO {
    public User save(User user) {
        String sql = "INSERT INTO USERS(first_name, last_name, phone, role_id, username, password_hash) VALUES (?,?,?,?,?,?)";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, user.getFirstName());
            ps.setString(2, user.getLastName());
            ps.setString(3, user.getPhone());
            ps.setLong(4, user.getRoleId());
            ps.setString(5, user.getUsername());
            ps.setString(6, user.getPassword()); // must be a hash

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    user.setId(rs.getLong(1));
                }
            }

            return user;
        } catch (SQLException e) {
            throw new RuntimeException("Грешка при запис на потребителя.", e);
        }
    }
}
