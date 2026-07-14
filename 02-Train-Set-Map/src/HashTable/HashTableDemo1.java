package HashTable;

import java.util.Collection;
import java.util.Hashtable;
import java.util.Set;

public class HashTableDemo1 {
    public static void main(String[] args) {
        //1.创建集合
        Hashtable <String, String> ht = new Hashtable<>();

        //2.添加对象
        ht.put("reinforce", "improve");
        ht.put("delightful", "pleasure");
        ht.put("delightful", "joyful");
        ht.put("responsibility", "obligation");

        //3.循环遍历
        ht.forEach((s1, s2) -> {
                Set<String> key = ht.keySet();
                Collection<String> values = ht.values();
                System.out.println(key);
                System.out.println("========================");
                System.out.println(values);
                System.out.println("========================");
            }
        );
    }
}
