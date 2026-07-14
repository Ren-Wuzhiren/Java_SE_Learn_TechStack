# 02-Train-Algorithm-Lambda

**项目类型**：Java SE 专项练习  
**知识点**：Lambda 表达式、排序算法、查找算法

## 学习目标
- 掌握 Lambda 表达式语法
- 理解函数式接口（@FunctionalInterface）
- 掌握常见排序算法（冒泡/选择/插入/快速）
- 掌握查找算法（二分查找/分块查找）

## 运行方式
```bash
# IntelliJ IDEA
打开模块 → 右键对应包下的 Demo*.java → Run

# 命令行 - Lambda 示例
cd 02-Train-Algorithm-Lambda/src
javac -encoding UTF-8 LambdaDemo/*.java
java LambdaDemo.LambdaDemo1

# 命令行 - 排序算法
javac -encoding UTF-8 sortCode/*.java
java sortCode.BubbleDemo
```

## 核心文件
### Lambda 表达式
- `LambdaDemo/LambdaDemo1.java` - Lambda 基础语法
- `LambdaDemo/LambdaDemo2.java` - 函数式接口应用

### 排序算法
- `sortCode/BubbleDemo.java` - 冒泡排序
- `sortCode/SelectionDemo.java` - 选择排序
- `sortCode/InsertDemo.java` - 插入排序
- `sortCode/QuickSortDemo.java` - 快速排序

### 查找算法
- `searchCode/basicSearchDemo.java` - 基本查找
- `searchCode/binarySearchDemo1.java` - 二分查找
- `searchCode/blockSearchDemo.java` - 分块查找
