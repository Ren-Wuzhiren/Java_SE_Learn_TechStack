package polymorphism02;

public class Cat extends Animal{
    public Cat() {
    }

    public Cat(int age, String color) {
        super(age, color);
    }

    @Override
    public void eat(String sth) {
        System.out.println(getAge() + "的" + getColor() + "颜色的猫眯着眼睛侧着头吃" + sth);
    }

    public void catchMouse(){
        System.out.println("猫在抓鼠");
    }
}
