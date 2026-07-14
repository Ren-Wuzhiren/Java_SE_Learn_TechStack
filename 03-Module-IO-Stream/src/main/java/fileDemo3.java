import java.io.FileWriter;
import java.io.IOException;

public class fileDemo3 {
    public static void main(String[] args) throws IOException {
        /*
            1.概述:字符输出流 -> Writer -> 抽象类
            子类:FileWriter
            2.作用:将数据写到文件中
            3.构造:
            FileWriter(File file)
            FileWriter(String fileName)
            FileWriter(String fileName, boolean append) -> 追加,续写
            4.方法:
            void write(int c) -> 一次写一个字符
            void write(char[] cbuf) 一次写一个字符数组
            void write(char[] cbuf, int off, int len) 一次写一个字符数组一部分
            void write(String str) 直接写一个字符串
            void flush()  :将缓冲区中的数据刷到文件中
            void close()  关流
            5.注意:FileWriterr底层自带一个缓冲区,我们写的数据会先保存到缓冲区中,所以我们需要将缓冲区中的数据刷到文件中
        */

        method01();
        method02();
    }

    private static void method02() {
        try(FileWriter fw = new FileWriter("D:\\develop\\Demo\\Module21\\2.txt")){
            fw.write("DJ Noriken");
        } catch (Exception e) {
            e.fillInStackTrace();
        }
    }

    private static void method01() throws IOException {
        FileWriter fw = new FileWriter("D:\\develop\\Demo\\Module21\\2.txt");
        fw.write("Everybody HANDZ UP!\n");
        fw.write("Everybody Say HARDCORE TANO*C\n");
        fw.flush();
        //fw.close();
        fw.write("SATISFACTION");
        fw.flush();
    }


}
