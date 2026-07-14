# 03-Module-Stream-API

**项目类型**：Java SE 专题模块  
**知识点**：Stream API 流式操作

## 学习目标
- 理解 Stream 的概念与优势
- 掌握 Stream 的创建方式
- 掌握中间操作（filter/map/sorted/distinct）
- 掌握终止操作（forEach/collect/reduce）
- 理解 Stream 的惰性求值机制

## 运行方式
```bash
# IntelliJ IDEA
打开模块 → 右键 StreamDemo 包下的 Demo*.java → Run

# 命令行
cd 03-Module-Stream-API/src
javac -encoding UTF-8 StreamDemo/Demo1.java
java StreamDemo.Demo1
```

## 核心文件
- `StreamDemo/Demo1.java` - Stream 基础操作（filter/map/forEach）
- `StreamDemo/Demo2.java` - Stream 高级操作（sorted/collect/reduce）
