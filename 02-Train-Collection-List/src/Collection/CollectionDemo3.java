package Collection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class CollectionDemo3 {
    public static void main(String[] args) {
        //1.获取迭代器，创建对象
        Collection<String> coll = new ArrayList<>();

        coll.add("the");
        coll.add("raft");
        coll.add("taught");
        coll.add("me");

        //2.迭代器遍历
        Iterator<String> it = coll.iterator();

        while(it.hasNext()){
            String str = it.next();
            System.out.println(str);
        }
    }
}
