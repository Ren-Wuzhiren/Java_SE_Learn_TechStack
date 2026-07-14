package demo4;

public class Test {
    public static void main(String[] args) {
        PingPongSporter pps = new PingPongSporter("Jady",24);
        System.out.println(pps.getName() + ", " + pps.getAge());
        pps.study();
        pps.speakEnglish();
    }
}
