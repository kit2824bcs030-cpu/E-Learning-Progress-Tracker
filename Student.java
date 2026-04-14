import java.sql.Connection;
import java.sql.PreparedStatement;

public class Student {
    public void addStudent(String name) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO student(name) VALUES(?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, name);
            ps.executeUpdate();

            System.out.println("Student Added!");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}