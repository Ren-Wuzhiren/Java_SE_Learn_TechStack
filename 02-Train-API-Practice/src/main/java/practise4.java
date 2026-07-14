import java.util.Scanner;

public class practise4 {
    public static void main(String[] args) {
        /*已知用户名和密码，请用程序实现模拟用户登录。
        总共给三次机会，登录之后，给出相应的提示*/

        //定义2个变量记录正确用户名和密码
        String rightUsername = "Cupcakke";
        String rightPsw = "36584";


        //键盘录入用户名和密码
        for (int i = 0; i < 3; i++) {
            Scanner sc1 = new Scanner(System.in);
            System.out.println("请输入用户名：");
            String username = sc1.next();
            System.out.println("请输入密码：");
            String psw = sc1.next();

            if(username.equals(rightUsername) && psw.equals(rightPsw)){
                System.out.println("登录成功");
            }else{
                if(i == 2){
                    System.out.println("账号" + username + "被锁定");
                }else{
                    System.out.println("密码错误，请检查密码和用户名，" + "还剩" + (2-i) + "次机会");
                }
            }
        }
    }
}
