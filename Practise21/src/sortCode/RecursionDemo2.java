package sortCode;

public class RecursionDemo2 {
    public static void main(String[] args) {
        int sum = getSum(100);
        System.out.println(sum);
    }

    public static int getSum(int num){
        if(num == 1){
            return 1;
        }

        return num + getSum(num - 1);
    }
}
