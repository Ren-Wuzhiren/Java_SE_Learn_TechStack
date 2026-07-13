import java.util.Scanner;

public class practise6 {
    public static void main(String[] args) {
        //键盘录入一个字符串，统计该字符串中大写字母字符，小写字母字符，数字字符出现的次数(不考虑其他字符)
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        int bigCount = 0;
        int smallCount = 0;
        int numCount = 0;
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (c >= 'a' && c <= 'z') {
                smallCount++;
            } else if (c >= 'A' && c <= 'Z') {
                bigCount++;
            } else if (c >= '0' && c <= '9') {
                numCount++;
            }
        }
        System.out.println("小写字母一共有：" + smallCount + "个");
        System.out.println("大写字母一共有：" + bigCount + "个");
        System.out.println("数字一共有：" + numCount + "个");
    }
}
