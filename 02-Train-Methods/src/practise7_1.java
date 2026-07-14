import java.util.Scanner;

public class practise7_1 {
    public static void main(String[] args) {
        /*
            需求:
            机票价格按照淡季旺季、头等舱和经济舱收费、输入机票原价、月份和头等舱或经济舱。
            按照如下规则计算机票价格：旺季（5-10月）头等舱9折，经济舱8.5折，淡季（11月到来年4月）头等舱7折，经济舱6.5折
        */


        //录入机票原价，月份，头等舱/经济舱
        /*
            原价：price
            月份：month
            种类：varieties（0：头等舱，1：经济舱）
        */

        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入机票原价");
        int price = scanner.nextInt();
        System.out.println("请输入当前月份");
        int month = scanner.nextInt();
        System.out.println("请输入当前购买的舱位");
        int varieties = scanner.nextInt();

        //判断月份是旺季还是淡季
        /*
            旺季：month >= 5 && month <= 10
            淡季：(month >= 11 && month <= 12) || (month >= 1 && month <= 4)
        */

        //Ctrl+Alt+M:自动抽取
        if(month >= 5 && month <= 10){
            //旺季
            //getPrice(price, varieties,0.9, 0.85);
            System.out.println("请录入机票种类");
            price = getPrice(varieties, price, 0.9, 0.85);
        }else if((month >= 11 && month <= 12) || (month >= 1 && month <= 4)){
            //淡季
            //getPrice(price, varieties,0.7, 0.65);
            System.out.println("请录入机票种类");
            price = getPrice(varieties, price, 0.7, 0.65);
        }else{
            //非法数据
            System.out.println("键盘录入月份不合法");
        }

        System.out.println(price);

        //判断机票种类（1:经济舱/0:头等舱）
        /*
            System.out.println("请录入机票种类");
            if(varieties == 0){
                //头等舱
                price = (int)(price * 0.9);
            }else if(varieties == 1){
                //经济舱
                price = (int)(price * 0.85);
            }else{
                System.out.println("没有这个仓位");
            }
        */

        //根据实际情况计算对应价格

    }
    public static int getPrice(int varieties, int price, double x, double x1) {
        if (varieties == 0) {
            //头等舱
            price = (int) (price * x);
        } else if (varieties == 1) {
            //经济舱
            price = (int) (price * x1);
        } else {
            System.out.println("没有这个仓位");
        }
        return price;
    }
    //1.根据舱位和折扣计算最终票价
    //2.我需要原价 舱位 头等舱折扣 经济舱折扣
    //3.方法调用处需要这个结果
    /*
        public static int getPrice(int price, int varieties, double v0, double v1){
            if(varieties == 0){
                //头等舱
                price = (int)(price * v0);
            }else if(varieties == 1){
                //经济舱
                price = (int)(price * v1);
            }else{
                System.out.println("没有这个仓位");
            }
            return price;
    */
}
