package polymorphism03;

public class test{
    /**
     *
     * 书写一个模拟播放专辑"寒暑易节（Solstice Rift）"的CD机
     * 专辑曲目如下：
     * - “Re:Layered” by Kashiwade
     * - “BYAKUREN∴DEFAULTWINGE” by DRIVE.
     * - “灯守” by テヅカ
     * - “Cantilena Reperca” by Acotto
     * - “Phantom Rage” by Ayatsugu_Otowa
     *
     * */

    public static void main(String[] args) {
        SolsticeRift solsticeRift_01 = new ReLayered();
        solsticeRift_01.play();

        SolsticeRift solsticeRift_02 = new BYAKURENDEFAULTWINGE();
        solsticeRift_02.play();

        SolsticeRift solsticeRift_03 = new 灯守();
        solsticeRift_03.play();

        SolsticeRift solsticeRift_04 = new CantilenaReperca();
        solsticeRift_04.play();

        SolsticeRift solsticeRift_05 = new PhantomRage();
        solsticeRift_05.play();

    }
}
