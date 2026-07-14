package TreeSet;

import java.util.TreeSet;

public class TreeSetDemo3 {
    public static void main(String[] args) {
        //比较器comparator用法：

        //创建集合
        TreeSet<String> ts = new TreeSet<>((o1, o2) -> {
                //o1：当前要添加的元素
                //o2：已经已经在红黑树存在的元素
                int i = o1.length() - o2.length();
                i = i == 0 ? 0 : i;
                return i;
            }
        );

        //添加元素
        ts.add("t+pazolite");
        ts.add("aoi");
        ts.add("laur");
        ts.add("chroma");

        //打印元素
        System.out.println(ts);
    }
}
