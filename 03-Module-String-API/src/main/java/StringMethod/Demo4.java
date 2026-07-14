package StringMethod;

public class Demo4 {
    public static void main(String[] args) {
        //1.char[] toCharArray() -> 将字符串转成char数组
        //2.byte[] getBytes() -> 将字符串转成byte数组
        //3.String replace(CharSequence c1,CharSequence c2)-> 替换字符
        //CharSequence->String的接口
        //4.byte[] getBytes(String charsetName) -> 按照指定的编码将字符串转成byte数组

        String s1 = "gulp";
        char[] charArray = s1.toCharArray();
        for (int i = 0; i < s1.length(); i++) {
            System.out.println(charArray[i]);
        }

        System.out.println("=======================");

        String replace = s1.replace('g', 'k');
        System.out.println(replace);


    }
}
