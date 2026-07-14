package LambdaDemo;

public class LambdaDemo1{
    //lambda表达式使用方法be like：
    public static void main(String[] args) {
        method(()-> {
                System.out.println("正在游泳~~~");
            }
        );
    }

    public static void method(Swim s){
        s.swimming();
    }
}
