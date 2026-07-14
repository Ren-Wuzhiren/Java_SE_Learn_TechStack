package Map;

import java.util.HashMap;
import java.util.Map;

public class MapDemo3 {
    public static void main(String[] args) {
        //创建集合
        Map<String, String> map = new HashMap<>();

        //添加对象
        map.put("1","a");
        map.put("2","b");
        map.put("3","c");
        map.put("4","d");

        //遍历（lambda）
        map.forEach((key, value) -> {System.out.println(key + " = " + value);});
    }
}
