import java.util.Random;

public class practise7_3 {
    public static void main(String[] args) {
        /*
            需求：
            定义方法实现随机产生一个5位的验证码
            验证码格式：
            长度为5
            前四位是大写字母或者小写字母
            最后一位是数字
        */

        //分析：
        //如果要在一堆没有规律的数据中随机抽取
        //可以先把这些数据放在数组中，再随机抽取一个索引

        char[] chs = new char[52];
        for (int i = 0; i < chs.length; i++) {
            //ASCII码表
            if(i<=25){
                //此时的i相当于0
                //添加小写字母
                //a --- 97
                chs[i] = (char)(97 + i);
            }else{
                //此时的i相当于26
                //添加大写字母
                //A --- 65
                chs[i] = (char)(65 + i - 26);
            }
        }

        /*
            for (int i = 0; i < chs.length; i++) {
                System.out.print(chs[i] + " ");
            }
        */

        //定义一个字符串类型变量，记录最终结果
        String result = "";
        //随机4次
        Random r = new Random();
        for (int i = 0; i < 4; i++) {
            //索引范围：0~51
            int randomIndex = r.nextInt(chs.length);
            //利用随机索引，获取对应元素

            result = result + chs[randomIndex];
        }

        int num = r.nextInt(10);
        //生成最终结果
        result += num;
        System.out.println(result);
    }
}
