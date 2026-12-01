import java.sql.*;
import java.util.*;

public class TestUpdate{
    public static void main(String[] args){
        String sql = "UPDATE Students SET marks = ? WHERE id = ?";

        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);
        ) {
            System.out.println("Update Student Details");
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter student id: ");
            int id = sc.nextInt();
            System.out.print("Enter marks to update: ");
            double marks = sc.nextDouble();
            ps.setInt(2,id);
            ps.setDouble(1,marks);

            int rows = ps.executeUpdate();
            if(rows > 0){
                System.out.println("Student updated successfully");
            }
            else {
                System.out.println("Student not found");
            }
        }

        catch (Exception e){
            e.printStackTrace();
        }

    }
}