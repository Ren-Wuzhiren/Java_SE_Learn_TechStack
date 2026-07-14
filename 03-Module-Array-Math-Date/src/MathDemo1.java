public class MathDemo1 {
    public static void main(String[] args) {
        //Math:
        //static int abs(int a)
        //static double ceil(double a)
        //static double floor(double a)
        //static long round(double a)
        //static int max(int a, int b)
        //static int min(int a, int b)

        int s1 = Math.abs(-24);
        System.out.println(s1);

        double s2 = Math.ceil(9.1);
        System.out.println(s2);

        double s3 = Math.floor(9.9);
        System.out.println(s3);

        double s4 = Math.round(9.5);
        double s5 = Math.round(9.4);
        System.out.println(s4);
        System.out.println(s5);

        int s6 = Math.max(10, Math.max(20, 15));
        System.out.println(s6);

        int s7 = Math.min(10, Math.min(20, 15));
        System.out.println(s7);
    }
}
