import java.util.Random;

public class practise7_7_2 {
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

        int[] arr = {2, 588, 888, 1000, 10000};
        Random random = new Random();
        for (int i = 0; i < arr.length; i++) {
            //获取随机索引
            int randomIndex = random.nextInt(arr.length);
            int temp = arr[i];
            arr[i] = arr[randomIndex];
            arr[randomIndex] = temp;
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
}
