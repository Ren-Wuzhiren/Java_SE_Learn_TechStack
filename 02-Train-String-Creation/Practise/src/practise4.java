import java.util.Scanner;

public class practise4 {
    public static void main(String[] args) {
        /*
            需求：键盘录入女婿的酒量，如果大于2斤，老丈人给出回应，否则没有任何回应
            Scanner sc = new Scanner(System.in);
            System.out.println("请输入女婿的酒量：");
            int wine = sc.nextInt();
            if(wine > 2){
            System.out.println("不错噢小伙子！");
        }
        */

        /*
            需求：
            小明快要期末考试了，小明爸爸对他说，会根据他不同的考试成绩，送他不同的礼物，
            假如你可以控制小明的得分，请用程序实现小明到底该获得什么样的礼物，并在控制台输出。
            分析：
            ①小明的考试成绩未知，可以使用键盘录入的方式获取值
            ②由于奖励种类较多，属于多种判断，采用if...else...if格式实现
            ③为每种判断设置对应的条件
            ④为每种判断设置对应的奖励
            //95~100  自行车一辆
            //90~94   游乐场玩一天
            //80~89   变形金刚一个
            //80-     继续加油

            Scanner sc = new Scanner(System.in);
            System.out.println("请输入一个整数表示小明成绩");
            int score = sc.nextInt();
            if(score >= 0 && score <= 100){
                if(score >= 95 && score <= 100){
                    System.out.println("自行车");
                }else if(score >= 90 && score <= 94){
                    System.out.println("游乐场一天体验卡");
                }else if(score >= 80 && score <= 89){
                    System.out.println("变形金刚");
                }else{
                    System.out.println("继续加油");
                }
            }else System.out.println("当前录入成绩不合法");
        */

        /*
            double price = 1000;
            double afterPrice;
            Scanner sc = new Scanner(System.in);
            System.out.println("请录入会员级别：");
            int ranking = sc.nextInt();
            if(ranking == 1){
                System.out.println("实际支付：" + price * 0.9);
            }else if(ranking == 2){
                System.out.println("实际支付：" + price * 0.8);
            }else if(ranking == 3){
                System.out.println("实际支付：" + price * 0.7);
            }else{
                System.out.println("实际支付：" + price);
            }
        */

        /*
            #### 练习：运动计划
            - 需求：键盘录入星期数，显示今天的减肥活动。
              周一：跑步
              周二：游泳
              周三：慢走
              周四：动感单车
              周五：拳击
              周六：爬山
              周日：好好吃一顿
        */

        /*Scanner scanner = new Scanner(System.in);
        System.out.println("请录入星期");
        int week = scanner.nextInt();
        switch(week){
            case 1:
                System.out.println("跑步");break;
            case 2:
                System.out.println("游泳");break;
            case 3:
                System.out.println("慢走");break;
            case 4:
                System.out.println("动感单车");break;
            case 5:
                System.out.println("拳击");break;
            case 6:
                System.out.println("爬山");break;
            case 7:
                System.out.println("好好吃一顿");break;
            default:
                System.out.println("没有这个星期");break;
        }*/

        /*int number = 2;
        switch(number){
            case 1 -> {
                System.out.println("一");
            }
            case 2 -> {
                System.out.println("二");
            }
            case 3 -> {
                System.out.println("三");
            }
            default -> {
                System.out.println("没有这种选项");
            }
        }*/

        /*需求：键盘录入星期数，输出工作日、休息日。(1-5) 工作日，(6-7)休息日。
        //1.录入星期数
        Scanner sc = new Scanner(System.in);
        System.out.println("请录入一个整数表示星期");
        int x = sc.nextInt();
        //2.利用switch判断
        switch (x){
            case 1,2,3,4,5 -> System.out.println("工作日");
            case 6,7 -> System.out.println("休息日");
            default -> System.out.println("没有这个星期");
        }*/

        /*需求：求1-5之间的数据和，并把求和结果在控制台输出*/
        /*int sum = 0; //进行累加
        for(int i = 1; i <= 100;i++){
            System.out.println(i);
            sum += i;
        }

        System.out.println(sum);*/

        //需求：求1-100之间的偶数和，并把求和结果在控制台输出
        /*int sum = 0;
        for (int i = 1; i <= 100; i++) {
            if(i % 2 == 0){
                sum += i;
            }
        }
        System.out.println(sum);*/

        //需求：键盘录入两个数字，表示一个范围。
        //统计这个范围中，既能被3整除，又能被5整除数字有多少个？
        /*Scanner sc = new Scanner(System.in);
        System.out.println("请录入一个数字表示范围的开始");
        int start = sc.nextInt();
        System.out.println("请录入一个数字表示范围的结束");
        int end = sc.nextInt();
        int count = 0;
        for (int i = start; i <= end; i++) {
            if(i % 3 == 0 && i % 5 == 0) {
                System.out.println(i);
                count++;
            }
        }

        System.out.println(count);*/

        //珠峰折纸
        /*double height = 8844430;
        double paper = 0.1;
        int count = 0;
        while(paper<height){
            paper = paper * 2;
            count++;

        }
        System.out.println(count);*/

        /*
            //1.定义一个变量表示珠穆朗玛峰的高度
            int height = 8844430;
            //2.定义一个变量表示纸张的厚度
            double paper = 0.1;

            //定义一个计数器（变量），用来统计折叠的次数
            int count = 0;

            //3.循环折叠纸张
            //只有纸张的厚度 < 穆朗玛峰的高度 循环才继续，否则循环就停止
            //坑：只有判断为真，循环才会继续
            while(paper < height){
                //折叠纸张
                paper = paper * 2;
                count++;
            }

            //4.打印一下纸张的厚度
            System.out.println(count);//27
        */
    }
}
