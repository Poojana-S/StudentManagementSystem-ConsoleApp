import java.sql.*;
import java.util.*;

public class TestDelete{
    public static void main(String args[]){
        String sql = "DELETE FROM Students WHERE id = ?";

        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);
        ) {
            System.out.println("Delete Student Details");
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter id to delete: ");
            int id = sc.nextInt();
            ps.setInt(1,id);
            int rows = ps.executeUpdate();
            if(rows > 0){
                System.out.println("Student deleted sucessfully");
            }
            else{
                System.out.println("Student not found");
            }
        }

        catch (Exception e) {
            e.printStackTrace();
        }
    }
}