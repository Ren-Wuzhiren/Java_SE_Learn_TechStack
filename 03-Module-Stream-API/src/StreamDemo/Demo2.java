package StreamDemo;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Demo2 {
    public static void main(String[] args) {
        //forEach
        //count
        //filter
        //limit
        //skip

        ArrayList<String> list1 = new ArrayList<>();
        list1.add("ÉÀÑî");
        list1.add("Ó£Á§");
        list1.add("ÒÁÂå");
        list1.add("ºÉçê");
        list1.add("Â¶Â¶æ«");

        ArrayList<String> list2 = new ArrayList<>();

        list2.add("Para");
        list2.add("Roxia");
        list2.add("Alkaid");
        list2.add("Rin");


        Stream<String> stream1 = list1.stream();
        Stream<String> stream2 = list2.stream();

        //stream1.forEach(s -> System.out.println(s));

        //long count = stream1.count();
        //System.out.println(count);

        //stream1.filter(s -> s.length() == 2).forEach(s -> System.out.println(s));

        //stream1.limit(3).forEach(s -> System.out.println(s));

        //stream1.skip(2).forEach(s -> System.out.println(s));

        //Stream.concat(stream1, stream2).forEach(s -> System.out.println(s));

        //Stream<String> stream = Stream.of("Para", "Roxia", "Alkaid", "Rin");
        //List<String> list = stream.collect(Collectors.toList());
        //System.out.println(list);

        //Stream<Integer> stream3 = Stream.of(4854, 9677, 2348, 6668, 9677);
        //stream3.distinct().forEach(s -> System.out.println(s));


    }
}
