import java.util.Scanner;

public class Assignment2 {
    public static void main(String[] args) {
        /*
            请编写程序，由键盘录入一个字符串，统计字符串中英文字母和数字分别有多少个。
            比如：Hello12345World中, 字母：10个，数字：5个。
        */

        //1、创建键盘录入Scanner对象，使用nextLine方法接收输入的字符串。
        Scanner sc = new Scanner(System.in);
        System.out.print("请输入字符串：");
        String s = sc.nextLine();
        //2、为方便后续判断，使用String的toLowerCase方法，将字符串中的字符都转为小写。
        String lowerCase = s.toLowerCase();
        //3、需定义两个统计变量，初始值都为0
        int letter = 0;
        int num = 0;
        //4、遍历字符串，得到每一个字符
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            //5、判断该字符属于哪种类型，然后对应类型的统计变量+1，次数判断英文字母时只需判断小写即可。
            if(c >= 'a' && c <= 'z'){
                letter++;
            } else if (c >= '1' && c <= '9') {
                num++;
            }
        }

        //输出两种类型的字符个数
        System.out.println("英文字母：" + letter + "个");
        System.out.println("数字：" + num + "个");
    }
}
