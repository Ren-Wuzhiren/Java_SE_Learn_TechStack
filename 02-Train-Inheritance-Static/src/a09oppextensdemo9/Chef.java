package a09oppextensdemo9;

public class Chef extends Employee{
    @Override
    public void work() {
        System.out.println("³øÊ¦ÕıÔÚ³´²Ë");
    }

    public Chef() {
    }

    public Chef(String id, String name, double salary) {
        super(id, name, salary);
    }
}
