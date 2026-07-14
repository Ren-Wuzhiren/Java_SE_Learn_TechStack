# 03-Module-Exception

**项目类型**：Java SE 专题模块  
**知识点**：异常处理

## 学习目标
- 理解异常的概念与分类（Checked/Unchecked）
- 掌握 try-catch-finally 的使用
- 掌握 throw 与 throws 的区别
- 掌握自定义异常的编写
- 理解异常链与异常传播

## 运行方式
```bash
# IntelliJ IDEA
打开模块 → 右键 ExceptionDemo 包下的入口类 → Run

# 命令行
cd 03-Module-Exception/src
javac -encoding UTF-8 ExceptionDemo/*.java
java ExceptionDemo.Demo1
```

## 核心文件
- `ExceptionDemo/Demo1.java` - 异常基础
- `ExceptionDemo/Demo2.java` - try-catch-finally
- `ExceptionDemo/Demo3.java` - 自定义异常
