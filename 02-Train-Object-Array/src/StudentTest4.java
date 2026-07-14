public class StudentTest4 {
    public static void main(String[] args) {
        //要求5：查询数组id为“2”的学生，如果存在，则将他的年龄+1岁
        Student[] arr = new Student[4];

        Student stu1 = new Student(1,"enfp",16);
        Student stu2 = new Student(2,"entp",17);
        Student stu3 = new Student(3,"estp",18);
        Student stu4 = new Student(4,"intp",17);

        arr[0] = stu1;
        arr[1] = stu2;
        arr[2] = stu3;
        arr[3] = stu4;

        int index = getIndex(arr, 8);
        if(index >= 0){
            Student student = arr[index];
            int newAge = student.getAge() + 1;
            student.setAge(newAge);
            printArr(arr);
        }else{
            System.out.println("删除失败，当前id不存在");
        }
    }

    public static int getIndex(Student[] arr, int id){
        for (int i = 0; i < arr.length; i++) {
            //依次得到每个学生对象
            Student stu = arr[i];
            //对stu进行非空判断
            if(stu != null){
                int sid = stu.getId();
                if(sid == id){
                    return i;
                }
            }
        }

        //当循环结束后，没找到就表示不存在
        return -1;
    }

    public static void printArr(Student[] arr){
        for (int i = 0; i < arr.length; i++) {
            Student stu = arr[i];
            if(arr[i] != null){
                System.out.println(stu.getId() + "," + stu.getName() + "," + stu.getAge());
            }
        }
    }
}
