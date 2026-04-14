import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Progress {

    public void addProgress(int studentId, int courseId, int completion) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO progress(student_id, course_id, completion) VALUES(?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, studentId);
            ps.setInt(2, courseId);
            ps.setInt(3, completion);

            ps.executeUpdate();

            System.out.println("Progress Added!");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void viewProgress() {
        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM progress";
            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println(
                    "Student ID: " + rs.getInt("student_id") +
                    ", Course ID: " + rs.getInt("course_id") +
                    ", Completion: " + rs.getInt("completion") + "%"
                );
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}