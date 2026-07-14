package polymorphism01;

public class Test {
    public static void main(String[] args) {
        //创建三个对象并调用Register方法
        Person s = new Student();
        s.setName("张三");
        s.setAge(18);

        Person t = new Teacher();
        t.setName("王建国");
        t.setAge(30);

        Person admin = new Administrator();
        admin.setName("管理员");
        admin.setAge(35);

        Register(s);
        Register(t);
        Register(admin);
    }

    //这个方法既能接收老师，又能接收学生，还能接收管理员
    //只能把参数写成这三个类型的父类
    public static void Register(Person p){
        p.show();
    }
}
