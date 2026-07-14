package StringMethod;

import java.util.Scanner;

public class Demo5 {
    public static void main(String[] args) {
        //键盘录入一个字符串，统计该字符串中大写字母字符，小写字母字符，数字字符出现的次数(不考虑其他字符)
        Scanner sc = new Scanner(System.in);
        int big = 0, small = 0, num = 0;
        String data = sc.next();
        char[] charArray = data.toCharArray();
        for (int i = 0; i < data.length(); i++) {
            char ch = charArray[i];
            if(ch >= 'a' && ch <= 'z') {
                small++;
            } else if (ch >= 'A' && ch <= 'Z') {
                big++;
            } else if (ch >= '0' && ch <= '9') {
                num++;
            }
        }

        System.out.println("小写" + small);
        System.out.println("大写" + big);
        System.out.println("数字" + num);
    }
}
