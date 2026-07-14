package StringMethod;

import java.util.Scanner;

public class Demo2 {
    public static void main(String[] args) {
        /*
            已知用户名和密码，请用程序实现模拟用户登录。总共给三次机会，登录成功与否，给出相应的提示
            步骤:
              1.先定义两个字符串,表示注册过的用户名和密码
              2.创建Scanner对象,键盘录入用户名和密码
              3.比较,如果输入的用户名和密码跟已经注册过的用户名和密码内容一样,就登录成功,否则就登录失败
        */

        String username = "Aiden";
        String password = "7593";

        Scanner scanner = new Scanner(System.in);
        for (int i = 0; i < 3; i++) {
            String name = scanner.next();
            String pwd = scanner.next();

            if(username.equals(name) && password.equals(pwd)){
                System.out.println("登录成功");
                break;
            } else {
                if (i == 2) {
                    System.out.println("账户冻结");
                    break;
                } System.out.println("登录失败");
            }
        }
    }
}
