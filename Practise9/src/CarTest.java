import java.util.Scanner;

public class CarTest {
    public static void main(String[] args) {
        //创建一个数组用来存三个汽车对象
        Car[] arr = new Car[3];

        //创建汽车对象，数据来自键盘录入
        Scanner scanner = new Scanner(System.in);
        for (int i = 0; i < arr.length; i++) {
            //创建汽车对象
            Car car = new Car();
            //录入品牌
            System.out.println("请输入汽车品牌");
            String brand = scanner.next();
            car.setBrand(brand);

            //录入价格
            System.out.println("请输入汽车品价格");
            int price = scanner.nextInt();
            car.setPrice(price);

            //录入颜色
            System.out.println("请输入汽车颜色");
            String color = scanner.next();
            car.setColor(color);

            //把汽车让对象添加到数组中
            arr[i] = car;
        }

        //遍历数组
        for (int i = 0; i < arr.length; i++) {
            Car car = arr[i];
            System.out.println(car.getBrand() + " "
                    + car.getPrice() + " "
                    + car.getColor());
        }
    }
}
