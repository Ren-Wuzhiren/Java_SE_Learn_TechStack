package a07oppextensdemo7;

public class TJgroupsTest {
    public static void main(String[] args) {
        /*
            分别创建一个intj，istj，estj样本
            调用相应的方法，让intj，istj，estj去做各种事情
        */

        INTJ intj = new INTJ();
        intj.conference();
        intj.architect();
        intj.work();

        ISTJ istj = new ISTJ();
        istj.file();
        istj.architect();
        istj.work();

        ESTJ estj = new ESTJ();
        estj.architect();
        estj.work();
    }
}
