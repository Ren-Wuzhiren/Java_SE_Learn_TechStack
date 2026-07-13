package reflect;

import java.lang.reflect.Constructor;

public class reflectDemo6 {
    public static void main(String[] args) throws Exception {
        Class<Person> personClass = Person.class;
        Constructor<Person> dc = personClass.getDeclaredConstructor(String.class, int.class);

        dc.setAccessible(true);

        Person person = dc.newInstance("隣の庭は青い", 19);
        System.out.println("person = " + person);
    }
}

