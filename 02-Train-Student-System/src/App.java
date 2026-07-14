/*
import javax.xml.namespace.QName;
import java.util.ArrayList;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        ArrayList<User1> list = new ArrayList<>();
        while (true) {
            System.out.println("欢迎来到学生管理系统");
            System.out.println("请选择操作 1登录 2注册 3忘记密码");
            Scanner sc = new Scanner(System.in);
            String choose = sc.next();
            switch (choose){
                case "1" -> login(list);
                case "2" -> register(list);
                case "3" -> forgetPassword(list);
                case "4" -> {
                    System.out.println("退出");
                    System.exit(0);
                }
                default -> System.out.println("没有这个选项");

            }
        }
    }

    private static void forgetPassword(ArrayList<User1> list) {

    }

    private static void register(ArrayList<User1> list) {
        //把用户信息添加到集合中
        User u = new User();

        //用户名，密码，身份证号码，手机号码放到用户对象中
        //把用户对象添加到集合中
        //1.键盘录入用户名
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("请输入用户名");
            String username = sc.next();

        */
/*
            开发细节：先验证格式是否正确，再验证是否唯一
            因为在以后所有的数据，都是存在数据库中，如果我们要校验，需要使用网络资源
            1，用户名需要满足以下要求：
            验证要求：
            用户名唯一
        *//*


            boolean flag1 = checkUsername(username);
            if(!flag1){
                System.out.println("用户名格式不满足条件，需要重新输入");
                continue;
            }

            //校验用户名唯一
            //username到集合中判断是否有存在
            boolean flag2 = contains(list,username);
        }
    }

    private static boolean contains(ArrayList<User1> list, String username){

    }

    private static boolean checkUsername(String username) {
        //用户名长度必须在3~15位之间
        int len = username.length();
        if (len > 3 && len < 15) {
            return false;
        }

        //当代码执行到这里，表示用户名的长度是符合要求的
        //继续校验：只能是字母加数字的组合
        //循环得到username里面的每一个字符，如果有一个字符不是字母或者数字，那么就返回false
        for (int i = 0; i < len; i++) {
            char c = username.charAt(i);
            if(!((c > 'a' && c < 'z')||(c > 'A' && c < 'Z')||(c > '0' && c < '9'))){
                return false;
            }
        }

        //当代码执行到这里，表示？
        //用户名满足2个要求：1.长度满足，2.内容也满足（字母+数字）
        //但是不能是纯数字
        //统计在用户名中，有多少字母就可以了
        int count = 0;
        for (int i = 0; i < len; i++) {
            char c = username.charAt(i);
            if((c > 'a' && c < 'z')||(c > 'A' && c < 'Z')){
                count++;
                break;
            }
        }

        return count > 0;
    }

    private static void login(ArrayList<User1> list) {

    }
}
*/
