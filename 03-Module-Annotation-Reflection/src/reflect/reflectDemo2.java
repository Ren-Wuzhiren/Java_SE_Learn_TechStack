package reflect;

import java.lang.reflect.Method;

public class reflectDemo2 {
    public static void main(String[] args) throws Exception {
        /*
            1.Method[] getDeclaredMethods()
                    -> 获取所有的成员方法,包括private的
            2.Method getDeclaredMethod(String name, Class<?>... parameterTypes)
                    -> 获取执行成员方法,包括private
        */

        //method01();
        //method02();
        //method03();
        method04();

    }

    private static void method04() {
        Class<Person> aClass = Person.class;
        Method[] dm = aClass.getDeclaredMethods();

        for (Method method : dm) {
            System.out.println("method = " + method);
        }

    }

    private static void method03() throws Exception {
        Class<Person> aClass = Person.class;
        Person person = aClass.newInstance();
        Method setName = aClass.getDeclaredMethod("setName", String.class);
        setName.setAccessible(true);
        setName.invoke(person, "隣の庭は青い");
        System.out.println("setName = " + setName);
    }

    private static void method02() throws Exception {
        //getMethod("方法名", Class<?>... parameterTypes)
        //parameterTypes:参数类型的class对象

        //invoke(Object obj, Object... args);

        Class<Person> aClass = Person.class;
        Person person = aClass.newInstance();

        Method setName = aClass.getMethod("setName", String.class);
        Method setAge = aClass.getMethod("setAge", int.class);

        setName.invoke(person, "隣の庭は青い");
        setAge.invoke(person, 19);

        System.out.println("person = " + person);


    }

    /*private static void method01(){
        //获取所有public成员的方法
        Class<reflect.Person> personClass = reflect.Person.class;
        Method[] methods = personClass.getMethods();
        for (Method method : methods) {
            System.out.println(method);
        }
    }*/


}
