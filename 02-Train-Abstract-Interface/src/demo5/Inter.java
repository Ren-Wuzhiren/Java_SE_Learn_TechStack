package demo5;

public interface Inter {

    public abstract void method();

    public default void show(){
        System.out.println("接口当中的默认方法");
    }
}
