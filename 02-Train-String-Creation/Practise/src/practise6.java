public class practise6 {
    public static void main(String[] args) {
        //infoMYUKKE_DOT();
        /*int sum = getSum(10,20,30);
        System.out.println(sum);*/

        /*double Area1 = Area(1.7,6.6);
        double Area2 = Area(1.9,6.4);
        if(Area1>Area2){
            System.out.println("第一个长方形面积更大");
        }else if(Area1 == Area2){
            System.out.println("两个长方形面积一样大");
        }else{
            System.out.println("第二个长方形面积更大");
        }*/

        /*
            int[] arr = {11,22,33,44,55};
            printArr(arr);
        */

        /*
            int[] arr = {3785,156,987,567,56,689,456};
            int max = max(arr);
            System.out.println(max);
        */

        /*
            int[] arr = {3785,156,987,567,56,689,456};
            boolean flag = contains(arr, 100);
            System.out.println(flag);
        */

        int[] arr = {1,2,3,4,5,6,7,8,9};

        int[] copyArr = copyOfRange(arr, 3, 7);

        for (int i = 0; i < copyArr.length; i++) {
            System.out.print(copyArr[i] + " ");
        }

    }

    /*
        public static void infoMYUKKE_DOT(){
            System.out.println("0.MYUKKE.的一撮粉丝喜欢管TA叫鱼，所以我们下文也用鱼来指代TA。");
            System.out.println("1.鱼的性别是“太空浮游生物”。一直打TA有点麻烦，我们用“他”来指代。");
            System.out.println("2.鱼的生日是1月18日，祝他生日快乐。");
            System.out.println(
                    "3.众所周知，鱼的曲子大多有股鱼味，鱼味就得活泼开朗。\n" +
                    "Era Breath是他为数不多能称为硬的曲子。\n" +
                    "约稿方最初的要求是“黑暗一些”，\n" +
                    "鱼冥思苦想，决定给曲子的人声采样加上黑嗓。");
            System.out.println("4.WE LOVE MYUKKE!!!");

        }
    */

    /*public static int getSum(int num1, int num2, int num3){
        int sum = num1 + num2 + num3;
        return sum;
    }*/

    //比较2个长方形的面积
    /*public static double Area(double length, double width){
        double Area = length * width;
        return Area;
    }*/

    /*
         需求：设计一个方法用于数组遍历，要求遍历的结果是在一行上的。例如：[11, 22, 33, 44, 55]
         * 思路：
         * ①因为要求结果在一行上输出，所以这里需要在学习一个新的输出语句System.out.print(“内容”);
         System.out.println(“内容”); 输出内容并换行
         System.out.print(“内容”); 输出内容不换行
         System.out.println(); 起到换行的作用
         * ②定义一个数组，用静态初始化完成数组元素初始化
         * ③定义一个方法，用数组遍历通用格式对数组进行遍历
         * ④用新的输出语句修改遍历操作
         * ⑤调用遍历方法
    */

    /*
        public static void printArr(int arr[]){
            System.out.print("[");
            for (int i = 0; i < arr.length; i++) {
                if(i == arr.length - 1){
                    System.out.print(arr[i]);
                }else{
                    System.out.print(arr[i] + ", ");
                }
            }
            System.out.print("]");
        }
    */

    /*
        需求：设计一个方法用于获取数组中元素的最大值
        思路：
        ①定义一个数组，用静态初始化完成数组元素初始化
        ②定义一个方法，用来获取数组中的最大值，最值的认知和讲解我们在数组中已经讲解过了
        ③调用获取最大值方法，用变量接收返回结果
        ④把结果输出在控制台
    */

    /*
        public static int max(int[] arr){
            int max = arr[0];
            for (int i = 1; i < arr.length; i++) {
                if(arr[i] > max){
                    max = arr[i];
                }
            }
            return max;
        }
    */

    //定义一个方法获取数字，在数组中的索引位置，将结果返回给调用处，如果有重复的，只要获取第一个即可。

    /*
        public static boolean contains(int[] arr, int num){
            for (int i = 0; i < arr.length; i++) {
                if(arr[i] == num){
                    return true;
                }
            }

            return false;
        }
    */

    /*
        定义一个方法copyOfRange(int[] arr,int from, int to)
        功能：
        将数组arr中从索引from（包含from）开始，到索引to结束（不包含to）的元素复制到新数组中，
        并将新数组返回。
    */

    public static int[] copyOfRange(int[] arr,int from, int to){
        //3 ~ 7: 3, 4, 5, 6
        int[] newArr = new int[to - from];
        int index = 0;
        for (int i = from; i < to; i++) {
            newArr[index] = arr[i];
            index++;
        }
        return newArr;
    }
}
