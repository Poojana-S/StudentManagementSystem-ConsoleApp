import java.sql.*;
import java.util.*;

public class TestInsert{
    public static void main(String args[]){
        String sql = "INSERT INTO Students VALUES(?,?,?,?,?)";

        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);
        ) {
            System.out.println("Enter Student Details");
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter Student Id: ");
            int id=sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Student Email: ");
            String email = sc.nextLine();
            System.out.print("Enter Student Department: ");
            String department = sc.nextLine();
            System.out.print("Enter Student Marks: ");
            double marks = sc.nextDouble();

            ps.setInt(1,id);
            ps.setString(2,name);
            ps.setString(3,email);
            ps.setString(4,department);
            ps.setDouble(5,marks);

            int rows = ps.executeUpdate();

            if(rows > 0){
                System.out.println("Student added successfully");
            }
        }

        catch (Exception e){
            e.printStackTrace();
        }

    }
}