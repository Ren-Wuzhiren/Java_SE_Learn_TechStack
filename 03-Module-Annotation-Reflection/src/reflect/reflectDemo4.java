package reflect;

import java.lang.reflect.Constructor;

public class reflectDemo4 {
    public static void main(String[] args) throws Exception {
        //利用空参构造创建对象的快捷方式_public

        //1.获取Class对象
        Class<Person> personClass = Person.class;
        Constructor<Person> constructor = personClass.getConstructor();

        Person person = constructor.newInstance();
        //等价于：reflect.Person person1 = new reflect.Person();

        System.out.println("person = " + person);
        //System.out.println("person1 = " + person1);
        //等价于toString();
    }
}
