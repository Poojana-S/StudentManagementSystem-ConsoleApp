import java.sql.*;
import java.util.*;

public class TestFind{
    public static void main(String[] args){
        String sql = "SELECT * FROM Students WHERE id = ?";

        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);
        ) {
            System.out.print("Enter id: ");
            Scanner sc = new Scanner(System.in);
            int id = sc.nextInt();
            ps.setInt(1,id);
            try(ResultSet rs = ps.executeQuery()){
                if(rs.next()){
                    System.out.println("Student Id: " + rs.getInt("id"));
                    System.out.println("Student Name: " + rs.getString("name"));
                    System.out.println("Student Email: " + rs.getString("email"));
                    System.out.println("Student Department: " + rs.getString("department"));
                    System.out.println("Student Marks: " + rs.getDouble("marks"));
                }
                else{
                    System.out.println("Student not found");
                }
            }
        }

        catch (Exception e){
            e.printStackTrace();
        }
    }
}