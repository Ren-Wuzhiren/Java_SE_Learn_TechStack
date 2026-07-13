import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class outputStream {
    public static void main(String[] args) throws IOException {
        /*
            1.概述:字节输出流,OutputStream 是一个抽象类
            子类: FileOutputStream
            2.作用:往硬盘上写数据

            3.构造:
            FileOutputStream(File file)
            FileOutputStream(String name)

            4.特点:
            a.指定的文件如果没有,输出流会自动创建
            b.每执行一次,默认都会创建一个新的文件,覆盖老文件

            5.方法:
            void write(int b)  一次写一个字节
            void write(byte[] b)  一次写一个字节数组
            void write(byte[] b, int off, int len)  一次写一个字节数组一部分
            b:写的数组
            off:从数组的哪个索引开始写
            len:写多少个
            void close()  -> 关闭资源
        */

        //File file = new File("D:\\develop\\Demo\\Module21\\1.txt");
        //System.out.println(file.getAbsoluteFile());

        File file2 = new File("2.txt");

        method01();

        //System.out.println(file2.getAbsoluteFile());
        //System.out.println(file2.delete());
        //System.out.println(file2.createNewFile());

        //method02();

        //method03();

        /*
            1.字节流的续写追加:
            FileOutputStream(String name, boolean append)
            append:true -> 会实现续写追加,文件不覆盖了

            2.换行:
            a.windows: \r\n -> 占2个字节   \n
            b.linux: \n
            c.mac os : \r
        */

        method04();
    }

    private static void method04() throws IOException {
        FileOutputStream fos3 = new FileOutputStream("D:\\develop\\Demo\\Module21\\2.txt", true);
        fos3.write("成功啦\n".getBytes());
        fos3.close();
    }

    private static void method03() throws IOException {
        FileOutputStream fos2 = new FileOutputStream("D:\\develop\\Demo\\Module21\\2.txt");
        byte[] bytes = {98, 121, 119, 111, 103}; //ywo
        fos2.write(bytes,1, 3);
    }

    private static void method02() throws IOException {
        FileOutputStream fos2 = new FileOutputStream("D:\\develop\\Demo\\Module21\\2.txt");
        byte[] bytes = {97,122,115,117,108}; //azsul
        fos2.write(bytes);
    }

    private static void method01() throws IOException {
        FileOutputStream fos1 = new FileOutputStream("D:\\develop\\Demo\\Module21\\2.txt");
        fos1.write(110); // n
        fos1.close();
    }


}
