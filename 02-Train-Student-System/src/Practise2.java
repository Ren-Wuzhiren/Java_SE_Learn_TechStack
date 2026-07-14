import java.util.ArrayList;

public class Practise2 {
    public static void main(String[] args) {
        //创建一个存储字符串的集合，存储3个字符串元素，使用程序实现在控制台遍历该集合

        //1.创建集合
        ArrayList<String> list = new ArrayList<>();

        //2.添加元素
        list.add("vagina");
        list.add("penis");
        list.add("dick");
        list.add("condom");

        //3.遍历
        System.out.print("[");
        for (int i = 0; i < list.size(); i++) {
            if(i == list.size() - 1){
                System.out.print(list.get(i));
            }else{
                System.out.print(list.get(i)+ ", ");
            }
        }
        System.out.print("]");
    }
}
