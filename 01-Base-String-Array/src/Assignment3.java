public class Assignment3 {
    public static void main(String[] args) {
        /*
            请定义一个方法用于判断一个字符串是否是对称的字符串
            并在主方法中测试方法
            例如："abcba"、"上海自来水来自海上"均为对称字符串。
        */

        String str1 = "abcba";
        String str2 = "上海自来水来自海上";
        boolean b1 = testStr(str1);
        boolean b2 = testStr(str2);
        System.out.println(b1);
        System.out.println(b2);

    }

    public static boolean testStr(String str){
        // 1.非空判断：为了程序的健壮，如果传递的是空值，返回false
        if(str == null){
            return false;
        }

        // 2、将字符串转换为StringBuilder类型
        StringBuilder sb = new StringBuilder(str);

        // 3.调用StringBuilder的reverse()方法将字符串反转。
        // 反转，再转成String
        String reStr = sb.reverse().toString();

        // 比较与原字符串是否相等
        // 相等返回true，不相等返回false，正好与equals的返回值一致，直接返回即可。
        return reStr.equals(str);
    }
}
