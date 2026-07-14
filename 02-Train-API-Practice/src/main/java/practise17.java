import java.util.Scanner;

public class practise17 {

    public static void main(String[] args) {
        /*
            键盘录入一个字符串，
            要求 1: 长度为小于等于 9
            要求 2: 只能是数字
            将内容变成罗马数字
            下面是阿拉伯数字跟罗马数字的对比关系:
            1-1、II-2、II-3、IV-4、V-5、VI-6、VII-7、VII-8、IX-9
            注意点:
            罗马数字里面是没有 0 的
            如果键盘录入的数字包含0, 可以变成""(长度为 0 的字符串)
        */

        //1.键盘录入一个字符串
        String str;
        while(true){
            Scanner sc = new Scanner(System.in);
            System.out.println("请输入一个字符串");
            str = sc.next();
            //2.校验字符串是否满足规则
            boolean flag = checkStr(str);
            if(flag){
                break;
            }else{
                System.out.println("当前的字符串不符合规则, 请重新输入");
                continue;
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            //'1', '2', '3'
            int num = c - 48; // 1, 2, 3, 4, 5
            String s = changeRoma(num);
            sb.append(s);
        }

        System.out.println(sb);

    }
    public static String changeRoma(int num){
        //定义一个数组, 让索引跟罗马数字产生一个对应关系
        String[] arr = {"","I","II","III","IV","V","VI","VII","VIII","IX"};
        return arr[num];
    }

    public static boolean checkStr(String str){
        //要求一：长度为小于等于9
        if (str.length() >= 9) {
            return false;
        }

        //要求二：只能是数字
        for (int i = 0; i < str.length(); i++) {
            //0~9
            char c = str.charAt(i);
            if (c < '0' || c > '9') {
                return false;
            }
        }

        //只有当字符串里面所有的字符全都判断完毕了, 我才能认为当前的字符是符合规则的
        return true;

    }
}
