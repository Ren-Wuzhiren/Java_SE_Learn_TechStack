package a04staticdemo4;

public class StudentTest {
    public static void main(String[] args) {
        Student.teacherName = "Leo";
        Student s1 = new Student();
        s1.name = "Ethan";
        s1.age = 22;
        s1.show1();

    }
}
