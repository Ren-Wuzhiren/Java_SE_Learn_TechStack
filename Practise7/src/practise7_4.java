public class practise7_4 {
    public static void main(String[] args) {
        //把一个数组中的元素复制到另一个新数组中去。

        /*
            定义一个老数组
            定义一个新数组
            遍历老数组获得数据，将老数组的数据赋值给新数组的数据
        */

        int[] arr = {1,2,3,4,5};
        int[] newArr = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            //i表示老数组的索引，也可以表示新数组的每一个索引
            //arr[i]表示老数组的元素
            newArr[i] = arr[i];
        }

        for (int i = 0; i < newArr.length; i++) {
            System.out.println(newArr[i]);
        }
    }
}
