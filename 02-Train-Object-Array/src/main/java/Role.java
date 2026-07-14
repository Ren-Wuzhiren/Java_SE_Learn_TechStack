import java.util.Random;

public class Role {
    /*
        需求:
        格斗游戏，每个游戏角色的姓名，血量，都不相同，在选定人物的时候（new对象的时候），这些信息就应该被确定下来。

        举例：
        程序运行之后结果为：
        姓名为:乔峰	血量为:100
        姓名为:鸠摩智	血量为:100

        乔峰举起拳头打了鸠摩智一下，造成了XX点伤害，鸠摩智还剩下XXX点血。
        鸠摩智举起拳头打了鸠摩智一下，造成了XX点伤害，乔峰还剩下XXX点血。
        乔峰举起拳头打了鸠摩智一下，造成了XX点伤害，鸠摩智还剩下XXX点血。
        鸠摩智举起拳头打了鸠摩智一下，造成了XX点伤害，乔峰还剩下XXX点血。
        乔峰K.O.了鸠摩智
    */

    //属性
    private String name;
    private int blood;
    private char gender;
    private String face;

    String[] maleAppearances= {"风流俊雅","气宇轩昂","相貌英俊","五官端正","相貌平平","一塌糊涂","面目狰狞"};
    String[] femaleAppearances ={"美奂绝伦","沉鱼落雁","婷婷玉立","身材娇好","相貌平平","相貌简陋","惨不忍睹"};

    //attack 攻击描述：
    String[] attacks_desc={
            "%s使出了一招【背心钉】，转到对方的身后，一掌向%s背心的灵台穴拍去。",
            "%s使出了一招【游空探爪】，飞起身形自半空中变掌为抓锁向%s。",
            "%s大喝一声，身形下伏，一招【劈雷坠地】，捶向%s双腿。",
            "%s运气于掌，一瞬间掌心变得血红，一式【掌心雷】，推向%s。",
            "%s阴手翻起阳手跟进，一招【没遮拦】，结结实实的捶向%s。",
            "%s上步抢身，招中套招，一招【劈挂连环】，连环攻向%s。"
    };

    //injured 受伤描述：
    String[] injureds_desc={
            "结果%s退了半步，毫发无损",
            "结果给%s造成一处瘀伤",
            "结果一击命中，%s痛得弯下腰",
            "结果%s痛苦地闷哼了一声，显然受了点内伤",
            "结果%s摇摇晃晃，一跤摔倒在地",
            "结果%s脸色一下变得惨白，连退了好几步",
            "结果『轰』的一声，%s口中鲜血狂喷而出",
            "结果%s一声惨叫，像滩软泥般塌了下去"
    };

    //构造函数
    public Role(){

    }

    public Role(String name, int blood, char gender){
        this.name = name;
        this.blood = blood;
        this.gender = gender;
        setFace(gender);
    }

    public char getGender() {
        return gender;
    }

    public void setGender(char gender) {
        this.gender = gender;
    }

    public String getFace() {
        return face;
    }

    public void setFace(char gender) {
        Random random = new Random();

        //长相随机
        if(gender == '男'){
            //从maleAppearances里随机长相
            int index = random.nextInt(maleAppearances.length);
            this.face = maleAppearances[index];
        }else if(gender == '女'){
            //从femaleAppearances里随机长相
            int index = random.nextInt(femaleAppearances.length);
            this.face = femaleAppearances[index];
        }else{
            this.face = "相貌平平";
        }
        this.face = face;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getBlood() {
        return blood;
    }

    public void setBlood(int blood) {
        this.blood = blood;
    }

    //定义一个方法攻击别人
    //思考：谁攻击谁？
    //Role r1 = new Role();
    //Role r2 = new Role();
    //r1.攻击(r2);
    //方法的调用者去攻击参数
    public void attack(Role role){
        Random random = new Random();
        int index = random.nextInt(attacks_desc.length);
        String KungFu = attacks_desc[index];

        System.out.printf(KungFu,this.getName(),role.getName());
        System.out.println();


        //计算造成的伤害 1 ~ 20
        Random r = new Random();
        int hurt = r.nextInt(20) + 1;

        //修改被攻击者的血量
        int remainBlood = role.getBlood() - hurt;

        //对剩余血量进行验证，如果小于0，就修改为0
        remainBlood = remainBlood < 0 ? 0 : remainBlood;

        //修改被攻击者血量
        role.setBlood(remainBlood);

        //受伤描述
        //血量 > 90 0
        //80 ~ 90 1
        //70 ~ 80 2
        //60 ~ 70 3
        //40 ~ 60 4
        //20 ~ 40 5
        //10 ~ 20 6
        //血量 < 10 7
        if(remainBlood > 90){
            System.out.printf(injureds_desc[0], role.getName());
        }else if(remainBlood > 80){
            System.out.printf(injureds_desc[1], role.getName());
        }else if(remainBlood > 70){
            System.out.printf(injureds_desc[2], role.getName());
        }else if(remainBlood > 60){
            System.out.printf(injureds_desc[3], role.getName());
        }else if(remainBlood > 40){
            System.out.printf(injureds_desc[4], role.getName());
        }else if(remainBlood > 20){
            System.out.printf(injureds_desc[5], role.getName());
        }else if(remainBlood > 10){
            System.out.printf(injureds_desc[6], role.getName());
        }else{
            System.out.printf(injureds_desc[7], role.getName());
        }
        System.out.println();


        //this表示方法调用者
        System.out.println(this.getName() + "举起拳头打了" + role.getName() + "一下，" +
                "造成了"+ hurt + "点伤害，" + role.getName() + "还剩下" + remainBlood + "点血");
    }

    public void showRoleInfo(){
        System.out.println("姓名为：" + getName());
        System.out.println("血量为：" + getBlood());
        System.out.println("性别为：" + getGender());
        System.out.println("颜值为：" + getFace());
    }
}
