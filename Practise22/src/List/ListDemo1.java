package List;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.Consumer;

public class ListDemo1 {
    public static void main(String[] args) {
        /*
            List系列集合独有方法：
            void add(int index, E elem)
            E remove(int index)
            E set(int index, E elem)
            E get(int index)
        */

        //1.创建一个集合
        List<String> list1 = new ArrayList<>();

        //2.添加元素
        list1.add("111");
        list1.add("222");
        list1.add("333");

        System.out.println(list1);

        //在集合中的指定位置插入指定元素
        //细节：原来索引上的元素会依次往后移
        list1.add(0, "000");
        System.out.println(list1);

        //3.修改元素
        list1.set(2,"aaa");
        System.out.println(list1);

        //4.获取元素
        String s1 = list1.get(2);
        System.out.println(s1);

        /*
            List系列集合独有遍历方式：
            1.迭代器
            2.列表迭代器
            3.增强for
            4.Lambda表达式
            5.普通for循环
        */

        List<String> list2 = new ArrayList<>();
        list2.add("aaa");
        list2.add("bbb");
        list2.add("ccc");

        //1.迭代器
        /*
            Iterator<String> it = list2.iterator();
            while(it.hasNext()){
                String str = it.next();
                System.out.println(str);
            }
        */

        //2.增强for
        //下面的变量s，其实就是一个第三方的变量而已
        //在循环的过程中，依次表示集合中的每一个元素

        for(String s2 : list2){
            System.out.println(s2);
        }

        //3.Lambda表达式
        //forEach方法的底层其实就是一个循环遍历，依次得到集合中的每一个元素
        //并把每一个元素传递给下面的accept方法
        //accept方法的形参s，以此表示集合中的每一个元素
        list2.forEach(s3 -> System.out.println(s3));

        //4.列表迭代器
        ListIterator<String> it = list2.listIterator();
        while(it.hasNext()){
            String str = it.next();
            if ("222".equals(str)){
                it.add("666");
            }
            System.out.println(str);
        }
    }
}
