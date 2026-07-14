package sortCode;

public class RecursionDemo3 {
    public static void main(String[] args) {
        int sum = getFactorialRecursion(5);
        System.out.println(sum);
    }

    public static int getFactorialRecursion(int num){
        if(num == 1){
            return 1;
        }

        return num * getFactorialRecursion(num - 1);
    }
}
