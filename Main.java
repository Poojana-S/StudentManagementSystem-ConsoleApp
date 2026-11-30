import java.util.*;

public class Main{
    public static void main(String args[]){
        ArrayList<Student> students = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int id=sc.nextInt();
        sc.nextLine();
        String name=sc.nextLine();
        String email=sc.nextLine();
        String department=sc.nextLine();
        double marks=sc.nextDouble();
        Student s1 = new Student(id,name,email,department,marks);
        students.add(s1);
        for(Student student : students){
            System.out.println("Id: " + student.getId());
            System.out.println("Name: " + student.getName());
            System.out.println("Email: " + student.getEmail());
            System.out.println("Department: " + student.getDepartment());
            System.out.println("Marks: " + student.getMarks());
            System.out.println();
        }
    }
}