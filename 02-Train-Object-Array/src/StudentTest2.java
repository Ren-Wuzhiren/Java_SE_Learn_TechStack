public class StudentTest2 {
    public static void main(String[] args) {
        /*
            定义一个长度为3的数组，数组存储1~3名学生对象作为初始数据，学生对象的学号，姓名各不相同。
            学生的属性：学号，姓名，年龄。
            要求1：再次添加一个学生对象，并在添加的时候进行学号的唯一性判断。
            要求2：添加完毕之后，遍历所有学生信息。
            要求3：通过id删除学生信息
            如果存在，则删除，如果不存在，则提示删除失败。
            要求4：删除完毕之后，遍历所有学生信息。
            要求5：查询数组id为“2”的学生，如果存在，则将他的年龄+1岁
        */


        //1.创建一个数组
        Student[] arr = new Student[3];

        //2.添加学生的基本信息
        Student stu1 = new Student(001,"ISTP",19);
        Student stu2 = new Student(002,"ESTP",18);
        Student stu3 = new Student(003,"ENTP",19);

        //3.存放学生信息到数组内
        arr[1] = stu1;
        arr[2] = stu2;
        arr[3] = stu3;

        //4.再次添加一个学生对象
        Student stu4 = new Student(004,"INTP",20);

        //5.对学号做唯一性判断
        //5.1 学号已存在, 提示已重复, 请重新添加, 不计数
        //5.2 学号不存在, 使用getCount()方法, 计数+1



        //6.判断旧数组有无存放空间
        //6.1 有, 直接添加, 最后使用printArr()方法传入旧数组, 完成打印
        //6.2 无, 使用createNewArr()方法，传入旧数组, 完成新数组的创建, 最后传入信息打印
    }
}
