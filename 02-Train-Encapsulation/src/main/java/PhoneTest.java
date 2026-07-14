public class PhoneTest {
    public static void main(String[] args) {
        //创建手机对象
        Phone phone = new Phone("Honor 500 pro", 3499);
        System.out.println(phone.getBrand());
        System.out.println(phone.getPrice());

        //给phone赋值
        phone.setBrand("iPhone 17 pro max");
        phone.setPrice(13999);

        //获取手机对象内的值
        System.out.println(phone.getBrand());
        System.out.println(phone.getPrice());

        //调用手机方法
        phone.call();
        phone.playGame();


    }
}
