package reflect;

public class reflectDemo1 {
    public static void main(String[] args) throws Exception {
        Person person = new Person();

        //注解1：
        Class<? extends Person> aClass = person.getClass();
        System.out.println("aClass = " + aClass);

        //注解2：
        Class<?> aClass2 = Class.forName("reflect.reflectDemo1");
        System.out.println("aClass2 = " + aClass2);

        //注解3；
        Class<Person> aClass3 = Person.class;
        System.out.println("personClass = " + aClass3);



    }
}
