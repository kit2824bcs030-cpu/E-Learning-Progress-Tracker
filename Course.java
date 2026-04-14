import java.sql.Connection;
import java.sql.PreparedStatement;

public class Course {
    public void addCourse(String courseName) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO course(course_name) VALUES(?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, courseName);
            ps.executeUpdate();

            System.out.println("Course Added!");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}