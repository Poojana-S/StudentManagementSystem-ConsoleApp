import java.sql.*;
import java.util.*;

public class StudentDAO{
    public boolean addStudent(Student student) throws SQLException {
        String SQL = "INSERT INTO Students VALUES(?,?,?,?,?)";

        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(SQL);
        ) {
            ps.setInt(1,student.getId());
            ps.setString(2,student.getName());
            ps.setString(3,student.getEmail());
            ps.setString(4,student.getDepartment());
            ps.setDouble(5,student.getMarks());

            int rows = ps.executeUpdate();
            return rows > 0;
        }

        catch (SQLException e){
            if(e.getErrorCode() == 1062){
                System.out.println("Student Id already exists");
            }
            else{
                System.out.println("Data Base Error");
            }
            return false;
        }
        
    }

    public List<Student> getAllStudents() throws SQLException {
        ArrayList<Student> students = new ArrayList<>();
        String SQL = "SELECT * FROM Students";
        try(
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(SQL);
            ResultSet rs = ps.executeQuery();
        ) {
            while(rs.next()){
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String email = rs.getString("email");
                String department = rs.getString("department");
                double marks = rs.getDouble("marks");

                Student student = new Student(id,name,email,department,marks);

                students.add(student);
            }
        }
        return students;
    }

    public Student getStudentById(int idView) throws SQLException {
        String SQL = "SELECT * FROM Students WHERE id = ?";

        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(SQL);
        ) {
            ps.setInt(1,idView);
            try(ResultSet rs = ps.executeQuery()){
                if(rs.next()){
                    int id = rs.getInt("id");
                    String name = rs.getString("name");
                    String email = rs.getString("email");
                    String department = rs.getString("department");
                    double marks = rs.getDouble("marks");
                    return new Student(id,name,email,department,marks);
                }
            }
        }

        catch (Exception e){
            e.printStackTrace();
        }

        return null;
    }

    public boolean updateStudent(int idUpd, double marksUpd) throws SQLException {
        String SQL = "UPDATE Students SET marks = ? WHERE id = ?";

        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(SQL);
        ) {
            ps.setDouble(1,marksUpd);
            ps.setInt(2,idUpd);
            int rows = ps.executeUpdate();
            return rows > 0;
        }

        catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteStudent(int idDel) throws SQLException {
        String SQL = "DELETE FROM Students WHERE id = ?";

        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(SQL);
        ) {
            ps.setInt(1,idDel);
            int rows = ps.executeUpdate();
            return rows > 0;
        }

        catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

}