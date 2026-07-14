package sortCode;

public class QuickSortDemo {
    public static void main(String[] args) {
        /*
            快速排序：
                第一轮：以0索引的数字为基准数，确定基准数在数组中正确的位置。
                比基准数小的全部在左边，比基准数大的全部在右边。
                后面以此类推。
        */
        int[] arr = {6, 2, 7, 9, 3, 1, 4, 5, 10, 8};
        QuickSort(arr,0, arr.length - 1);

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " " + "\n");
        }
    }

    public static void QuickSort(int[] arr, int i, int j){
        //定义两个变量记录要查找的范围
        int start = i;
        int end = j;

        //记录基准数baseNum
        int baseNum = arr[i];

        if (start >= end) {
            return;
        }

        //利用循环找到要交换的数字
        while(start != end){
            //利用end，从后往前开始找，找比基准数小的数字
            while(true){
                if(start >= end || baseNum > arr[end]){
                    break;
                }
                end--;
            }

            //利用start，从前往后开始找，找比基准数大的数字
            while (true){
                if(start >= end || baseNum < arr[start]){
                    break;
                }
                start++;
            }

            //把end和start指向的元素进行交换
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
        }

        //当start和end指向了同一个元素的时候，那么上面的循环就会结束
        //表示已经找到了基准数在数组中应存入的位置
        //基准数归位
        int temp = arr[start];
        arr[start] = arr[i];
        arr[i] = temp;

        //确定6左边的范围，重复刚刚所做的事情
        QuickSort(arr, i, start - 1);
        //确定6右边的范围，重复刚刚所做的事情
        QuickSort(arr, start + 1, j);
    }
}
