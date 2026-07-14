package LambdaDemo;

import java.util.Arrays;
import java.util.Comparator;

public class LanbdaDemo2 {
    public static void main(String[] args) {

        Integer[] arr = {2,7,4,9,5,6,0,1,8,3};

        /*
            lambda表达式：
            1.参数类型可以省略不写
            2.如果只有一个参数，参数类型可以省略，同时()可以省略
            3.如果lambda表达式的方法体只有一行，大括号，分号，return可以省略不写，需要同时省略

            Arrays.sort(arr,(Integer o1, Integer o2) -> {
                return o2 - o1;
            });
        */

        Arrays.sort(arr, ((o1, o2) -> o2 - o1));
        System.out.println(Arrays.toString(arr));

        String[] arr1 = {"a","by","ass","gulp"};
        /*
            Arrays.sort(arr1, new Comparator<String>() {
                @Override
                public int compare(String o1, String o2) {
                    return o1.length() - o2.length();
                }
            });
        */

        Arrays.sort(arr1, ((o1, o2) -> o2.length() - o1.length()));

        System.out.println(Arrays.toString(arr1));
    }
}
