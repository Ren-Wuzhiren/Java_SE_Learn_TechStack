package Hashcode2;

import Hashcode.Student;

import java.util.LinkedHashSet;

public class StudentTest {
    public static void main(String[] args) {
        /*
            案例需求:
                - 创建一个存储学生对象的集合，存储多个学生对象，使用程序实现在控制台遍历该集合
                - 要求：学生对象的成员变量值相同，我们就认为是同一个对象
        */

        //打印四个学生对象
        Student s1 = new Student("ESTP", 20);
        Student s2 = new Student("ISTP", 19);
        Student s3 = new Student("ENTP", 18);
        Student s4 = new Student("INTP", 19);
        Student s5 = new Student("ISTP", 19);

        //创建集合对象
        LinkedHashSet<Student> lhs = new LinkedHashSet<>();

        //添加元素
        System.out.println(lhs.add(s4));
        System.out.println(lhs.add(s3));
        System.out.println(lhs.add(s2));
        System.out.println(lhs.add(s1));
        System.out.println(lhs.add(s5));

        //打印元素
        System.out.println(lhs);

    }
}
