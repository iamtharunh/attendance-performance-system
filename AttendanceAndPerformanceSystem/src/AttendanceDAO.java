import java.sql.*;
import java.time.LocalDate;

public class AttendanceDAO {
    public void markAttendance(int studentId, int subjectId, String status) {
        String query = "INSERT INTO Attendance (student_id, subject_id, date, status) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, studentId);
            stmt.setInt(2, subjectId);
            stmt.setDate(3, Date.valueOf(LocalDate.now()));
            stmt.setString(4, status);
            stmt.executeUpdate();
            System.out.println("Attendance marked successfully.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void getAttendance(int studentId) {
        String query = "SELECT * FROM Attendance WHERE student_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, studentId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                System.out.println("Date: " + rs.getDate("date") + ", Status: " + rs.getString("status"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
