package a1demo1;

public class Test{
    public static void main(String[] args) {
        Lecturer l = new Lecturer("001","ESTJ");
        Tutor t = new Tutor("002","ESFJ");
        Maintainer m = new Maintainer("003", "ISTJ");
        Buyer b = new Buyer("004","ISFJ");

        System.out.println(l.getId() + ", " + l.getName() + ", ");
        l.work();
        System.out.println(t.getId() + ", " + t.getName());
        t.work();
        System.out.println(m.getId() + ", " + m.getName());
        m.work();
        System.out.println(b.getId() + ", " + b.getName());
        b.work();
    }
}
