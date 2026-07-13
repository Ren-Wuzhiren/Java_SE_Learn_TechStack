public class practise13 {
    public static void main(String[] args) {
        //1.创建对象
        StringBuilder stringBuilder = new StringBuilder("汉字");

        //2.添加元素
        /*
            stringBuilder.append(1);
            stringBuilder.append(2.3);
            stringBuilder.append(true);
        */

        //反转
        stringBuilder.reverse();

        //获取长度
        int len = stringBuilder.length();
        System.out.println(len);

        //打印
        //普及：因为StringBuilder是Java已经写好的类
        //java在底层对他做了一些特殊处理
        //打印对象不是地址而是属性值
        System.out.println(stringBuilder);

    }
}
