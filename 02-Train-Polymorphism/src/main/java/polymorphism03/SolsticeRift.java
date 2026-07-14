package polymorphism03;

public class SolsticeRift {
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



    private String artwork;
    private String author;

    public SolsticeRift() {
    }

    public SolsticeRift(String artwork, String author) {
        this.artwork = artwork;
        this.author = author;
    }

    /**
     * 获取
     * @return artwork
     */
    public String getArtwork() {
        return artwork;
    }

    /**
     * 设置
     * @param artwork
     */
    public void setArtwork(String artwork) {
        this.artwork = artwork;
    }

    /**
     * 获取
     * @return author
     */
    public String getAuthor() {
        return author;
    }

    /**
     * 设置
     * @param author
     */
    public void setAuthor(String author) {
        this.author = author;
    }

    public void play() {
        System.out.println("正在鉴赏Solstice Rift专辑中作者的作品");
    }
}
