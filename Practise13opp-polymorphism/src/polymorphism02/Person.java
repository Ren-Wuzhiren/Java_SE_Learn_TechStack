package polymorphism02;

public class Person {

    /*
        3.定义Person类/饲养员
        属性：
        姓名，年龄
        行为：
        keepPet(Dog dog,String something)方法
        功能：喂养宠物狗，something表示喂养的东西
        行为：
        keepPet(Cat cat,String something)方法
        功能：喂养宠物猫，something表示喂养的东西
        生成空参有参构造，set和get方法
    */

    private String name;
    private int age;

    public Person() {
    }

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    //饲养修狗勾
    public void keepPet(Dog dog,String something){
        System.out.println("年龄为" + getAge() + "的" + getName() + "养了一只"
                + dog.getColor() + "颜色的" + dog.getAge() +"岁的狗");
        dog.eat(something);
    }

    //饲养猫咪
    public void keepPet(Cat cat,String something){
        System.out.println("年龄为" + getAge() + "的" + getName() + "养了一只"
                + cat.getColor() + "颜色的" + cat.getAge() +"岁的狗");
        cat.eat(something);
    }

    public void keepPet(Animal animal,String something){
        System.out.println("年龄为" + getAge() + "的" + getName() + "养了一只"
                + animal.getColor() + "颜色的" + animal.getAge() +"岁的动物");
        animal.eat(something);
    }
}
