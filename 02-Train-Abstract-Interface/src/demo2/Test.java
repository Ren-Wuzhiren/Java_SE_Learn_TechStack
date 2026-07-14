package demo2;

/*
    成员变量
        只能是常量，默认修饰符：public static final
    构造方法
        无
    成员方法
        只能是抽象方法，默认修饰符：public abstract
*/

import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        System.out.println(Inter.a);

        InterImpl ii = new InterImpl();
        ii.method();

        Scanner sc = new Scanner(System.in);
        sc.next();
    }
}
