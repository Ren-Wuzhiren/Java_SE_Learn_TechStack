# 02-Train-Inheritance-Static

**项目类型**：Java SE 专项练习  
**知识点**：继承、Static 关键字、方法重写

## 学习目标
- 理解 static 静态成员与实例成员的区别
- 掌握静态方法与静态变量的使用
- 掌握继承体系中的方法重写
- 理解静态代码块的执行时机

## 运行方式
```bash
# IntelliJ IDEA
打开模块 → 右键 oppextends 包下的入口类 → Run

# 命令行
cd 02-Train-Inheritance-Static/src
javac -encoding UTF-8 oppextends/*.java
java oppextends.Animal
```

## 核心文件
- `oppextends/Animal.java` - 动物父类
- `oppextends/Dog.java` / `Cat.java` - 子类继承示例
