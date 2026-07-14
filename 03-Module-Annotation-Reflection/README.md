# 03-Module-Annotation-Reflection

**项目类型**：Java SE 专题模块  
**知识点**：反射、注解

## 学习目标
- 理解反射的概念与应用场景
- 掌握 Class 对象的三种获取方式
- 掌握反射操作构造方法、成员变量、方法
- 掌握自定义注解的编写
- 掌握注解的解析与应用

## 运行方式
```bash
# IntelliJ IDEA
打开模块 → 右键 reflect 或 Annotation 包下的 Demo*.java → Run

# 命令行 - 反射示例
cd 03-Module-Annotation-Reflection/src
javac -encoding UTF-8 reflect/reflectDemo1.java
java reflect.reflectDemo1

# 命令行 - 注解示例
javac -encoding UTF-8 Annotation/*.java
java Annotation.annotatedDemo1
```

## 核心文件
### 反射
- `reflect/reflectDemo1.java` - 获取 Class 对象
- `reflect/reflectDemo2.java` - 反射操作构造方法
- `reflect/reflectDemo3.java` - 反射操作成员变量
- `reflect/reflectDemo4.java` ~ `reflectDemo7.java` - 反射操作方法、综合应用

### 注解
- `Annotation/annotatedDemo1.java` - 自定义注解
- `Annotation/annotatedDemo2.java` - 注解解析
- `Annotation/annotatedDemo3.java` - 注解综合应用
