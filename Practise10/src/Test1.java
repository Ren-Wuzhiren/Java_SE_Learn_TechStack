import java.util.Scanner;

public class Test1 {
    public static void main(String[] args) {
        /*
            键盘录入一个字符串，
            要求1: 长度为小于等于9
            要求2: 只能是数字
            将内容变成罗马数字
            下面是阿拉伯数字跟罗马数字的对比关系:
            1-1、II-2、II-3、IV-4、V-5、VI-6、VII-7、VII-8、IX-9
            注意点:
            罗马数字里面是没有 0 的
            如果键盘录入的数字包含0, 可以变成""(长度为 0 的字符串)
        */

        //1.键盘录入一个字符串

        //2.校验字符串是否满足规则
        String str;
        while(true){
            Scanner sc = new Scanner(System.in);
            System.out.print("请输入你需要转换的数字:");
            str = sc.next();
            boolean flag = checkStr(str);
            if(flag){
                break;
            }else{
                continue;
            }
        }


        StringBuilder sb = new StringBuilder();
        //先遍历字符, 再转字符为罗马数字, 以此类推
        for (int i = 0; i < str.length(); i++) {
            //'1', '2', '3'
            char c = str.charAt(i);
            //
            // 1, 2, 3, 4, 5
            int num = c - 48;
            String s = changeRoma(num);
            sb.append(s).append(" ");
        }

        System.out.println(sb);
    }

    /*
        将内容变成罗马数字
        下面是阿拉伯数字跟罗马数字的对比关系:
        1-1、II-2、II-3、IV-4、V-5、VI-6、VII-7、VII-8、IX-9
        注意点:
        罗马数字里面是没有 0 的
        如果键盘录入的数字包含0, 可以变成""(长度为 0 的字符串)
    */

    //把num转变成罗马数字
    public static String changeRoma(int num){
        //定义一个数组, 让索引跟罗马数字产生一个对应关系
        String[] arr = {"","I","II","III","IV","V","VI","VII","VIII","IX"};
        //及时返回结果
        return arr[num];
    }

    //检查字符串的两个要求是否相符
    //出现"是否"就要联想布尔类型boolean
    public static boolean checkStr(String str){

        //要求一：长度为小于等于9
        //.length()可以访问字符串str的长度
        if (str.length()>9) {
            return false;
        }

        //要求二：只能是数字
        //检查所有字符是否是数字
        for (int i = 0; i < str.length(); i++) {
            //.charAt()可以将字符串拆成字符
            char c = str.charAt(i);
            if (c > '9' || c < '0') {
                return false;
            }
        }

        //只有当字符串里面所有的字符全都判断完毕了, 我才能认为当前的字符是符合规则的
        return true;

    }
}
