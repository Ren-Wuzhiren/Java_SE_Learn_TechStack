package a09oppextensdemo9;

public class Test {
    public static void main(String[] args) {
        Manager m = new Manager("25001773","任先生",15000,10000);

        System.out.println(m.getId() + ", " + m.getName() + ", "
                + m.getSalary() + ", " + m.getBonus());
        m.work();
        m.eat();

        Chef c = new Chef();

        c.setId("25001774");
        c.setName("李先生");
        c.setSalary(6000);

        System.out.println(c.getId() + ", " + c.getName() + ", "
                + c.getSalary());

        c.work();
        c.eat();
    }
}
