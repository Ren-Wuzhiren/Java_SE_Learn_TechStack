import java.io.File;
import java.io.IOException;

public class fileDemo1 {
    public static void main(String[] args) throws Exception {
        //method01();
        //System.out.println("======================");
        //method02();
        //System.out.println("======================");
        //method03();
        //System.out.println("======================");
        //method04();
        //System.out.println("======================");
        //method05();
        //method06();
    }

    private static void method06() {
        //boolean isDirectory() -> 判断是否为文件夹
        //boolean isFile()  -> 判断是否为文件
        //boolean exists()  -> 判断文件或者文件夹是否存在

        File file1 = new File("D:\\iostream\\PANGRAMIST_4.jpg");
        File file2 = new File("D:\\iostream\\PANGRAMIST_5.jpg");

        System.out.println("file1.isFile() = " + file1.isFile());
        System.out.println("file2.isDirectory() = " + file2.isDirectory());
        System.out.println("file1.exists() = " + file1.exists());
        System.out.println("file2.exists() = " + file2.exists());
    }

    private static void method05() throws IOException {
        //boolean createNewFile()  -> 创建文件
        //如果要创建的文件之前有,创建失败,返回false
        //如果要创建的文件之前没有,创建成功,返回true

        //boolean mkdirs() -> 创建文件夹(目录)既可以创建多级文件夹,还可以创建单级文件夹
        //如果要创建的文件夹之前有,创建失败,返回false
        //如果要创建的文件夹之前没有,创建成功,返回true

        //boolean delete()->删除文件或者文件夹
        //注意:
        //1.如果删除文件,不走回收站
        //2.如果删除文件夹,必须是空文件夹,而且也不走回收站

        File file1 = new File("D:\\iostream\\PANGRAMIST_4.jpg");
        System.out.println("file1.createNewFile() = " + file1.createNewFile());

        File file2 = new File("D:\\iostream\\PANGRAMIST_5.jpg");
        System.out.println("file2.mkdir() = " + file2.mkdir());

        System.out.println("file1.delete() = " + file1.delete());
        System.out.println("file2.delete() = " + file2.delete());

    }

    private static void method04() {
        //String getAbsolutePath() -> 获取File的绝对路径->带盘符的路径
        //String getPath() ->获取的是封装路径->new File对象的时候写的啥路径,获取的就是啥路径
        //String getName()  -> 获取的是文件或者文件夹名称
        //long length() -> 获取的是文件的长度 -> 文件的字节数

        File file1 = new File("PANGRAMIST_3.jpg");
        System.out.println("file1.getAbsoluteFile() = " + file1.getAbsoluteFile());

        File file2 = new File("iostream\\PANGRAMIST_3.jpg");
        System.out.println("file2.getPath() = " + file2.getPath());

        File file3 = new File("D:\\iostream\\PANGRAMIST_3.jpg");
        System.out.println("file3.getName() = " + file3.getName());

        File file4 = new File("D:\\iostream\\PANGRAMIST_3.jpg");
        System.out.println("file4.length() = " + file4.length());
    }


    private static void method03() {
        //File(File parent, String child)  根据所填写的路径创建File对象
        //parent:父路径,是一个File对象
        //child:子路径
        File file1 = new File("D:\\iostream\\","PANGRAMIST_3.jpg");
        System.out.println("file1 = " + file1);

        System.out.println("======================");

        //File(String pathname)  根据所填写的路径创建File对象
        //pathname:直接指定路径
        File file2 = new File("D:\\iostream\\PANGRAMIST_3.jpg");
        System.out.println("file2 = " + file2);
    }

    private static void method02() {
        //static String separator:与系统有关的默认名称分隔符，为了方便，它被表示为一个字符串。
        String separator = File.separator;
        System.out.println("separator = " + separator);

        //static String pathSeparator:与系统有关的路径分隔符，为了方便，它被表示为一个字符串。
        String pathSeparator = File.pathSeparator;
        System.out.println("pathSeparator = " + pathSeparator);

    }

    private static void method01() {
        String path1 = "D:" + File.separator + "iostream" + File.separator +"PANGRAMIST_3.jpg";
        System.out.println(path1);
    }
}
