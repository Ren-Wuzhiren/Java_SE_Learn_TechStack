import java.util.ArrayList;

public class practise4 {
    public static void main(String[] args) {
        //创建一个存储学生对象的集合，存储3个学生对象
        //使用程序实现在控制台遍历该集合

        //1.创建集合
        ArrayList<Student> list = new ArrayList<>();

        //2.创建学生对象
        Student s1 = new Student("Dantalion",2);
        Student s2 = new Student("Vulcanus",3);
        Student s3 = new Student("Rrhar'il",4);

        //3.添加元素
        list.add(s1);
        list.add(s2);
        list.add(s3);

        //4.遍历集合
        for (int i = 0; i < list.size(); i++) {
            Student stu = list.get(i);
            System.out.println(stu.getName() + " " + stu.getAge());
        }
    }
}
