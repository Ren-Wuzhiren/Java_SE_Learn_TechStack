package Collection;

import java.util.ArrayList;
import java.util.Collection;

public class CollectionDemo2 {
    public static void main(String[] args) {

        Collection<Student> coll = new ArrayList<>();

        Student s1 = new Student("Dick",21);
        Student s2 = new Student("Vagina", 22);
        Student s3 = new Student("Thongs",19);

        coll.add(s1);
        coll.add(s2);
        coll.add(s3);

        Student s4 = new Student("Thongs",19);

        boolean result = coll.contains(s4);
        System.out.println(result);
    }
}
