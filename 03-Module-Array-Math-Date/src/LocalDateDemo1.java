import java.time.LocalDate;
import java.time.LocalDateTime;

public class LocalDateDemo1 {
    public static void main(String[] args) {
        LocalDate ld1 = LocalDate.now();
        System.out.println("ld = " + ld1);

        LocalDate ld2 = LocalDate.of(2026, 07, 01);
        System.out.println("ld2 = " + ld2);

        LocalDateTime ldt1 = LocalDateTime.now();
        System.out.println("ldt1 = " + ldt1);

        LocalDateTime ldt2 = LocalDateTime.of(2026,10,10,10,10,10);
        System.out.println("ldt2 = " + ldt2);


        //获取日期字段：get
        LocalDateTime ldt3 = LocalDateTime.now();
        System.out.println("ldt3.getYear() = " + ldt3.getYear());
        System.out.println("ldt3.getMonth() = " + ldt3.getMonth());
        System.out.println("ldt3.getDayOfMonth() = " + ldt3.getDayOfMonth());

        //设置日期字段：with
        LocalDateTime ldt4 = LocalDateTime.now();
        ldt4.withYear(2026).withMonth(7).withDayOfMonth(2);
        System.out.println("ldt4 = " + ldt4);


    }
}