package TreeSet;

import java.util.TreeSet;

public class TreeSetDemo2 {
    public static void main(String[] args) {
        //比较器comparable的用法：

        //创建集合
        TreeSet<Student> ts = new TreeSet<>();

        //打印学生对象
        Student s1 = new Student("ESTP", 20);
        Student s2 = new Student("ENTP", 18);
        Student s3 = new Student("INTP", 19);
        Student s4 = new Student("ISTP", 21);

        //添加元素
        ts.add(s4);
        ts.add(s1);
        ts.add(s3);
        ts.add(s2);

        System.out.println(ts);
    }
}
