package a07oppextensdemo7;

public class ISTJ extends TJgroups{
    //当父类TJgroups的方法无法满足子类ISTJ的要求时
    //我们就需要对方法进行重写，比如file();

    public void file(){
        System.out.println("ISTJ正在写需求文档");
    }

    @Override
    public void architect() {
        System.out.println("ISTJ正在负责第二部分架构");
    }

    @Override
    public void work() {
        System.out.println("ISTJ正在工作");
    }
}
