public class practise7_6_3 {
    public static void main(String[] args) {
        /*
            某系统的数字密码（大于0）。比如1983，采用加密方式进行传输，
            规则如下：
                每位数加上5
                再对10求余，
                最后将所有数字反转，
                得到一串新数。
                按照以上规则进行解密：
                比如1983加密之后变成8346，解密之后变成1983
        */

        //定义数组记录解密结果
        int[] arr = {8,3,4,6};
        for (int i = 0, j = arr.length - 1; i < j; i++, j--) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }

        //由于加密是通过对10取余的方式进行获取
        //所以，解密过程需要判断，0~4之间+10，5~9的数字不变
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] >= 0 && arr[i] <= 4){
                arr[i] += 10;
            }
        }
        
        //每一位-5
        for (int i = 0; i < arr.length; i++) {
            arr[i] -= 5;
        }

        int num = 0;
        for (int i = 0; i < arr.length; i++) {
            num = num * 10 + arr[i];
        }

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
