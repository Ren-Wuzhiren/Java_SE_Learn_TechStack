import java.util.Scanner;

public class practise9 {
    public static void main(String[] args) {
        /*
            把2135变成：零佰零拾零万贰仟壹佰叁拾伍元
            把789变成：零佰零拾零万零仟柒佰捌拾玖元
        */
        int money;
        Scanner scanner = new Scanner(System.in);
        System.out.println("请录入一个金额");
        money = scanner.nextInt();
        while(true){
            if (money >= 0 && money <= 9999999) {
                break;
            }else{
                System.out.println("金额无效");
            }
        }

        //定义变量表示钱的大写
        String moneyStr = "";
        while(true){
            //从右至左获取数据，右侧是个位
            int ge = money % 10;
            String capitalNumber = getCapitalNumber(ge);

            //把转换后的大写拼接到str里
            moneyStr = capitalNumber + moneyStr;

            //去掉刚刚获取的数据
            money = money / 10;
            //如果数字上每一位获取到，money记录为0，循环结束
            if(money == 0){
                break;
            }
        }

        //3.在前面补0，补齐7位
        //count记录补0的个数
        int count = 7 - moneyStr.length();
        for (int i = 0; i < count; i++) {
            moneyStr = "零" + moneyStr;
        }

        System.out.println(moneyStr);

        //4.插入单位
        //定义一个数组表示单位
        String[] arr = {"佰","拾","万","仟","佰","拾","元"};
        String result = "";
        for (int i = 0; i < moneyStr.length(); i++) {
            char c = moneyStr.charAt(i);
            //把大写数字和单位拼接到result中
            result = result + c + arr[i];
        }
        System.out.println(result);
    }

    public static String getCapitalNumber(int num){
        //定义数组，让数字和中文大写产生对应关系
        String[] arr = {"零","壹","贰","叁","肆","伍","陆","柒","捌","玖"};
        //返回结果
        return arr[num];
    }
}
