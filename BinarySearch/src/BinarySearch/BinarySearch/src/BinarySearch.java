package BinarySearch;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BinarySearch {
    public static void main(String[] args) {

        /*
            int i = 0;
            int j = Integer.MAX_VALUE - 1;

            int m = (i + j) / 2;

            System.out.println(m);
            i = m + 1;


            System.out.println(i);
            System.out.println(j);
            System.out.println(i + j);

            m = (i + j) >>> 1;
            System.out.println(m);
        */

    }

    public static int BinarySearchBasic(int[] a, int target){
        //设置指针和初值
        int i = 0, j = a.length - 1;
        while (i <= j) {
            //范围内有东西
            int m = (i + j) /2;
            if (target < a[m]) {
                //目标在左边
                j = m - 1;
            }else if(target > a[m]){
                //目标在右边
                i = m + 1;
            }else{
                //找到了
                return m;
            }
        }
        return -1;
    }

    /*
        问题1：为什么是i<=j意味着区间内有没比较的元素，而不是i<j？
            i==j意味着i, j它们指向的元素也会参与比较
            i<j只意味着m指向的元素参与比较

        问题2：(i + j) / 2有没有问题？
        问题3：都写成小于号有什么好处？
    */

    public static int BinarySearchAlternative(int[] a, int target){
        int i = 0, j = a.length;      //第一处
        while (i < j) {
            int m = (i + j) >>> 1;    //第二处
            if (target < a[m]) {
                j = m;                //第三处
            }else if(target > a[m]){
                i = m + 1;
            }else{
                return m;
            }
        }
        return -1;
    }
}
