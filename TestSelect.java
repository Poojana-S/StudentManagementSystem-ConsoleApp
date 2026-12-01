import java.sql.*;

public class TestSelect{

    public static void main(String args[]){
        String sql = "SELECT * FROM Students";

        try(
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
        ) {
            while(rs.next()){
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String email = rs.getString("email");
                String department = rs.getString("department");
                double marks = rs.getDouble("marks");

                System.out.println("Student Id: " + id);
                System.out.println("Student Name: " + name);
                System.out.println("Student Email: " + email);
                System.out.println("Student Department: " + department);
                System.out.println("Student Marks: " + marks);
                System.out.println();
            }
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }
}