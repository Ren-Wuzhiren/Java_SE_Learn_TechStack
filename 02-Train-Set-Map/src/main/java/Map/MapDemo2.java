package Map;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class MapDemo2 {
    public static void main(String[] args) {
        //1.创建集合
        Map <String, String> map = new HashMap<>();

        //2.添加对象
        map.put("Vulcanus", "Team Grimoire");
        map.put("Astral Quantization", "DJ Grimoire");
        map.put("Suito", "Aoi & NIWASHI");

        //3.键值对对象遍历

        //3.1 通过一个方法获取所有的键值对对象，返回一个Set集合
        Set<Map.Entry<String, String>> entries = map.entrySet();

        //3.2 遍历entries这个集合，去得到里面的每一个键值对对象
        for (Map.Entry<String, String> entry : entries) {
            //3.3 利用entry调用get方法获取键和值
            String key = entry.getKey();
            String value = entry.getValue();
            System.out.println(entry);
            System.out.println(key);
            System.out.println(value);
        }
    }
}
