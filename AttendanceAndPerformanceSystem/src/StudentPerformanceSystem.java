public class StudentPerformanceSystem {
    public static void main(String[] args) {
        StudentDAO studentDAO = new StudentDAO();
        SubjectDAO subjectDAO = new SubjectDAO();
        AttendanceDAO attendanceDAO = new AttendanceDAO();
        GradeDAO gradeDAO = new GradeDAO();

        Student student1 = new Student(0, "John Doe", "john@example.com");
        studentDAO.addStudent(student1);

        Subject subject1 = new Subject(0, "Mathematics");
        subjectDAO.addSubject(subject1);

        attendanceDAO.markAttendance(1, 1, "Present");

        gradeDAO.assignGrade(1, 1, "A");

        studentDAO.getAllStudents();
        subjectDAO.getAllSubjects();
        attendanceDAO.getAttendance(1);
        gradeDAO.getGrades(1);
    }
}
