import java.util.Arrays;

public class ArraysDemo1 {
    public static void main(String[] args) {
        int[] arr1 = {3, 8, 6, 9, 5, 2};
        System.out.println(Arrays.toString(arr1));

        Arrays.sort(arr1);
        System.out.println(Arrays.toString(arr1));

        int index = Arrays.binarySearch(arr1, 6);
        System.out.println("index = " + index);

        int[] newArr = Arrays.copyOf(arr1, 8);
        System.out.println("Arrays.toString(newArr) = " + Arrays.toString(newArr));
    }
}
