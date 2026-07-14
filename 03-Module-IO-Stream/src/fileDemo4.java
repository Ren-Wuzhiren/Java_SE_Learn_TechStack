import java.io.*;

public class fileDemo4 {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        //method01();
        //method02();
        //method03();
        //method04();
        method05();
        //method06();
        //method07();
    }

    private static void method07() throws IOException, ClassNotFoundException {
        //反序列化流
        ObjectInputStream ois =
            new ObjectInputStream(
            new FileInputStream("D:\\develop\\" +
            "Demo\\Module21\\2.txt"));
        Person p1 = (Person) ois.readObject();
        System.out.println("p1 = " + p1);
        ois.close();
    }


    private static void method06() throws IOException {
        //序列化流
        Person p1 = new Person(30, "USAO", "ESTJ");
        ObjectOutputStream oos =
            new ObjectOutputStream(
            new FileOutputStream("D:\\develop\\" +
            "Demo\\Module21\\2.txt"));
        oos.writeObject(p1);
        oos.close();
    }

    private static void method05() throws IOException {
        /*
            转换流_OutputStreamWriter
            1.概述:是字符流通向字节流的桥梁
            2.构造:
            OutputStreamWriter(OutputStream out,String charsetName)

            3.作用:
            按照指定的编码规则去存数据

            4.用法:
            和FileWriter一样
        */

        OutputStreamWriter osw =
            new OutputStreamWriter(
            new FileOutputStream("D:\\develop\\" +
            "Demo\\Module21\\2.txt"), "utf-8");

        osw.write("愿我们能够迎来破解生命奥义的那一刻，而在那之后……\n" +
                "人类，终抵群星。");
        osw.close();
    }


    private static void method04() throws IOException {
        /*
            概述:是字节流通向字符流的桥梁 -> 读数据
            转换流_InputStreamReader构造:
            InputStreamReader(InputStream in,String charsetName)
            charsetName:指定编码,不区分大小写
        */

        InputStreamReader isr = new InputStreamReader(new FileInputStream("D:\\develop\\" +
                "Demo\\Module21\\2.txt"), "utf-8");
        //创建一个长度len, 一个char动态数组（设定读取长度）
        //如果len = isr.read(ch)整个结果最后不等于-1，我们让while循环进行下去
        //我们打印isr.read(ch, 0, len);
        char[] ch = new char[5];
        int len;
        while((len = isr.read(ch)) != -1){
            System.out.println(new String(ch, 0, len));
        }

        //注意isr.read()里要加存放文本的char动态数组
        //最后打印结果要用new String形式
    }

    private static void method03() throws IOException {
        /*
            概述:是字节流通向字符流的桥梁 -> 读数据
            转换流_InputStreamReader构造:
            InputStreamReader(InputStream in,String charsetName)
            charsetName:指定编码,不区分大小写
        */

        InputStreamReader isr = new InputStreamReader(new FileInputStream("D:\\develop\\" +
                "Demo\\Module21\\2.txt"), "utf-8");
        //创建data读入数据
        int data = isr.read();
        //用char打印data
        System.out.println("(char) data = " + (char) data);
        //关流
        isr.close();
    }


    private static void method02() throws IOException {
        /*
            1.构造:
            BufferedReader(Reader r)
            2.方法:
            用法和FileReader一样
            3.特有方法:
            String readLine()-> 一次读一行,如果读到结束标记,返回的是null
        */

        BufferedReader br =
            new BufferedReader(
            new FileReader("D:\\develop\\" +
                "Demo\\Module21\\2.txt"));
        char[] ch = new char[10];
        int len;
        while((len = br.read(ch)) != -1){
            System.out.println(new String(ch, 0, len));
        }

        br.close();
    }

    private static void method01() throws IOException {
        /*
            1.构造:
            BufferedWriter(Writer w)
            2.方法:
            用起来和FileWriter一样
            3.特有方法:
            newLine() 换行
        */

        BufferedWriter bw =
            new BufferedWriter(
            new FileWriter("D:\\develop\\Demo" +
                "\\Module21\\2.txt", true));
        bw.write("又来到了我最喜欢的t+pazplite环节在这首供曲中\n" +
                "t+pazplite一改最近风格创作了一首富有诡异气氛的\n" +
                "happycore使用了一些烘托气氛的奇怪采样和音效\n" +
                "非常的贴合洛希亚古灵精怪的性格\n" +
                "并且这首用的kick也是非常硬非常爽\n" +
                "副歌段真的完全的起飞!\n" +
                "曲子本身的跳跃感与疾走感也非常强\n" +
                "很适合livehouse用碟机,\n" +
                "期待能在ybkc现场听到这个!");
        bw.newLine();
        bw.close();
    }
}
