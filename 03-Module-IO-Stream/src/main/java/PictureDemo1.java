import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class PictureDemo1 {
    public static void main(String[] args) throws IOException {
        method01();
    }

    private static void method01() throws IOException {
        //复制图片的代码实现步骤：

        //1.创建FileInputStream
        FileInputStream fis = new FileInputStream("D:\\iostream\\PANGRAMIST_3.jpg");

        //2.创建FileOutputStream
        FileOutputStream fos = new FileOutputStream("D:\\iostream\\全字母句撰写者.jpg");

        //3.创建长度len对fis读取做非负判断
        byte[] bytes = new byte[1024];

        int len;
        while ((len = fis.read(bytes)) != -1) {
            //4.最后输出bytes
            fos.write(bytes, 0, len);
        }

        //5.先开后关fis
        fis.close();
        fos.close();
    }
}
