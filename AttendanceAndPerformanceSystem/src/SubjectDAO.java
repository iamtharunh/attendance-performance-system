import java.sql.*;

public class SubjectDAO {
    public void addSubject(Subject subject) {
        String query = "INSERT INTO Subjects (name) VALUES (?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, subject.getName());
            stmt.executeUpdate();
            System.out.println("Subject added successfully.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void getAllSubjects() {
        String query = "SELECT * FROM Subjects";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("subject_id") + ", Name: " + rs.getString("name"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
