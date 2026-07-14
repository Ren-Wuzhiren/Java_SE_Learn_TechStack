package a1demo1;

public class Maintainer extends Employee{


    public Maintainer() {
    }

    public Maintainer(String id, String name) {
        super(id, name);
    }

    @Override
    public void work() {
        System.out.println("维护专员正在维护一些东西");
    }

}
