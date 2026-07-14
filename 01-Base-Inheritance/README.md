# 01-Base-Inheritance

**项目类型**：Java SE 基础作业  
**知识点**：继承、方法重写、super 关键字

## 学习目标
- 掌握继承的语法（extends）
- 理解方法重写（@Override）
- 掌握 super 关键字调用父类构造方法和成员
- 理解继承的访问权限

## 运行方式
```bash
# IntelliJ IDEA
打开模块 → 右键任意 Test.java → Run

# 命令行
cd 01-Base-Inheritance/src
javac -encoding UTF-8 a1demo1/*.java
java a1demo1.Employee
```

## 核心文件
- `a1demo1/` - 员工继承体系（Employee → Lecturer/Maintainer/Buyer）
- `a2demo2/` - 教学管理系统（tlias: Student/Teacher 继承）
- `a3demo3/` - 手机类继承示例
