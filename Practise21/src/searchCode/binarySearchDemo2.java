package searchCode;

public class binarySearchDemo2 {
    public static void main(String[] args) {
        /*
            分块查找
            核心思想：
                块内无序，块间有序
            实现步骤：
                1.创建数组blockArr存放每一个块对象的信息
                2.先查找blockArr确定要查找的数据属于哪一块
                3.再单独遍历这一块数据即可
        */

        int[] arr = {16, 5, 9, 12, 21, 18,
                32, 23, 37, 26, 45, 34,
                50, 48, 61, 52, 73, 66};

        Block1 b1 = new Block1(21,0,5);
        Block1 b2 = new Block1(45,6,11);
        Block1 b3 = new Block1(73,12,17);

        int num = 26;

        Block1[] block1Arr = {b1, b2, b3};

        int index = getIndex(num, arr, block1Arr);

        System.out.println(index);

    }

    public static int getIndex(int num, int[] arr, Block1[] block1Arr){
        //我要干什么？我要拿到数组arr里的索引
        //我需要什么？我需要测试样例num, 数组arr和块数组blockArr

        //我要利用findBlock1Index拿到block1Index
        int block1Index = findBlock1Index(num, block1Arr);

        //我要对block1Index做判断
        if(block1Index == -1){
            //表示num不在数组arr里
            return -1;
        }

        //我要利用块数组拿到startIndex和endIndex划定数组范围
        int startIndex = block1Arr[block1Index].getStartIndex();
        int endIndex = block1Arr[block1Index].getEndIndex();

        //最后我要遍历数组arr, 如果我的num == arr[i], 我就把arr索引返回
        for (int i = startIndex; i <= endIndex; i++) {
            if(arr[i] == num){
                return i;
            }
        }

        //如果我根本没找着我就返回-1
        return -1;
    }

    public static int findBlock1Index(int num, Block1[] block1Arr){
        //我要干什么？我要拿到块索引
        //我需要什么？需要比较的测试样例num和块数组blockArr
        for (int i = 0; i < block1Arr.length; i++) {
            //如果num小于等于Block1的其中一个变量的max值
            if (num <= block1Arr[i].getMax()){
                //那么我就可以返回块的索引
                return i;
            }
        }

        //如果超过最后一个块的最大值，还没找到就返回-1
        return -1;
    }
}

class Block1 {
    private int max;
    private int startIndex;
    private int endIndex;


    public Block1() {
    }

    public Block1(int max, int startIndex, int endIndex) {
        this.max = max;
        this.startIndex = startIndex;
        this.endIndex = endIndex;
    }

    /**
     * 获取
     * @return max
     */
    public int getMax() {
        return max;
    }

    /**
     * 设置
     * @param max
     */
    public void setMax(int max) {
        this.max = max;
    }

    /**
     * 获取
     * @return startIndex
     */
    public int getStartIndex() {
        return startIndex;
    }

    /**
     * 设置
     * @param startIndex
     */
    public void setStartIndex(int startIndex) {
        this.startIndex = startIndex;
    }

    /**
     * 获取
     * @return endIndex
     */
    public int getEndIndex() {
        return endIndex;
    }

    /**
     * 设置
     * @param endIndex
     */
    public void setEndIndex(int endIndex) {
        this.endIndex = endIndex;
    }

    public String toString() {
        return "Block1{max = " + max + ", startIndex = " + startIndex + ", endIndex = " + endIndex + "}";
    }
}