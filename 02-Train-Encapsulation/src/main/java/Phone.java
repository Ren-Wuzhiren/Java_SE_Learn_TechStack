public class Phone {
    //属性

    private String brand;
    private double price;

    //如果我们自己没有写任何构造方法
    //那么虚拟机给我们加一个空参构造方法
    public Phone(){
        System.out.println("执行了么？");
    }

    public Phone(String brand, double price){
        this.brand = brand;
        this.price = price;
    }

    //针对每一个私有化成员变量，都要提供get方法和set方法
    //set：给成员变量赋值
    //get：对外提供成员变量的值

    public void setBrand(String b){
        brand = b;
    }

    //对外提供brand属性
    public String getBrand(){
        return brand;
    }

    public void setPrice(double price){
        //Shift + F6：表示修改一类所有变量名
        if(price >= 9999 && price <= 18999){
            //局部变量：表示测试类中调用方法传递过来的数据
            //等号左边：表示成员位置的price
            this.price = price;
        }else{
            System.out.println("没有对应价位");
        }
    }

    public double getPrice(){
        return price;
    }

    public void call(){
        System.out.println("打电话");
    }

    public void playGame(){
        System.out.println("游玩");
    }
}
