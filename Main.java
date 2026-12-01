import java.util.*;
import java.sql.*;

public class Main{
    public static void main(String args[]) throws SQLException {
        StudentDAO dao = new StudentDAO();
        Scanner sc = new Scanner(System.in);

        boolean running = true;
        while(running){
            System.out.println();
            System.out.println("Student Management System");
            System.out.println("1. Add Student");
            System.out.println("2. View All Student");
            System.out.println("3. Find Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            if(!sc.hasNextInt()){
                System.out.println("Invalid Choice");
                sc.next();
                continue;
            }
            int choice = sc.nextInt();
            switch (choice){
                case 1:
                    addStudents(dao,sc);
                    break;
                
                case 2:
                    getStudents(dao,sc);
                    break;

                case 3:
                    getStudentsId(dao,sc);
                    break;

                case 4:
                    updateStudents(dao,sc);
                    break;

                case 5:
                    deleteStudents(dao,sc);
                    break;

                case 6:
                    running = false;
                    break;
                
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }

    public static void displayStudents(Student student){
        System.out.println("Id: " + student.getId());
        System.out.println("Name: " + student.getName());
        System.out.println("Email: " + student.getEmail());
        System.out.println("Department: " + student.getDepartment());
        System.out.println("Marks: " + student.getMarks());
        System.out.println();
    }

    public static void addStudents(StudentDAO dao, Scanner sc) throws SQLException {
        System.out.println();
        System.out.println("Add Student");
        System.out.println("Enter Student Id: ");
        int id=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Student Name: ");
        String name=sc.nextLine();
        System.out.println("Enter Student Email: ");
        String email=sc.nextLine();                    
        System.out.println("Enter Student Department: ");
        String department=sc.nextLine();
        department=department.toUpperCase();
        System.out.println("Enter Student Marks: ");
        double marks=sc.nextDouble();
        Student s1 = new Student(id,name,email,department,marks);
        boolean successIns = dao.addStudent(s1);
        if(successIns){
            System.out.println("Student added successfully");
        }   
    }

    public static void getStudents(StudentDAO dao, Scanner sc) throws SQLException {
        System.out.println();
        List<Student> students = dao.getAllStudents();
        if(students.isEmpty()){
            System.out.println("No students found");
        }
        else{
            System.out.println("View all students");
            for(Student student : students){
                displayStudents(student);
            }
        }
    }

    public static void getStudentsId(StudentDAO dao, Scanner sc) throws SQLException {
        System.out.println();
        System.out.println("Find the student");
        System.out.print("Enter student id: ");
        int idView=sc.nextInt();
        Student student = dao.getStudentById(idView);
        if(student == null){
            System.out.println("Student not found");
        }
        else{
            displayStudents(student);       
        }
    }

    public static void updateStudents(StudentDAO dao, Scanner sc) throws SQLException {
        System.out.println();
        System.out.println("Update Student");
        System.out.print("Enter student id: ");
        int idUpd = sc.nextInt();
        System.out.print("Enter marks: ");
        double marksUpd = sc.nextDouble();
        boolean successUpd = dao.updateStudent(idUpd,marksUpd);
        if(successUpd){
            System.out.println("Student updated successfully");
        }
        else{
            System.out.println("Student not found");
        }
    }

    public static void deleteStudents(StudentDAO dao, Scanner sc) throws SQLException {
        System.out.println();
        System.out.println("Delete student");
        System.out.print("Enter student id: ");
        int idDel = sc.nextInt();
        boolean successDel = dao.deleteStudent(idDel);
        if(successDel){
            System.out.println("Student deleted successfully");
        }
        else{
            System.out.println("Student not found");
        }
    }
    

}