# 03-Module-IO-Stream

**项目类型**：Java SE 专题模块  
**知识点**：文件 IO、字节流、对象序列化

## 学习目标
- 掌握 File 类的文件和目录操作
- 掌握字节流（InputStream/OutputStream）的使用
- 理解文件的读写与拷贝
- 掌握对象序列化与反序列化
- 理解流的关闭与资源管理

## 运行方式
```bash
# IntelliJ IDEA
打开模块 → 右键任意 *.java → Run

# 命令行
cd 03-Module-IO-Stream/src
javac -encoding UTF-8 fileDemo1.java
java fileDemo1
```

## 核心文件
### File 类操作
- `fileDemo1.java` - File 类基础操作
- `fileDemo2.java` - 文件的创建与删除
- `fileDemo3.java` - 目录的遍历与递归
- `fileDemo4.java` - 文件信息获取

### 字节流
- `inputStream.java` - 字节输入流
- `outputStream.java` - 字节输出流
- `PictureDemo1.java` - 图片文件读写

### 对象序列化
- `Person.java` - 对象序列化示例
