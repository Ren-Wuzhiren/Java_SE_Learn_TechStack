package Map;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;

public class MapDemo1 {
    public static void main(String[] args) {
        /*
            添加元素        V put(K key,V value)
            根据键删除键值对元素      V remove(Object key)
            移除所有的键值对元素      void clear
            判断集合是否包含指定的键        boolean containsKey(Object key)
            判断集合是否包含指定的值        boolean containsValue(Object value)
            判断集合是否为空        boolean isEmpty()
            集合的长度,也就是集合中键值对的个数      int size
        */

        //map集合的第一种遍历方式：

        Map<String, String> map = new HashMap<>();

        map.put("Ilot", "Hopper");
        map.put("Aoi", "NIWASHI");
        map.put("Para", "Alkaid");

        //map.remove("Aoi");

        //map.clear();

        //boolean result1 = map.containsKey("Para");
        //System.out.println(result1);

        //boolean result2 = map.containsValue("Hopper");
        //System.out.println(result2);

        //boolean result3 = map.isEmpty();
        //System.out.println(result3);

        //int size = map.size();
        //System.out.println(size);

        //System.out.println(map);

        //1.iterator遍历
        Set<String> key = map.keySet();

        Iterator<String> it = key.iterator();
        while(it.hasNext()) {
            System.out.println(it.next());
        }

        System.out.println("==================");

        //2.增强for循环
        for (String k : key) {
            System.out.println(k);
            String value = map.get(k);
            System.out.println(value);
        }

        System.out.println("==================");

        //3.lambda表达式
        key.forEach(s1 -> {System.out.println(s1);});
        key.forEach(s2 -> {
                String value = map.get(s2);
                System.out.println(value);
            }
        );
    }
}
