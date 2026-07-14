package a05oopextensdemo5;

public class Test {
    public static void main(String[] args) {
        Child c = new Child();
        c.childShow();
    }
}

class Parent{
    String name = "Parent";
}

class Child extends Parent{
    String name = "Child";
    public void childShow(){
        String name = "childShow";
        System.out.println(name); //childShow
        System.out.println(this.name); //Child
        System.out.println(super.name); //Parent
    }
}