package a2demo2;

public class Test {
    public static void main(String[] args) {
        Student s = new Student();
        Teacher t = new Teacher();

        s.setName("ISFP");
        s.setAge(14);
        s.setClassName("初二二班");

        t.setName("ESTJ");
        t.setAge(35);
        t.setDepartment("数学系");

        System.out.println(s.getName() + ", " + s.getAge() + ", " + s.getClassName());
        s.fillForm();

        System.out.println(t.getName() + ", " + t.getAge() + ", " + t.getDepartment());
        t.publishForm();
    }

}
