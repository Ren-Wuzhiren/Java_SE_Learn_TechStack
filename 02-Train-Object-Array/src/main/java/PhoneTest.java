public class PhoneTest {
    public static void main(String[] args) {
        /*
            定义数组存储3部手机对象。
            手机的属性：品牌，价格，颜色。
            要求，计算出三部手机的平均价格
        */

        //创建一个数组
        Phone[] arr = new Phone[3];

        //创建手机对象
        Phone p1 = new Phone("华为", 1999, "黑色");
        Phone p2 = new Phone("小米", 5999, "白色");
        Phone p3 = new Phone("iPhone", 13999, "星宇橙");

        //把手机对象添加到数组当中
        arr[0] = p1;
        arr[1] = p2;
        arr[2] = p3;

        //获取三部手机平均价格
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            Phone phone = arr[i];
            sum = sum + phone.getPrice();
        }

        //求平均值
        int avg = 0;
        avg = sum / arr.length;
        System.out.println(avg);
    }
}
