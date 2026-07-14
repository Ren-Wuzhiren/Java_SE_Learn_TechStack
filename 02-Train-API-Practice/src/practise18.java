public class practise18 {
    public static void main(String[] args) {
        /*
            给定两个字符串，A 和 B。
            A 的旋转操作就是将 A 最左边的字符移动到最右边。
            例如，若 A='abcde', 在移动一次之后结果就是 'bcdea'
            如果在若干次调整操作之后，A 能变成 B, 那么返回 True
            如果不能匹配成功，则返回 false
        */

        //1.定义两个字符串
        String strA = "abcde";
        String strB = "cdeab";

        //2.调用方法进行比较
        boolean result = cheak(strA, strB);

        System.out.println(result);
    }

    public static boolean cheak(String strA, String strB){
        for (int i = 0; i < strA.length(); i++) {
            strA = rotateStr(strA);
            if(strA.equals(strB)){
                return true;
            }
        }

        return false;
    }

    //作用: 旋转字符串, 把左侧的字符串移动到右侧去
    //形参: 旋转前的字符串
    //返回值: 旋转后的字符串
    public static String rotateStr(String str){
        //套路:
        //如果我们看到要修改的字符串内容
        //可以有2个办法:
        //1.用substring进行截取, 把左边的字符截取出来拼接到右侧去
        //2.可以把字符串先变成一个字符数组, 然后调整字符数组里面数据, 最后再把字符数组变成字符串

        //"ABC" -> ['A','B','C'] ['B','C','A']
        char[] arr = str.toCharArray();
        //拿到索引0上的字符
        char first = arr[0];
        //把剩余的字符依次往前挪一个
        for (int i = 1; i < arr.length; i++) {
            arr[i - 1] = arr[i];
        }

        //把原来索引0上的字符放到最后一个索引
        arr[arr.length - 1] = first;

        //利用字符数组创建一个字符串对象
        String result = new String(arr);
        return result;

        /*
            //截取思路
            //获取最左侧那个字符
            char first = str.charAt(0);
            //获取剩余的字符
            String end = str.substring(1);
            return end + first;
        */

    }
}
