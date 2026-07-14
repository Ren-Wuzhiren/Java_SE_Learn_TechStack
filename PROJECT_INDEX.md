# Java SE 学习作品集 - 项目索引

本索引按学习阶段组织，涵盖 2026.02 ~ 2026.05 期间的 23 个独立模块。

---

## 阶段一：Java 基础（01-Base 系列）

**学习目标**：掌握 Java 基础语法、面向对象入门、继承体系。

### 基础语法
- **[01-Base-Variables-Operators](01-Base-Variables-Operators/README.md)** - 变量、数据类型、运算符
- **[01-Base-String-Array](01-Base-String-Array/README.md)** - 字符串基础、数组操作

### 类与对象
- **[01-Base-Class-Object](01-Base-Class-Object/README.md)** - 类与对象、封装、构造方法

### 继承体系
- **[01-Base-Inheritance](01-Base-Inheritance/README.md)** - 继承、方法重写、super 关键字

---

## 阶段二：面向对象与集合（02-Train 系列）

**学习目标**：深入 OOP 三大特性、集合框架、Lambda 表达式、算法实现。

### OOP 核心特性
- **[02-Train-Encapsulation](02-Train-Encapsulation/README.md)** - 封装、访问修饰符
- **[02-Train-Inheritance-Static](02-Train-Inheritance-Static/README.md)** - 继承、Static 关键字、方法重写
- **[02-Train-Polymorphism](02-Train-Polymorphism/README.md)** - 多态、向上转型、instanceof
- **[02-Train-Abstract-Interface](02-Train-Abstract-Interface/README.md)** - 抽象类、接口、内部类

### 基础练习
- **[02-Train-Methods](02-Train-Methods/README.md)** - 方法定义、参数传递、返回值
- **[02-Train-Object-Array](02-Train-Object-Array/README.md)** - 对象数组、综合应用

### 字符串专题
- **[02-Train-String-Basics](02-Train-String-Basics/README.md)** - String 基础操作
- **[02-Train-String-Creation](02-Train-String-Creation/README.md)** - String 创建方式、字符串池

### API 与综合应用
- **[02-Train-API-Practice](02-Train-API-Practice/README.md)** - Java API 综合应用（String/Math/Random/Scanner）
- **[02-Train-Student-System](02-Train-Student-System/README.md)** - 学生管理系统（CRUD 综合实战）

### 集合框架
- **[02-Train-Collection-List](02-Train-Collection-List/README.md)** - Collection 接口、List 集合（ArrayList/LinkedList）
- **[02-Train-Set-Map](02-Train-Set-Map/README.md)** - Set 集合、Map 集合、TreeSet 排序、HashTable

### Lambda 与算法
- **[02-Train-Algorithm-Lambda](02-Train-Algorithm-Lambda/README.md)** - Lambda 表达式、排序算法（冒泡/选择/插入/快速）、查找算法（二分/分块）

---

## 阶段三：高级特性（03-Module 系列）

**学习目标**：掌握异常处理、IO 流、Stream API、反射与注解等高级特性。

### 异常处理
- **[03-Module-Exception](03-Module-Exception/README.md)** - 异常处理、try-catch-finally、自定义异常

### String 深入
- **[03-Module-String-API](03-Module-String-API/README.md)** - String 类方法、StringBuilder/StringBuffer

### 常用工具类
- **[03-Module-Array-Math-Date](03-Module-Array-Math-Date/README.md)** - Arrays 工具类、Math 类、日期时间 API

### 文件 IO
- **[03-Module-IO-Stream](03-Module-IO-Stream/README.md)** - 文件 IO、字节流、对象序列化

### 函数式编程
- **[03-Module-Stream-API](03-Module-Stream-API/README.md)** - Stream API 流式操作（filter/map/sorted/collect）

### 反射与注解
- **[03-Module-Annotation-Reflection](03-Module-Annotation-Reflection/README.md)** - 反射、注解

---

## 学习路径建议

### 初学者路径（基础扎实）
1. 01-Base 全部（2-3 周）
2. 02-Train-Encapsulation → 02-Train-Inheritance-Static → 02-Train-Polymorphism（2 周）
3. 02-Train-Collection-List → 02-Train-Set-Map（2 周）
4. 03-Module-IO-Stream → 03-Module-Stream-API（2 周）

### 进阶路径（算法与高级特性）
1. 02-Train-Algorithm-Lambda（排序/查找算法）
2. 03-Module-Annotation-Reflection（反射与注解）
3. 结合 03-Module-IO-Stream + 03-Module-Stream-API 实现数据处理项目

### 面试准备路径
1. **OOP 三大特性**：02-Train-Encapsulation、02-Train-Polymorphism、02-Train-Abstract-Interface
2. **集合框架**：02-Train-Collection-List、02-Train-Set-Map
3. **算法**：02-Train-Algorithm-Lambda（排序/查找）
4. **高级特性**：03-Module-Annotation-Reflection（反射）、03-Module-Stream-API

---

## 技术栈

- **JDK**：17
- **IDE**：IntelliJ IDEA
- **构建工具**：无（纯 javac 编译）
- **编码规范**：UTF-8、4 空格缩进、LF 换行
- **测试框架**：JUnit 5（部分模块）

---

## 快速开始

### 克隆仓库
```bash
git clone <仓库地址>
cd Demo
```

### IntelliJ IDEA 方式（推荐）
```
打开模块 → 找到包含 main() 的类 → 点击行号旁绿色三角 → Run
```

### 命令行方式
```bash
# 编译单个文件
cd <模块名>/src
javac -d ../out/production/<模块名> -encoding UTF-8 <包名>/<文件名>.java

# 运行
cd ../out/production/<模块名>
java <包名>.<主类名>

# Java 11+ 单文件直接运行
java <模块名>/src/<包名>/<文件名>.java
```

---

## 项目统计

- **模块数量**：23 个独立模块
- **Java 文件**：238 个
- **可运行入口**：142 个 main 方法
- **学习周期**：2026.02 ~ 2026.05（约 3 个月）
- **代码行数**：约 15,000+ 行（包含注释）

---

## 改造说明

本仓库经过标准化改造，包含以下优化：

1. **文件夹命名规范**：采用三段式命名（01-Base-*/02-Train-*/03-Module-*）
2. **编码统一**：全部源文件统一为 UTF-8 无 BOM 编码
3. **格式化规范**：4 空格缩进、LF 换行、标准导包顺序
4. **工程配置**：生成 .gitignore、.editorconfig、.idea/encodings.xml
5. **文档完善**：每个模块独立 README、总索引、根目录主 README

---

## 相关文档

- [CLAUDE.md](CLAUDE.md) - 项目指导文档（面向 AI 助手）
- [README.md](README.md) - 项目主文档

---

**最后更新**：2026-07-14
