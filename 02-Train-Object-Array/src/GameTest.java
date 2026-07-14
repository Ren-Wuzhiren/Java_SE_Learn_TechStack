public class GameTest {
    public static void main(String[] args) {
        //创建角色1
        Role r1 = new Role("Vagina", 100, '女');
        //创建角色2
        Role r2 = new Role("Pussy", 100, '女');

        //3.开始格斗 回合制
        r1.showRoleInfo();
        r2.showRoleInfo();

        while(true){
            //r1攻击r2
            r1.attack(r2);
            if(r2.getBlood() == 0){
                System.out.println(r1.getName() + " K.O了 " + r2.getName());
                break;
            }

            //r2攻击r1
            r2.attack(r1);
            if(r1.getBlood() == 0){
                System.out.println(r2.getName() + " K.O了 " + r1.getName());
                break;
            }
        }
    }
}
