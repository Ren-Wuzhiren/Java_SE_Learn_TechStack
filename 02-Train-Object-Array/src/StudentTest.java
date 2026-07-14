public class StudentTest {
    public static void main(String[] args) {
        /*
            定义一个长度为3的数组，数组存储1~3名学生对象作为初始数据，学生对象的学号，姓名各不相同。
            学生的属性：学号，姓名，年龄。
            要求1：再次添加一个学生对象，并在添加的时候进行学号的唯一性判断。
            要求2：添加完毕之后，遍历所有学生信息。
            要求3：通过id删除学生信息
            如果存在，则删除，如果不存在，则提示删除失败。
            要求4：删除完毕之后，遍历所有学生信息。
            要求5：查询数组id为“heima002”的学生，如果存在，则将他的年龄+1岁
        */

        Student[] arr = new Student[3];

        Student stu1 = new Student(001,"enfp",16);
        Student stu2 = new Student(002,"entp",17);
        Student stu3 = new Student(003,"estp",18);

        arr[0] = stu1;
        arr[1] = stu2;
        arr[2] = stu3;

        int index = getIndex(arr, 5);
        if(index >= 0){
            arr[index] = null;
            //遍历数组
            printArr(arr);
        }else{
            System.out.println("删除失败，当前id不存在");
        }

        Student stu4 = new Student(004,"esfp",18);
        //唯一性判断
        //已存在 --- 不用添加
        //不存在 --- 就可以把学生对象添加进数组
        boolean flag = contains(arr, stu4.getId());

        //判断id是否存在
        if(flag){
            //已存在 --- 不用添加
            System.out.println("当前id重复，请修改id后再添加");
        }else{
            //不存在 --- 就可以把学生对象添加进数组
            //把stu4添加到数组当中
            //1.数组已经存满 --- 只能创建一个新的数组，新数组的长度 = 老数组 + 1
            //2.数组没有存满 --- 直接添加
            int count = getCount(arr);

            //判断数组是否存满
            if(count == arr.length){
                //已经存满
                ////[stu1, stu2, stu3]
                //创建一个新的数组，长度 = 老数组的长度 + 1
                //然后把老数组的元素，拷贝到新数组当中
                Student[] newArr = createNewArr(arr);
                newArr[count] = stu4;

                //添加完毕后，遍历所有学生信息
                printArr(newArr);
            }else{
                //没有存满
                //[stu1, stu2, stu3, null]
                //getCount获取到2,表示数组当中已经有了2个元素
                //如果下一次要添加数据，就是添加到索引2的位置上
                arr[count] = stu4;
                printArr(arr);
            }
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


    //创建一个新数组，长度 = 老数组的长度 + 1
    //然后把老数组的元素，拷贝到新数组中
    public static Student[] createNewArr(Student[] arr){
        Student[] newArr = new Student[arr.length + 1];
        for (int i = 0; i < arr.length; i++) {
            //循环遍历得到老数组中的每一个元素
            newArr[i] = arr[i];
        }
        //把新数组返回
        return newArr;
    }

    //定义一个方法判断数组中已经存了几个元素
    public static int getCount(Student[] arr){
        //定义一个计数器统计
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] != null){
                count++;
            }
        }
        //统计总数
        return count;
    }

    public static boolean contains(Student[] arr, int id){
        for (int i = 0; i < arr.length; i++) {
            //依次获取到数组里面的每一个学生对象
            Student stu = arr[i];
            //获取数组中学生对象的id
            if(stu != null) {
                int sid = stu.getId();
                if (sid == id) {
                    return true;
                }
            }
        }

        //循环结束后，还没有找到一样的，那么查找的id就不存在
        return false;
    }
}
