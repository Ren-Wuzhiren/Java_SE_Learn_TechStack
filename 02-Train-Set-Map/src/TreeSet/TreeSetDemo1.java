package TreeSet;

import java.util.Iterator;
import java.util.TreeSet;

public class TreeSetDemo1 {
    public static void main(String[] args) {
        //1.创建集合对象
        TreeSet<Integer> ts = new TreeSet<>();

        //2.添加元素
        ts.add(1);
        ts.add(2);
        ts.add(3);
        ts.add(4);
        ts.add(5);

        //3.遍历元素

        //迭代器
        Iterator<Integer> it = ts.iterator();
        while(it.hasNext()){
            int s = it.next();
            System.out.println(s);
        }

        System.out.println("-------------------");

        //增强for循环
        for (Integer t : ts) {
            System.out.println(t);
        }

        System.out.println("-------------------");

        //λ表达式
        ts.forEach(integer -> System.out.println(integer));
    }
}
