public class practise7_6_2 {
    public static void main(String[] args) {
        //需求：
        //把整数上的每一位都添加到数组当中
        //反向推导：

        //计算数组长度
        int num = 15369;
        //定义一个临时变量记录num值
        int temp = num;
        //定义一个变量进行统计
        int count = 0;
        while(num != 0){
            //每循环一次就去掉右边一个数字
            num = num / 10;
            count++;
        }

        //定义一个数组
        int[] arr = new int[count];
        int index = arr.length - 1;
        while(temp != 0){
            //获取temp里的每一位数组
            int ge = temp % 10;
            //去掉右边数字
            temp /= 10;
            //把获取到的个位添加到数组当中
            arr[index] = ge;
            //index要反过来添加
            index--;
        }
        
        //验证结果: 1 2 3 4 5
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
