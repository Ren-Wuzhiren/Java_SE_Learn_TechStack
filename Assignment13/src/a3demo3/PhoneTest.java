package a3demo3;

public class PhoneTest {
    public static void main(String[] args) {
        //创建对象
        Phone p = new Phone("OPPO",3000);

        //调用方法
        System.out.println(p.getBrand() + ", " + p.getPrice());
    }

}
