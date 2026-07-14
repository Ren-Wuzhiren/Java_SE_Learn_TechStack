import java.util.ArrayList;

public class practise6 {
    public static void main(String[] args) {
        /*
            需求：
            1，main方法中定义一个集合，存入三个用户对象。
            用户属性为：id，username，password
            2，要求：定义一个方法，根据id查找对应的学生信息。
            如果存在，返回索引
            如果不存在，返回-1
        */

        //1.创建集合
        ArrayList<User> list = new ArrayList<>();

        //2.创建三个用户对象
        User u1 = new User("dantalion", "arcaea001", "10plus");
        User u2 = new User("cyaegha", "arcaea002", "10plus");
        User u3 = new User("axiumcrisis", "arcaea003", "10plus");

        //3.把用户对象添加到集合当中
        list.add(u1);
        list.add(u2);
        list.add(u3);

        //4.调用方法查看id是否存在
        int index = getIndex(list, "arcaea002");

        //5.打印结果
        System.out.println(index);

    }


    public static int getIndex(ArrayList<User> list, String id){
        for (int i = 0; i < list.size(); i++) {
            if(list.get(i).getId().equals(id)){
                //如果存在，返回索引
                return i;
            }
        }

        //如果不存在，返回-1
        return -1;
    }
}
