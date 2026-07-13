package a2demo2;

public class Student extends tlias{
    private String className;
    public void fillForm(){
        System.out.println("ÌîÐ´Ìý¿Î·´À¡");
    }

    public Student() {
    }

    public Student(String name, int age) {
        super(name, age);
    }

    public Student(String className) {
        this.className = className;
    }

    public Student(String name, int age, String className) {
        super(name, age);
        this.className = className;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }
}
