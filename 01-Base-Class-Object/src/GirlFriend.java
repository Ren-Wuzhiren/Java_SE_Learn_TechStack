import javax.xml.namespace.QName;

public class GirlFriend {
    //属性
    private String name;
    private double height;
    private double weight;

    //行为
    public static void wash(){
        System.out.println("女朋友帮我洗衣服");
    }

    public static void cook(){
        System.out.println("女朋友给我做饭");
    }

    //无参构造
    public GirlFriend(){

    }

    //有参构造
    public GirlFriend(String name, double height, double weight){
        this.name = name;
        this.height = height;
        this.weight = weight;
    }

    //封装
    public void setName(){
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public void setHeight(){
        this.height = height;
    }

    public double getHeight(){
        return height;
    }

    public void setWeight(){
        this.weight = weight;
    }

    public double getWeight(){
        return weight;
    }

    public void show(){
        System.out.println("我女朋友叫" + name + ",身高" + height + "厘米,体重" + weight + "斤");
    }
}
