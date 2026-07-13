import java.util.Random;
import java.util.Scanner;

public class Assignment1 {
    public static void main(String[] args) {
        //键盘输入任意字符串，打乱里面的内容

        //1.键盘输入任意字符串
        Scanner sc = new Scanner(System.in);
        System.out.print("请输入任意字符串：");
        String str = sc.next();

        //2.打乱里面的内容
        //修改字符串里面的内容:
        //1.subString
        //2.变成字符数组
        //['a','b','c','d','e','f','g']
        char [] arr = str.toCharArray ();
        Random r = new Random();
        int randomIndex = r.nextInt(arr.length);
        for (int i = 0; i < str.length(); i++) {
            char temp;
            temp = arr[i];
            arr[i] = arr[randomIndex];
            arr[randomIndex] = temp;
        }


        //3.打乱数组里面的内容
        //从索引0开始跟一个随机索引进行位置的交换
        //当数组里面每一个元素都跟一个随机索引进行交换完毕之后, 那么内容就打乱了

        //4.把字符数组再变回字符串
        // (基本数据类型new String, 可以实现字符变成字符串的效果)
        String newStr = new String(arr);

        //
        System.out.println(newStr);
    }
}
