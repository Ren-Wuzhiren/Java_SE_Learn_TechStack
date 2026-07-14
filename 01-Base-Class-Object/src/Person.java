import javax.xml.namespace.QName;

public class Person {
    //����
    private String name;
    private double height;
    private double weight;

    //��Ϊ
    public static void wash(){
        System.out.println("Ů���Ѱ���ϴ�·�");
    }

    public static void cook(){
        System.out.println("Ů���Ѹ�������");
    }

    //�޲ι���
    public Person(){

    }

    //�вι���
    public Person(String name, double height, double weight){
        this.name = name;
        this.height = height;
        this.weight = weight;
    }

    //��װ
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
        System.out.println("��Ů���ѽ�" + name + ",���" + height + "����,����" + weight + "��");
    }
}
