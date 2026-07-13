package reflect;

import java.lang.reflect.Field;

public class reflectDemo7 {
    public static void main(String[] args) throws Exception {
        //1.Field[] getFields() -> 获取所有public的属性
        //2.Field[] getDeclaredFields()  -> 获取所有属性,包括priavte的

        method01();
        method02();
        method03();
    }

    private static void method01() {
        Class<Person> aClass = Person.class;
        Field[] fields = aClass.getFields();

        for (Field field : fields) {
            System.out.println("field = " + field);
        }

        Field[] df = aClass.getDeclaredFields();
        for (Field field : df) {
            System.out.println("field = " + field);
        }
    }

    private static void method02() throws Exception{
        Class<Person> aClass = Person.class;
        Person person = aClass.newInstance();
        Field name = aClass.getField("name");

        name.set(person, "jioyi");
        Object o = name.get(person);
        System.out.println("o = " + o);
    }

    private static void method03() throws Exception{
        Class<Person> aClass = Person.class;
        Person person = aClass.newInstance();
        Field age = aClass.getDeclaredField("age");
        age.setAccessible(true);

        age.set(person, 19);
        Object o = age.get(person);
        System.out.println("o = " + o);
    }
}
