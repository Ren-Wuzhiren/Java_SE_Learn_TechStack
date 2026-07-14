package demo1;

public class Sheep extends Animal{
    @Override
    public void eat() {
        System.out.println("É½ÑòÔÚ³Ô²İ");
    }

    public Sheep() {
    }

    public Sheep(String name, int age) {
        super(name, age);
    }
}
