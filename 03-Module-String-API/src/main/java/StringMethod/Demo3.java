package StringMethod;

public class Demo3 {
    public static void main(String[] args) {
        /*
            int length() -> 获取字符串长度
            String concat(String s)-> 字符串拼接,返回新串儿
            char charAt(int index) -> 根据索引获取对应的字符
            int indexOf(String s) -> 获取指定字符串在大字符串中第一次出现的索引位置
            String subString(int beginIndex) -> 截取字符串,从指定索引开始截取到最后,返回新串儿
            String subString(int beginIndex,int endIndex) -> 截取字符串,从beginIndex开始到endIndex结束
                                                             含头不含尾,返回新串儿
        */

        String s1 = "fdsasdfjkllkj";
        int len = s1.length();
        System.out.println(len);

        System.out.println("========================");

        String s2 = "edcnjivfrbhu";
        String concat = s1.concat(s2);
        System.out.println(concat);

        System.out.println("========================");

        char ch2 = s2.charAt(11);
        System.out.println(ch2);

        System.out.println("========================");

        int position = s1.indexOf('d');
        System.out.println(position);

        System.out.println("========================");

        String ss1 = s1.substring(4);
        System.out.println(ss1);

        System.out.println("========================");

        String ss2 = s2.substring(5,12);
        System.out.println(ss2);

    }
}
