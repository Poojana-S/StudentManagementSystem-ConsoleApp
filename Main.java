public class Main{
    public static void main(String args[]){
        Student s = new Student(101,"Arun","Arun@gmail.com","CSE",95.85);
        System.out.println("Student Id: " + s.getId());
        System.out.println("Student Name: " + s.getName());
        System.out.println("Student Email:" + s.getEmail());
        System.out.println("Student Department: " + s.getDepartment());
        System.out.println("Student Marks: " + s.getMarks());
    }
}