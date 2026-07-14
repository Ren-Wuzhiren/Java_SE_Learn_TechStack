import java.awt.datatransfer.FlavorListener;
import java.util.ArrayList;
import java.util.Scanner;

public class StudentSystemPractise {
    public static void main(String[] args) {
        ArrayList<Student2> list = new ArrayList<>();
        loop: while (true) {
            System.out.println("-------------欢迎来到黑马学生管理系统----------------");
            System.out.println("1：添加学生");
            System.out.println("2：删除学生");
            System.out.println("3：修改学生");
            System.out.println("4：查询学生");
            System.out.println("5：退出");
            System.out.println("请输入您的选择:");

            Scanner sc = new Scanner(System.in);
            String choose = sc.next();
            switch (choose){
                case "1" -> createStudent(list);
                case "2" -> deleteStudent(list);
                case "3" -> updateStudent(list);
                case "4" -> readStudent(list);
                case "5" -> {
                    System.out.println("退出");
                    System.exit(0);
                }
                default -> System.out.println("没有这个选项，请重新输入你的选择");
            }
        }
    }

    //添加学生
    public static void createStudent(ArrayList<Student2> list){
        //利用空参构造创建学生对象
        //注意: 这里要用引用数据类型! 就是我们定义的JavaBean!
        Student2 stu = new Student2();

        Scanner sc = new Scanner(System.in);
        //给id设置空参
        String id = null;
        boolean flag = contains(list, id);
        while(true){
            System.out.println("请录入学生id: ");
            id = sc.next();
            if(flag){
                //表示id已经存在，重新录入
                System.out.println("id已存在, 请重新录入");
            }else{
                //表示id不存在，可以使用
                //注意: 添加信息要用到setXXX()函数!
                stu.setId(id);
                break;
            }
        }

        //把学生对象添加到集合当中
        System.out.println("请输入学生姓名");
        String name = sc.next();
        stu.setName(name);

        System.out.println("请输入学生年龄");
        int age = sc.nextInt();
        stu.setAge(age);

        System.out.println("请输入学生家庭住址");
        String address = sc.next();
        stu.setAddress(address);

        //注意: 把学生对象添加到集合当中!
        list.add(stu);

        //提示一下用户
        System.out.println("学生对象创建成功");
    }

    //删除学生
    public static void deleteStudent(ArrayList<Student2> list){
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入你想要删除的id");
        String id = sc.next();
        //查询ID在集合中的索引
        int index = getindex(list, id);
        //对index进行判断
        if (index >= 0){
            //如果>=0的, 表示存在直接删除
            list.remove(index);
            System.out.println("id为" + id + "的学生删除成功");
        } else {
            //如果-1, 就表示不存在, 结束方法回到初始菜单
            System.out.println("id不存在, 删除失败");
        }
    }

    //修改学生
    public static void updateStudent(ArrayList<Student2> list){
        //获取学生id
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入要修改的学生id: ");
        String id = sc.next();
        int index = getindex(list, id);

        //对要修改的id做初步判断
        if(index == -1){
            System.out.println("要修改的id不存在");
            return;
        }

        //当代码执行到这里表示什么? 表示当前的id是存在的
        for (int i = 0; i < list.size(); i++) {

            //获取要修改的学生对象
            Student2 stu = list.get(index);

            //输入其他的信息并修改
            System.out.println("要修改的学生姓名");
            String newName = sc.next();
            stu.setName(newName);

            System.out.println("要修改的学生年龄");
            int newAge = sc.nextInt();
            stu.setAge(newAge);

            System.out.println("要修改的学生家庭住址");
            String newAddress = sc.next();
            stu.setAddress(newAddress);

            System.out.println("学生信息修改成功");
        }
    }

    //查询学生
    public static void readStudent(ArrayList<Student2> list){
        if (list.size() == 0) {
            System.out.println("没有可查询的学生, 请添加后再查询");
            //结束方法要用return!
            return;
        }

        //打印列表
        System.out.println("id\t\t姓名\t年龄\t家庭住址");
        for (int i = 0; i < list.size(); i++) {
            Student2 stu = list.get(i);
            //查询列表不要使用setXXX()函数
            System.out.println(stu.getId() + "\t" + stu.getName() + "\t" + stu.getAge() + "\t" + stu.getAddress());
        }
    }

    //判断id在集合中是否存在
    public static boolean contains(ArrayList<Student2> list, String id){
        return getindex(list, id) >= 0;
    }

    public static int getindex(ArrayList<Student2> list, String id){
        //遍历集合
        for (int i = 0; i < list.size(); i++) {
            //得到每一个学生对象
            Student2 stu = list.get(i);
            //得到每一个学生对象的id
            String sid = stu.getId();
            //拿着集合中的学生ID跟要删除的ID进行比较
            if(sid.equals(id)){
                //如果一样那就返回索引
                return i;
            }
        }

        //当循环结束之后，还没有找到，就表示不存在返回-1
        return -1;
    }
}
