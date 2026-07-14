public class practise1 {
    public static void main(String[] args) {
        //1.使用直接赋值

        //2.new方式
        //空参构造
        String s2 = new String();
        System.out.println("@" + s2 + "!");

        //传递一个字符数组，根据字符数组的内容再创建一个新的字符串对象
        char[] chars = {'a','b','c','d'};
        String s3 = new String(chars);
        System.out.println(s3);

        byte[]bytes = {97,98,99,100};
        String s4 = new String(bytes);
        System.out.println(s4);
    }
}
