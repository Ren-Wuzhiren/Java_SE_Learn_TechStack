package innerclass_1;

public class Car {
    String carName;
    int carAge;
    String carColor;

    public void show(){
        Engine e = new Engine();
        System.out.println(e.engineName);
        System.out.println(e.engineAge);
    }

    public class Engine {
        String engineName;
        int engineAge;
        public void show2(){
            System.out.println(engineName);
            System.out.println(engineAge);
        }
    }
}
