# 02-Train-Abstract-Interface

**项目类型**：Java SE 专项练习  
**知识点**：抽象类、接口、内部类

## 学习目标
- 掌握抽象类的定义与使用（abstract）
- 掌握接口的定义与实现（interface/implements）
- 理解抽象类与接口的区别
- 掌握内部类（成员内部类、局部内部类、匿名内部类）

## 运行方式
```bash
# IntelliJ IDEA
打开模块 → 右键 demo1 包下的入口类 → Run

# 命令行
cd 02-Train-Abstract-Interface/src
javac -encoding UTF-8 demo1/*.java
java demo1.Animal
```

## 核心文件
- `demo1/Animal.java` - 抽象类示例
- `demo1/Swim.java` - 接口示例
- `demo1/Dog.java` / `Frog.java` / `Rabbit.java` - 抽象类继承与接口实现
