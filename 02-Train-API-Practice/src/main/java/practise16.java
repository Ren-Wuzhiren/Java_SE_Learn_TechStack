import java.util.StringJoiner;

public class practise16 {
    public static void main(String[] args) {
        //1.创建一个对象，并指定中间的间隔符号
        StringJoiner sj = new StringJoiner(",","[","]");

        //2.添加元素
        sj.add("aaa").add("bbb").add("ccc");
        int len = sj.length();
        String str = sj.toString();


        //3.打印结果
        System.out.println(sj);//[aaa,bbb,ccc]
        System.out.println(len);//15
        System.out.println(str);//[aaa,bbb,ccc]
    }
}
