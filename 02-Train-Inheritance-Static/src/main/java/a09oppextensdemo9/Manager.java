package a09oppextensdemo9;

public class Manager extends Employee{
    private double bonus;

    @Override
    public void work() {
        System.out.println("经理正在管理其他人");
    }

    public Manager(double bonus) {
        this.bonus = bonus;
    }

    public Manager(String id, String name, double salary, double bonus) {
        super(id, name, salary);
        this.bonus = bonus;
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }
}
