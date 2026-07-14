import java.util.Random;

public class practise7_7_1 {
    public static void main(String[] args) {
        /*
            一个大V直播抽奖，奖品是现金红包，分别有{2, 588 , 888, 1000, 10000}五个奖金。
            请使用代码模拟抽奖，打印出每个奖项，奖项的出现顺序要随机且不重复。
            打印效果如下：（随机顺序，不一定是下面的顺序）
                888元的奖金被抽出
                588元的奖金被抽出
                10000元的奖金被抽出
                1000元的奖金被抽出
                2元的奖金被抽出
        */

        Random r = new Random();
        //定义数组表示奖池
        int[] arr = {2, 588 , 888, 1000, 10000};
        //定义新数组用于存储抽奖结果
        int[] newArr = new int[arr.length];
        //抽奖
        //因为有5个奖项，所以循环5次
        for (int i = 0; i < 5; ) {
            //获取随机索引
            int randomIndex = r.nextInt(arr.length);
            //获取奖项
            int prize = arr[randomIndex];
            //判断奖项是否存在
            //存在：重新抽取
            //不存在: 有效奖项
            boolean flag = contains(newArr,prize);
            if(!flag){
                //把当前抽取到的奖项添加到newArr内
                newArr[i] = prize;
                //添加完毕，移动索引
                i++;
            }
        }

        for (int i = 0; i < newArr.length; i++) {
            System.out.println(newArr[i]);
        }
    }

    //prize再数组当中是否存在
    //存在：true
    //不存在：false
    
    public static boolean contains(int[] arr, int prize){
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] == prize){
                return true;
            }
        }
        return false;
    }
}
