package StringMethod;

public class Demo1 {
    public static void main(String[] args) {
        //boolean equals(String s) -> 比较字符串内容
        //boolean equalsIgnoreCase(String s) -> 比较字符串内容,忽略大小写

        String s1 = "doxy";
        String s2 = "Doxy";
        /*
            if (s1.equals(s2)) {
                System.out.println("是doxy");
            } else {
                System.out.println("不是doxy");
            }
        */

        if (s1.equalsIgnoreCase(s2)) {
            System.out.println("是Doxy");
        } else {
            System.out.println("不是doxy");
        }

    }
}
