import java.util.Scanner;

public class Test3 {
    public static void main(String[] args) {
        //键盘录入：
        //nextInt();接收整数
        //nextDouble();接收小数
        //next();接收字符串
        //遇到空格，制表符，回车就停止接收。

        //第二套体系：
        //nextLine();接收字符串
        //可以接收空格，制表符，遇到回车才停止接收数据

        /*Scanner scanner = new Scanner(System.in);
        System.out.println("请输入一个整数");
        int num1 = scanner.nextInt();
        System.out.println(num1);
        System.out.println("请输入第二个整数");
        int num2 = scanner.nextInt();
        System.out.println(num2);*/

        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入一个字符串");
        String string1 = scanner.next();
        System.out.println(string1);
        System.out.println("请输入第二个字符串");
        String string2 = scanner.next();
        System.out.println(string2);
    }
}
