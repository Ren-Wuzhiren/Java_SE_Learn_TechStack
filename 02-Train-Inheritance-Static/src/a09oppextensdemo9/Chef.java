package a09oppextensdemo9;

public class Chef extends Employee{
    @Override
    public void work() {
        System.out.println("厨师正在炒菜");
    }

    public Chef() {
    }

    public Chef(String id, String name, double salary) {
        super(id, name, salary);
    }
}
