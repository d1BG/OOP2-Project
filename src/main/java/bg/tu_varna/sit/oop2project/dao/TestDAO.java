package bg.tu_varna.sit.oop2project.dao;

import bg.tu_varna.sit.oop2project.db.DatabaseConnection;
import bg.tu_varna.sit.oop2project.models.TestObj;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TestDAO {
    public List<TestObj> findAll() {
        List<TestObj> developers = new ArrayList<>();

        String sql = "SELECT id, name FROM test";

        try (Connection connection = DatabaseConnection.getConnection();
             Statement statement = connection.createStatement();
             ResultSet rs = statement.executeQuery(sql)) {

            while (rs.next()) {
                Long id = rs.getLong("id");
                String name = rs.getString("name");

                developers.add(new TestObj(id, name));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Грешка при зареждане на разработчиците.", e);
        }

        return developers;
    }

    public TestObj save(TestObj testObj) {
        String sql = "INSERT INTO test(name) VALUES (?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, testObj.getName());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    testObj.setId(rs.getLong(1));
                }
            }

            return testObj;
        } catch (SQLException e) {
            throw new RuntimeException("Грешка при запис на разработчик.", e);
        }
    }
}
