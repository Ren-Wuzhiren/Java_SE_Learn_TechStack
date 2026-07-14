package Collection;

import java.util.ArrayList;
import java.util.Collection;

public class CollectionDemo1 {
    public static void main(String[] args) {


        //注意：
        //Collection是一个接口，我们不能直接创造它的对象
        //所以，现在我们学习他的方法时，只能创建它实现类的对象
        //实现类：ArrayList

        Collection<String> coll = new ArrayList<>();


        /*
            细节1：如果我们要往List系列集合添加数据，
                    那么方法永远返回true，因为list系列是允许元素重复的
            细节2：如果我们要往Set系列集合中添加数据，
                    如果当前要添加的元素不存在，方法返回true，
                    如果当前要添加的元素已经存在，方法返回false（因为Set系列集合不允许重复）

        */

        //1.添加元素
        coll.add("aaa");
        coll.add("bbb");
        coll.add("ccc");
        System.out.println(coll);

        //2.清空
        //coll.clear();
        //System.out.println(coll);

        //3.删除
        //细节1：因为Collection里面定义的是共性的方法，所以此时不能通过索引进行删除，只能通过元素的对象进行删除
        //细节2：方法会有一个布尔类型的返回值，删除成功返回true
        //      如果删除对象不存在，返回false表示删除失败
        coll.remove("aaa");
        System.out.println(coll);

        //4.判断元素是否包含
        //细节：底层是依赖equals方法进行判断是否存在的
        //所以，如果集合中存储的是自定义对象，也想通过contains方法来判断是否包含
        // 那么在Javabean类中，一定要重写equals方法

        boolean result = coll.contains("bbb");
        System.out.println(result);

        //5.判断元素是否为空
        boolean result1 = coll.isEmpty();
        System.out.println(result1);

        //6.判断集合长度
        int result2 = coll.size();
        System.out.println(result2);
    }
}
