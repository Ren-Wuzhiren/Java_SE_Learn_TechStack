package ExceptionDemo;

import java.io.FileNotFoundException;
import java.io.IOException;

public class ExceptionDemo1 {
    public static void main(String[] args) throws Exception {
        String s = null;
        add(s);
    }

    private static void add(String s) throws Exception {
        if (s == null) {
            throw new IOException("IO异常");
        }
        if (!s.endsWith(".txt")) {
            throw new FileNotFoundException("文件未找到");
        } System.out.println("执行");
    }
}
