import java.util.*;

public class Main{
    public static void main(String args[]){
        ArrayList<Student> students = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        boolean running = true;
        while(running){
            System.out.println("Student Management System");
            System.out.println("1. Add Student");
            System.out.println("2. View All Student");
            System.out.println("3. Find Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            switch (choice){
                case 1:
                    System.out.println();
                    System.out.println("Add Student");
                    System.out.println("Enter Student Id: ");
                    int id=sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter Student Name: ");
                    String name=sc.nextLine();
                    System.out.println("Enter Student Email: ");
                    String department=sc.nextLine();                    
                    System.out.println("Enter Student Department: ");
                    String email=sc.nextLine();
                    System.out.println("Enter Student Marks: ");
                    double marks=sc.nextDouble();
                    Student s1 = new Student(id,name,email,department,marks);
                    students.add(s1);
                    System.out.println("Student added successfully");
                    break;
                
                case 2:
                    System.out.println();
                    if(students.isEmpty()){
                        System.out.println("No students found");
                    }
                    else{
                        System.out.println("View all students");
                        for(Student student : students){
                            System.out.println("Id: " + student.getId());
                            System.out.println("Name: " + student.getName());
                            System.out.println("Email: " + student.getEmail());
                            System.out.println("Department: " + student.getDepartment());
                            System.out.println("Marks: " + student.getMarks());
                            System.out.println();
                            break;
                        }
                    }
                    break;

                case 3:
                    System.out.println();
                    System.out.println("Find the student");
                    System.out.print("Enter student id: ");
                    int idView=sc.nextInt();
                    boolean foundView=false;;
                    for(Student student : students){
                        if(student.getId() == idView){
                             System.out.println("Id: " + student.getId());
                            System.out.println("Name: " + student.getName());
                            System.out.println("Email: " + student.getEmail());
                            System.out.println("Department: " + student.getDepartment());
                            System.out.println("Marks: " + student.getMarks());
                            System.out.println();  
                            foundView=true;  
                            break;        
                        }
                    }
                    if(!foundView){
                        System.out.println("Student not found");
                    }
                    break;

                case 4:
                    System.out.println();
                    System.out.println("Delete student");
                    System.out.print("Enter student id: ");
                    int idDel = sc.nextInt();
                    Iterator<Student> it = students.iterator();
                    boolean foundDel = false;
                    while(it.hasNext()){
                        Student s = it.next();
                        if(s.getId() == idDel){
                            it.remove();
                            foundDel = true;
                            break;
                        }
                    }
                    if(!foundDel){
                        System.out.println("Student not found");
                    }
                    break;

                case 5:
                    running = false;
                    break;
                
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}