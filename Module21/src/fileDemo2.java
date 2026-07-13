import java.io.FileReader;
import java.io.IOException;

public class fileDemo2 {
    public static void main(String[] args) throws IOException {
        // 1.概述:字符输入流 -> Reader -> 是一个抽象类
        // 子类:FileReader
        // 2.作用:将文本文档中的内容读取到内存中来
        // 3.构造:
        // FileReader(File file)
        // FileReader(String path)
        // 4.方法:
        // int read() -> 一次读取一个字符,返回的是读取字符对应的int值
        // int read(char[] cbuf) -> 一次读取一个字符数组,返回的是读取个数
        // int read(char[] cbuf, int off, int len) -> 一次读取一个字符数组一部分,返回的是读取个数
        // cbuf:读取的数组
        // off:从数组的哪个索引开始读
        // len:读多少个
        // void close() -> 关闭资源
        method01();
        method02();
    }

    private static void method02() throws IOException {
        FileReader fr = new FileReader("D:\\develop\\Demo\\Module21\\2.txt");
        int len;
        while((len = fr.read()) != -1) {
            System.out.println((char)len);
        }
    }

    private static void method01() throws IOException {
        FileReader fr = new FileReader("D:\\develop\\Demo\\Module21\\2.txt");
        char[] chars = new char[6];
        int len;
        while((len = fr.read(chars)) != -1) {
            System.out.println(new String(chars, 0, len));
        }
    }
}
