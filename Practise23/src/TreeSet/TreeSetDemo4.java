package TreeSet;

import java.util.Iterator;
import java.util.TreeSet;

public class TreeSetDemo4 {
    public static void main(String[] args) {
        /*
            需求：创建 5 个学生对象
            属性：(姓名，年龄，语文成绩，数学成绩，英语成绩),
            按照总分从高到低输出到控制台
            如果总分一样，按照语文成绩排
            如果语文一样，按照数学成绩排
            如果数学成绩一样，按照英语成绩排
            如果英文成绩一样，按照年龄排
            如果年龄一样，按照姓名的字母顺序排
            如果都一样，认为是同一个学生，不存。
        */

        //创建集合
        TreeSet<StudentPractise1> ts = new TreeSet<>();

        //添加5个学生的基本信息
        StudentPractise1 stu1 = new StudentPractise1("Lisa", 16, 50, 98, 90);
        StudentPractise1 stu2 = new StudentPractise1("David", 15, 76, 83,89);
        StudentPractise1 stu3 = new StudentPractise1("Robert", 18, 64,88,94);
        StudentPractise1 stu4 = new StudentPractise1("Larry", 17, 85, 77,92);
        StudentPractise1 stu5 = new StudentPractise1("Sam", 14, 77, 85,74);

        //添加元素
        ts.add(stu1);
        ts.add(stu2);
        ts.add(stu3);
        ts.add(stu4);
        ts.add(stu5);

        //打印元素
        Iterator<StudentPractise1> it = ts.iterator();
        while(it.hasNext()) {
            System.out.println(it.next());
        }

    }
}
