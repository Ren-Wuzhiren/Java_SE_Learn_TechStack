package a01staticdemo1;

public class StudentTest {
    public static void main(String[] args) {
        //1.创建第一个学生对象
        //新增新属性：老师姓名
        Student s1 = new Student();
        s1.setName("Vansy");
        s1.setAge(78);
        s1.setGender("女");
        s1.teacherName = "Richerd";

        s1.study(); //Vansy正在学习
        s1.show(); //Vansy,78,女,Richerd


        //2.创建第二个
        Student s2 = new Student();
        s2.setName("Flora");
        s2.setAge(69);
        s2.setGender("女");

        s2.study(); //Flora正在学习
        s2.show(); //Flora,69,女,Richerd
    }
}
