package demo5;

import demo6.Inter;

public class Test {
    public static void main(String[] args) {
        Inter.show();

        InterImpl ii = new InterImpl() {
            @Override
            public void method() {
                super.method();
            }
        };
    }
}
