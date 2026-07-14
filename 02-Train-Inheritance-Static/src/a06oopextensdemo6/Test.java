package a06oopextensdemo6;

public class Test {
    public static void main(String[] args) {
        Student s = new Student();
        OverseasStudent s1 = new OverseasStudent();
        s.lunch();
        s1.lunch();
    }
}

class Person{
    public void eat(){
        System.out.println("吃饭");
    }

    public void drink(){
        System.out.println("喝温水");
    }
}

class OverseasStudent extends Person{
    public void lunch(){
        this.eat();
        this.drink();

        super.eat();
        super.drink();
    }

    @Override
    public void eat(){
        System.out.println("吃意面");
    }

    @Override
    public void drink(){
        System.out.println("喝冷水");
    }
}

class Student extends Person{

    public void lunch(){
        //现在本类中查看
        this.eat();
        this.drink();

        //直接调用父类中的eat和drink方法
        super.eat();
        super.drink();
    }
}