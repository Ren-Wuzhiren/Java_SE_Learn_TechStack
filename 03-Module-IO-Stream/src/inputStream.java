import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class inputStream {
    public static void main(String[] args) throws IOException {
        /*
            1.概述:字节输入流 InputStream, 是一个抽象类
              子类:FileInputStream

            2.作用:读数据,将数据从硬盘上读到内存中来

            3.构造:
              FileInputStream(File file)
              FileInputStream(String path)

            4.方法:
              int read()   一次读一个字节,返回的是读取的字节
              int read(byte[] b)  一次读取一个字节数组,返回的是读取的字节个数
              int read(byte[] b, int off, int len)  一次读取一个字节数组一部分,返回的是读取的字节个数
              void close()  关闭资源
         */


        //method01();
        method02();
    }

    private static void method01() throws IOException {
        FileInputStream fis1 = new FileInputStream("D:\\develop\\Demo\\Module21\\2.txt");
        int data1 = fis1.read();
        System.out.println("data1 = " + data1);
        int data2 = fis1.read();
        System.out.println("data2 = " + data2);
        int data3 = fis1.read();
        System.out.println("data3 = " + data3);

        int len;
        while((len = fis1.read()) != -1) {
            System.out.println((char)len);
        }
    }

    private static void method02() throws IOException {
        FileInputStream fis2 = new FileInputStream("D:\\develop\\Demo\\Module21\\2.txt");
        byte[] bytes = new byte[15];

        int len1 = fis2.read(bytes);
        System.out.println("len1 = " + len1);
        System.out.println(new String(bytes, 0, len1) + '\n');

        int len2 = fis2.read(bytes);
        System.out.println("len2 = " + len2);
        System.out.println(new String(bytes, 0, len2) + '\n');

        int len3 = fis2.read(bytes);
        System.out.println("len3 = " + len3);
        System.out.println(new String(bytes, 0, len3) + '\n');

        fis2.close();
    }
}
