import java.sql.*;

public class GradeDAO {
    public void assignGrade(int studentId, int subjectId, String grade) {
        String query = "INSERT INTO Grades (student_id, subject_id, grade) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, studentId);
            stmt.setInt(2, subjectId);
            stmt.setString(3, grade);
            stmt.executeUpdate();
            System.out.println("Grade assigned successfully.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void getGrades(int studentId) {
        String query = "SELECT * FROM Grades WHERE student_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, studentId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                System.out.println("Subject ID: " + rs.getInt("subject_id") + ", Grade: " + rs.getString("grade"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
