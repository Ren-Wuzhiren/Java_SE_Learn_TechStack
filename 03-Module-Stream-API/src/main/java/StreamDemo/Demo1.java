package StreamDemo;

import java.util.ArrayList;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class Demo1 {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        list.add("张无忌");
        list.add("张三丰");
        list.add("张大彪");
        list.add("吕不韦");
        list.add("张三");
        list.add("赵姬");
        list.add("张翠山");
        list.add("嫪毐");

        //将list转换成stream流
        Stream<String> stream = list.stream();
        //需求1:筛选出姓张的人
        //需求2:筛选出三个字的张姓人物
        //需求3.遍历集合,将三个字姓张的打印出来
        /*
            stream.filter(new Predicate<String>() {
                @Override
                public boolean test(String s) {
                    return s.startsWith("张");
                }
            }).filter(new Predicate<String>() {
                @Override
                public boolean test(String s) {
                    return s.length() == 3;
                }
            }).forEach(new Consumer<String>() {
                @Override
                public void accept(String s) {
                    System.out.println(s);
                }
            });
        */

        //改写成lambda表达式
        stream.filter(s -> s.startsWith("张"))
                .filter(s -> s.length() == 3)
                .forEach(s -> System.out.println(s));
    }
}
