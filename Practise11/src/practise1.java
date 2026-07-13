import java.lang.reflect.Array;
import java.util.ArrayList;

public class practise1 {
    public static void main(String[] args) {
        //1.创建集合的对象
        //泛型：限定集合中存储数据的类型

        //此时我们创建的ArrayList的对象, 而ArrayList是Java已经写好的一个类
        //这个类在底层做了一些处理
        //打印对象不是地址值, 而是集合中存储数据内容
        //在展示的时候会拿[]把所有的数据进行包裹
        ArrayList<String> list = new ArrayList<>();

        //2.添加元素
        boolean result = list.add("aaa");//0
        list.add("bbb");//1
        list.add("ccc");//2
        list.add("ddd");//3

        //3.删除元素
        //System.out.println(result);
        //String str = list.remove(2);
        //System.out.println(str);

        //4.修改元素
        /*
            String result = list.set(1, "ANDORXOR");
            System.out.println(result);
        */

        //5.查询元素
        /*
            String s = list.get(1);
            System.out.println(s);
        */

        //遍历
        for (int i = 0; i < list.size(); i++) {
            String str = list.get(i);
            System.out.println(str);
        }

        System.out.println(list);

    }
}
