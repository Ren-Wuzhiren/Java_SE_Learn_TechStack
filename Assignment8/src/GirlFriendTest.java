public class GirlFriendTest {
    public static void main(String[] args) {
        /*
            我女朋友叫凤姐,身高155.0厘米,体重130.0斤
            女朋友帮我洗衣服
            女朋友给我做饭
        */
        GirlFriend g1 = new GirlFriend("凤姐", 155.0, 130.0);

        g1.show();
        g1.wash();
        g1.cook();
    }
}
