package reflect;

import java.lang.reflect.Constructor;

public class reflectDemo5 {
    public static void main(String[] args) throws Exception {
        //利用反射获取有参构造并创建对象_public

        //获取Class对象
        Class<Person> personClass = Person.class;

        Constructor<Person> constructor = personClass.getConstructor(String.class, Integer.class);

        System.out.println("constructor = " + constructor);

        Person person = constructor.newInstance("隣の庭は青い", 23);

        System.out.println("person = " + person);


    }
}
