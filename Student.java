public class Student{
    private int id;
    private String name;
    private String email;
    private String department;
    private double marks;

    public Student(int id, String name, String email, String department, double marks){
        this.id=id;
        this.name=name;
        this.email=email;
        this.department=department;
        this.marks=marks;
    }

    public int getId(){
        return this.id;
    }

    public void setId(int id){
        this.id=id;
    }

    public String getName(){
        return this.name;
    }

    public void setName(String name){
        this.name=name;
    }

    public String getEmail(){
        return this.email;
    }

    public void setEmail(String email){
        this.email=email;
    }

    public String getDepartment(){
        return this.department;
    }

    public void setDepartment(String department){
        this.department=department;
    }

    public double getMarks(){
        return this.marks;
    }

    public void setMarks(double marks){
        this.marks=marks;
    }

}