import javax.management.monitor.GaugeMonitor;
import java.util.Random;
import java.util.Scanner;

public class practise5 {
    public static void main(String[] args) {
        /*
            需求：
            朋友聚会的时候可能会玩一个游戏：逢7过
            游戏规则：从任意一个数字开始报数，当你要报的数字是包含7或者是7的倍数时都要说过：过
            使用程序在控制台打印出1-100之间的满足逢七必过规则的数据
            举例：
            1 2 3 4 5 6 过 8 9 10 11 12 13 过 15 16 过 18
        */

        //个位包含7：7，17，27，37...97
        //if(i % 10 == 7)
        //包含7的倍数：7，14，21，28...98
        //if(i % 7 == 0)
        //十位包含7：70，71，72，73...79
        //if(i / 10 % 10 == 7)
        //总结：if(i % 10 == 7 || i % 7 == 0 || i / 10 % 10 == 7){
        // System.out.println("过");
        // continue;
        // }

        /*
            for (int i = 1; i < 100; i++) {
                if(i % 10 == 7 || i % 7 == 0 || i / 10 % 10 == 7){
                    System.out.println("过");
                    continue;
                }
                System.out.println(i);
            }
        */

        //键盘录入一个大于等于2的整数 x ，计算并返回 x 的 平方根 。结果只保留整数部分 ，小数部分将被舍去 。
        /*
            if(x>=2)
            16平方根：4
        */

        /*Scanner scanner = new Scanner(System.in);
        System.out.println("请输入大于等于2的整数");
        int x = scanner.nextInt();
        for (int i = 1; i <= x; i++) {
            if(i * i == x){
                System.out.println(i + "就是" + x + "的平方根");
                break;
            }else if(i * i > x){
                System.out.println((i-1) + "就是" + x + "平方根的整数部分");
                break;
            }
        }*/

        //需求：键盘录入一个正整数 x ，判断该整数是否为一个质数。
        /*
            Scanner sc = new Scanner(System.in);
            System.out.println("请输入一个正整数x：");
            int x = sc.nextInt();

            //只能被1和本身x整除,从2开始判断
            //if(x % 2 == 0 && x % (x-1) == 0)
            //true表示x一开始就是质数
            boolean flag = true;
            for (int i = 2; i < x; i++) {
                //i依次表示这个范围内的每个数字
                //x是否能被i整除
                if(x % i == 0){
                    //3 * 3 = 9
                    flag = false;
                    break;
                }
            }

            if(flag){
                System.out.println(x + "是一个质数");
            }else{
                System.out.println(x + "不是一个质数");
            }
        */

        /*
            需求：
            程序自动生成一个1-100之间的随机数，在代码中使用键盘录入去猜出这个数字是多少？
            要求：
            使用循环猜，一直猜中为止。
            思路分析：
            1. 生成一个1-100之间的随机数
            2. 使用键盘录入去猜出这个数字是多少
            3. 把反复猜的代码写在循环中
        */

        /*
            Scanner scanner = new Scanner(System.in);
            Random random = new Random();
            int Num = random.nextInt(100) + 1; //1~100
            while(true){
                System.out.println("请输入你要猜的数字");
                int guessNum = scanner.nextInt();
                if(guessNum > Num){
                    System.out.println("猜大了");
                }else if(guessNum < Num){
                    System.out.println("猜小了");
                }else{
                    System.out.println("恭喜你猜中了");
                    break;
                }
            }
        */

        /*//定义数组存储5个学生的年龄。
        int[] Age = {11,13,14,15,12};

        //定义数组存储3个学生的姓名。
        String[] Name = {"小明","小红","小刚"};*/

        /*
            int[] arr = {1,2,3,4,5};
            for (int i = 0; i < arr.length; i++) {
                int number = arr[i];
                System.out.println(arr[i]);
            }
        */

        /*
            需求：定义一个数组，存储1,2,3,4,5,6,7,8,9,10
            遍历数组得到每一个元素，统计数组里面一共有多少个能被3整除的数字
        */

        /*
            int count = 0;
            int[] arr = {1,2,3,4,5,6,7,8,9,10};
            for (int i = 0; i < arr.length; i++) {
                if(arr[i] % 3 == 0){
                    count++;
                }
            }
            System.out.println(count);
        */

        /*
            需求：
                定义一个数组，存储1,2,3,4,5,6,7,8,9,10
                遍历数组得到每一个元素。
            要求：
                1，如果是奇数，则将当前数字扩大两倍
                2，如果是偶数，则将当前数字变成二分之一
        */

        /*
            int[] arr = {1,2,3,4,5,6,7,8,9,10};
            for (int i = 0; i < arr.length; i++) {
                if(arr[i] % 2 == 0){
                    arr[i] /= 2;
                }else{
                    arr[i] *= 2;
                }
            }

            for (int i = 0; i < arr.length; i++) {
                System.out.println(arr[i]);
            }
        */

        /*String[] arr = new String[50];
        arr[0] = "zhangsan";
        arr[1] = "lisi";*/

        //扩展问题：
        //1.根据求最大值的思路，自己改写一下求最小智
        //2.为什么max要记录为arr[0],默认值不能为0吗？
        //不能写0
        //max的初始化值一定要是数组中的值。
        //3.循环中开始条件一定是0吗？
        //循环的开始条件如果为0，那么第一次循环的时候是自己跟自己比了一下，对结果没有任何影响，但是效率偏低
        //为了提高效率，减少一次循环的次数，循环开始条件可以写1.
        //定义数组求最大值：33,5,22,44,55
        /*int[] arr = {33,5,22,44,55};
        //临时认为索引为0的数据最大
        int max = arr[0];

        for (int i = 1; i < 5; i++) {
            if(arr[i] > max){
                max = arr[i];
            }
        }
        System.out.println(max);//55*/

        /*
            需求：生成10个1~100之间的随机数存入数组。
            1）求出所有数据的和
            2）求所有数据的平均数
            3）统计有多少个数据比平均值小
        */

        /*
            double[] arr = new double[10];
            Random random = new Random();
            for (int i = 0; i < arr.length; i++) {
                //每循环一次，就会生成一个新的随机数
                int num = random.nextInt(100) + 1;
                arr[i] = num;
            }

            for (int i = 0; i < arr.length; i++) {
                System.out.print(arr[i] + " ");
            }

            double sum = 0;
            for (int i = 0; i < arr.length; i++) {
                sum += arr[i];
            }
            System.out.println('\n' + "所有数据的和:" + sum);

            double avg = sum / arr.length;
            System.out.println("所有数据的平均值:" + avg);

            int count = 0;
            for (int i = 0; i < arr.length; i++) {
                if(arr[i] < avg){
                    count++;
                }
            }

            System.out.println("有" + count + "个数据比平均值小");
        */

        /*
            需求：定义一个数组，存入1,2,3,4,5。按照要求交换索引对应的元素。
            交换前：1,2,3,4,5
            交换后：5,2,3,4,1
        */

        /*
            int[] arr = {1,2,3,4,5};
            //arr.length = 5, arr[0]和arr[4]做交换, 以此类推:
            for (int i = 0, j = arr.length - 1; i < j; i++, j--) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }

            for (int i = 0; i < arr.length; i++) {
                System.out.print(arr[i] + " ");
            }
        */

        //需求：定义一个数组，存入1~5。要求打乱数组中所有数据的顺序
        int[] arr = {1,2,3,4,5};
        Random random = new Random();
        int number = random.nextInt(arr.length);
        for (int i = 0; i < arr.length; i++) {
            int temp = arr[i];
            arr[i] = arr[number];
            arr[number] = temp;
        }

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
