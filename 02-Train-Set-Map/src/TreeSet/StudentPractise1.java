package TreeSet;

public class StudentPractise1 implements Comparable<StudentPractise1> {
    /*
        需求：创建 5 个学生对象
        属性：(姓名，年龄，语文成绩，数学成绩，英语成绩),
        按照总分从高到低输出到控制台
        如果总分一样，按照语文成绩排
        如果语文一样，按照数学成绩排
        如果数学成绩一样，按照英语成绩排
        如果英文成绩一样，按照年龄排
        如果年龄一样，按照姓名的字母顺序排
        如果都一样，认为是同一个学生，不存。
    */

    private String name;
    private int age;
    private double ChineseScore;
    private double MathScore;
    private double EngishScore;


    public StudentPractise1() {
    }

    public StudentPractise1(String name, int age, double ChineseScore, double MathScore, double EngishScore) {
        this.name = name;
        this.age = age;
        this.ChineseScore = ChineseScore;
        this.MathScore = MathScore;
        this.EngishScore = EngishScore;
    }

    /**
     * 获取
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * 设置
     * @param name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * 获取
     * @return age
     */
    public int getAge() {
        return age;
    }

    /**
     * 设置
     * @param age
     */
    public void setAge(int age) {
        this.age = age;
    }

    /**
     * 获取
     * @return ChineseScore
     */
    public double getChineseScore() {
        return ChineseScore;
    }

    /**
     * 设置
     * @param ChineseScore
     */
    public void setChineseScore(double ChineseScore) {
        this.ChineseScore = ChineseScore;
    }

    /**
     * 获取
     * @return MathScore
     */
    public double getMathScore() {
        return MathScore;
    }

    /**
     * 设置
     * @param MathScore
     */
    public void setMathScore(double MathScore) {
        this.MathScore = MathScore;
    }

    /**
     * 获取
     * @return EngishScore
     */
    public double getEngishScore() {
        return EngishScore;
    }

    /**
     * 设置
     * @param EngishScore
     */
    public void setEngishScore(double EngishScore) {
        this.EngishScore = EngishScore;
    }

    public String toString() {
        return "StudentPractise1{name = " + name + ", age = " + age + ", ChineseScore = " + ChineseScore + ", MathScore = " + MathScore + ", EngishScore = " + EngishScore + "}";
    }


    @Override
    public int compareTo(StudentPractise1 o) {
        double sum1 = this.getChineseScore() + this.getMathScore() + this.getEngishScore();
        double sum2 = o.getChineseScore() + o.getMathScore() + o.getEngishScore();
        double i = sum1 - sum2;
        i = i == 0 ? this.getChineseScore() - o.getChineseScore() : i;
        i = i == 0 ? this.getMathScore() - o.getMathScore() : i;
        i = i == 0 ? this.getEngishScore() - o.getEngishScore() : i;
        i = i == 0 ? this.getAge() - o.getAge() : i;
        i = i == 0 ? this.getName().compareTo(o.getName()) : i;
        return (int) i;
    }
}
