public class Practise7_2 {
    public static void main(String[] args) {
        //判断101~200之间有多少个素数，并输出所有素数。

        //思路1
        int count = 0;
        for (int i = 101; i <200 ; i++) {
            boolean flag = true;
            for (int j = 2; j < i; j++) {
                //j:2~99之间的每一个数字
                if(i % j == 0){
                    flag = false;
                    //跳出内层循环
                    break;
                }

            }
            if(flag){
                System.out.println("当前数字" + i + "是质数");
                count++;
            }
        }

        System.out.println("一共有" + count + "个质数");
    }
}
