package a2demo2;

public class Teacher extends tlias{
    private String Department;
    public void publishForm(){
        System.out.println("发布问题");
    }

    public Teacher() {
    }

    public Teacher(String name, int age) {
        super(name, age);
    }

    public Teacher(String department) {
        Department = department;
    }

    public Teacher(String name, int age, String department) {
        super(name, age);
        Department = department;
    }

    public String getDepartment() {
        return Department;
    }

    public void setDepartment(String department) {
        Department = department;
    }
}
