import java.util.ArrayList;

public class Main{
    public static void main(String args[]){
        ArrayList<Student> students = new ArrayList<>();
        Student s1 = new Student(101,"Poojana","CSE","poojana@gmail.com",90);
        Student s2 = new Student(102,"Arun","ECE","arun@gmail.com",85);
        Student s3 = new Student(103,"Priya","IT","priya@gmail.com",95);
        students.add(s1);
        students.add(s2);
        students.add(s3);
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