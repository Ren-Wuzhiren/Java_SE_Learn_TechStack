import java.util.Scanner;

public class practise7_5 {
    public static void main(String[] args) {
        /*
            在唱歌比赛中，有6名评委给选手打分，分数范围是[0 - 100]之间的整数。
            选手的最后得分为：去掉最高分、最低分后的4个评委的平均分，请完成上述过程并计算出选手的得分。
        */

        //定义一个数组，存储6位评委的打分（0~100）
        int[] scoreArr = getScores();
        for (int i = 0; i < scoreArr.length; i++) {
            System.out.println(scoreArr[i]);
        }

        //求出数组的最大值和最小值
        int max = getMax(scoreArr);
        int min = getMin(scoreArr);
        //求出数组中6个分数的总和，（总和 - 最大 - 最小）/4
        int sum = getSum(scoreArr);
        int avg = (sum - max - min)/(scoreArr.length - 2);
        //打印结果
        System.out.println(avg);
    }

    public static int getSum(int[] scoreArr){
        int sum = 0;
        for (int i = 0; i < scoreArr.length; i++) {
            sum += scoreArr[i];
        }
        return sum;
    }

    //求数组最大值
    public static int getMax(int[] scoreArr){
        int max = scoreArr[0];
        for (int i = 1; i < scoreArr.length; i++) {
            if(scoreArr[i] > max){
                max = scoreArr[i];
            }
        }
        return max;
    }

    public static int getMin(int[] scoreArr){
        int min = scoreArr[0];
        for (int i = 1; i < scoreArr.length; i++) {
            if(scoreArr[i] < min){
                min = scoreArr[i];
            }
        }
        return min;
    }

    public static int[] getScores(){
        int[] scores = new int[6];
        Scanner scanner = new Scanner(System.in);
        for (int i = 0; i < scores.length; ) {
            System.out.println("请输入第" + (i + 1) + "位评委的分数");
            int score = scanner.nextInt();
            if(score >= 0 && score <= 100){
                scores[i] = score;
                i++;
            }else{
                System.out.println("录入分数不合法，请重新输入");
            }
        }
        return scores;
    }
}