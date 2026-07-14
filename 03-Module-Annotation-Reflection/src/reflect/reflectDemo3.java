package reflect;

import java.lang.reflect.Constructor;

public class reflectDemo3 {
    public static void main(String[] args) throws Exception {
        //获取空参构造_public

        //1.获取Class对象
        Class<Person> aClass = Person.class;
        Constructor<?>[] constructors = aClass.getConstructors();

        //2.获取所有public的构造
        for (Constructor<?> constructor : constructors) {
            System.out.println("constructor = " + constructor);
        }
    }
}
