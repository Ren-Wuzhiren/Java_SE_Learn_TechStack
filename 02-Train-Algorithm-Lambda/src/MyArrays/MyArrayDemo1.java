package MyArrays;

import java.util.Arrays;

public class MyArrayDemo1 {
    public static void main(String[] args) {
        //toString：将数组变成字符串
        System.out.println("--------------------toString--------------------");
        int[] arr = {1,2,3,4,5,6,7,8,9,10};
        System.out.println(Arrays.toString(arr));

        /*
            binarySearch：二分法查找元素
            细节1：二分查找的前提：数组中的元素必须是有序的，数组中的元素必须是升序的
            细节2：如果要查找的元素是存在的，那么返回的是真正的索引
            但是：如果要查找的元素是不存在的，返回的是 - 插入点 - 1
            为什么要-1呢？
            解释：如果此时，查找数字0，那么返回的是-0，就会出现问题
        */

        System.out.println("--------------------binarySearch--------------------");
        System.out.println(Arrays.binarySearch(arr, 10));
        System.out.println(Arrays.binarySearch(arr, 2));
        System.out.println(Arrays.binarySearch(arr, 30));

        /*
            copyOf：拷贝数组
            参数一：老数组
            参数二：新数组的长度
            方法的底层会根据第二个参数来创建新的数组
            如果新数组的长度小于老数组的长度，会部分拷贝
            如果新数组的长度等于老数组的长度，会完全拷贝
            如果新数组的长度大于老数组的长度，会补上默认初始值
        */

        System.out.println("--------------------copyOf--------------------");
        int[] newArr1 = Arrays.copyOf(arr, 5);
        System.out.println(Arrays.toString(newArr1));

        /*
            copyOfRange：拷贝数组（指定范围）
            细节：包头不包尾，包左不包右
        */

        System.out.println("--------------------copyOfRange--------------------");
        int[] newArr2 = Arrays.copyOfRange(arr, 0, 10);
        System.out.println(Arrays.toString(newArr2));

        //fill：填充数组
        System.out.println("--------------------fill--------------------");
        Arrays.fill(arr,100);
        System.out.println(Arrays.toString(arr));
    }
}
