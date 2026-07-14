package innerclass_02;

public class Test{
    public static void main(String[] args) {
        new Swim(){
            @Override
            public void swim() {
                System.out.println("重写游泳方法, 1");
            }
        }.swim();


        Swim s = new Swim() {
            @Override
            public void swim() {
                System.out.println("重写游泳方法, 2");
            }
        };

        s.swim();
    }
}
