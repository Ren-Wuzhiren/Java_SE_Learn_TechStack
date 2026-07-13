public class Phone_1 {
    //属性
    private String brand;
    private String color;
    private double price;

    //空参构造
    public Phone_1(){

    }

    //有参构造
    public Phone_1(String brand,
                   String color,
                   double price) {
        this.brand = brand;
        this.color = color;
        this.price = price;
    }

    //封装:getXXX()和setXXX()方法
    public void setBrand() {
        this.brand = brand;
    }

    public String getBrand(){
        return brand;
    }

    public void setColor(){
        this.color = color;
    }

    public String getColor(){
        return color;
    }

    public void setPrice(){
        this.price = price;
    }

    public double getPrice(){
        return price;
    }

    //行为
    public void call(){
        System.out.println(
            "正在使用价格为" + price +
            "的" + color +
            "的" + brand + "手机打电话");
    }

    public void sendMessage(){
        System.out.println(
            "正在使用价格为" + price +
            "的" + color +
            "的" + brand + "手机发短信");
    }
}
