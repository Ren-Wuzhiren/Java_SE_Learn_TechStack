package a1demo1;

public class Lecturer extends Employee{
    public Lecturer() {
    }

    public Lecturer(String id, String name) {
        super(id, name);
    }

    @Override
    public void work() {
        System.out.println("½²Ê¦ÕıÔÚ½²¿Î");
    }
}
