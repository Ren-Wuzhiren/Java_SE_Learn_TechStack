package searchCode;

public class basicSearchDemo1 {
    public static void main(String[] args) {
        //基本查找
        //核心：
        //从索引0开始往后查找

        //需求：定义一个方法利用基本查找，查询某个元素是否存在
        //数据如下：{131, 127, 147, 81, 103, 23, 7, 79}

        int [] arr = {131, 127, 147, 81, 103, 23, 7, 79};
        System.out.println(basicSearch(arr, 81));

    }


    //参数：
    //1.数组
    //2.要查找的元素

    //返回值：
    //元素是否存在
    public static boolean basicSearch(int[] arr, int num){
        //利用基本查找来查找num在数组中是否存在
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] == num){
                return true;
            }
        }

        return false;
    }
}
