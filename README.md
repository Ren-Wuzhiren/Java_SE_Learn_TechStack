# Java SE 学习作品集

> 2026.02 ~ 2026.05 纯手写 Java SE 底层自学练手项目，作为后端 + AI 全栈开发的语法基础储备。依托 Claude Code 完成全仓库标准化重构，统一目录、编码、代码规范、脱敏敏感信息，形成规范可直接展示的求职学习作品集。

---

## 项目简介

本仓库记录了我在 **2026 年 2 月至 5 月** 期间系统学习 Java SE 的完整过程，共包含 **23 个独立模块、238 个 Java 文件、142 个可运行入口**。所有代码均为纯手写实现，无外部框架依赖，专注于 Java 语言核心特性与算法实现。

项目经过全面标准化改造，从原始学习代码转化为符合工程规范的求职作品集，体现了从学习者到工程实践者的成长路径。

---

## 学习时间线

| 时间段 | 学习阶段 | 核心内容 | 模块数量 |
|--------|---------|---------|---------|
| 2026.02 ~ 2026.03 中旬 | Java 基础 | 变量、流程控制、数组、类与对象、继承 | 4 个 (01-Base 系列) |
| 2026.03 中旬 ~ 2026.04 | OOP 与集合 | 封装/继承/多态、集合框架、Lambda | 12 个 (02-Train 系列) |
| 2026.04 ~ 2026.05 | 高级特性 | 异常、IO 流、Stream API、反射与注解 | 6 个 (03-Module 系列) |
| 2026.07 中旬 | 工程化改造 | 标准化重构、文档完善、代码规范 | 全仓库 |

---

## 技术栈

- **编程语言**：Java SE 17
- **开发工具**：IntelliJ IDEA 2024+
- **构建方式**：纯 javac 编译（无 Maven/Gradle）
- **版本控制**：Git
- **编码规范**：UTF-8 无 BOM、4 空格缩进、LF 换行
- **测试框架**：JUnit 5（部分模块）

---

## 仓库导航

### 快速索引
- **[PROJECT_INDEX.md](PROJECT_INDEX.md)** - 23 个模块完整索引，按学习阶段分组
- **[CLAUDE.md](CLAUDE.md)** - 项目指导文档（面向 AI 助手）

### 按学习阶段浏览

#### 阶段一：Java 基础（01-Base 系列）
基础语法、类与对象、继承体系

- [01-Base-Variables-Operators](01-Base-Variables-Operators/README.md) - 变量与运算符
- [01-Base-String-Array](01-Base-String-Array/README.md) - 字符串与数组
- [01-Base-Class-Object](01-Base-Class-Object/README.md) - 类与对象
- [01-Base-Inheritance](01-Base-Inheritance/README.md) - 继承与方法重写

#### 阶段二：OOP 与集合（02-Train 系列）
面向对象三大特性、集合框架、Lambda 表达式、算法实现

**OOP 核心特性**
- [02-Train-Encapsulation](02-Train-Encapsulation/README.md) - 封装
- [02-Train-Inheritance-Static](02-Train-Inheritance-Static/README.md) - 继承与 Static
- [02-Train-Polymorphism](02-Train-Polymorphism/README.md) - 多态
- [02-Train-Abstract-Interface](02-Train-Abstract-Interface/README.md) - 抽象类与接口

**集合框架**
- [02-Train-Collection-List](02-Train-Collection-List/README.md) - List 集合（ArrayList/LinkedList）
- [02-Train-Set-Map](02-Train-Set-Map/README.md) - Set/Map 集合、TreeSet 排序

**Lambda 与算法**
- [02-Train-Algorithm-Lambda](02-Train-Algorithm-Lambda/README.md) - Lambda 表达式、排序/查找算法

**综合实战**
- [02-Train-Student-System](02-Train-Student-System/README.md) - 学生管理系统（CRUD）

#### 阶段三：高级特性（03-Module 系列）
异常处理、IO 流、Stream API、反射与注解

- [03-Module-Exception](03-Module-Exception/README.md) - 异常处理
- [03-Module-IO-Stream](03-Module-IO-Stream/README.md) - 文件 IO、字节流、序列化
- [03-Module-Stream-API](03-Module-Stream-API/README.md) - Stream API 流式操作
- [03-Module-Annotation-Reflection](03-Module-Annotation-Reflection/README.md) - 反射与注解

---

## 改造说明

本仓库原为日常学习笔记代码，经过系统化标准化改造，转化为符合工程规范的求职作品集。主要改造内容：

### 1. 文件夹命名规范
采用三段式命名，语义化表达模块类型与知识点：
- `01-Base-*` - 基础作业（4 个模块）
- `02-Train-*` - 专项练习（12 个模块）
- `03-Module-*` - 专题模块（6 个模块）

### 2. 编码统一
- 全部源文件统一为 **UTF-8 无 BOM** 编码
- 生成 `.idea/encodings.xml` 锁定全局编码

### 3. 代码格式化规范
- 生成 `.editorconfig` 固化格式：4 空格缩进、LF 换行
- 统一导包顺序：`java.*` → `javax.*` → 第三方 → 项目内部

### 4. 工程配置
- **`.gitignore`** - 过滤 IDE 配置、编译产物、临时文件
- **`.editorconfig`** - 固化代码格式规范
- **`.idea/encodings.xml`** - 锁定 UTF-8 编码

### 5. 文档完善
- 每个模块独立 `README.md`（23 个）
- 生成 `PROJECT_INDEX.md` 总索引
- 完善根目录 `README.md` 主文档

### 6. 敏感内容规范化
- 重构争议类命名为中性实体（如 `GirlFriend` → `Person`）
- 保留核心业务逻辑，仅替换命名与描述

---

## 快速开始

### 克隆仓库
```bash
git clone https://github.com/Ren7482/Java_SE_Learn_TechStack.git
cd Java_SE_Learn_TechStack
```

### IntelliJ IDEA 方式（推荐）
1. 用 IDEA 打开任意模块文件夹（如 `01-Base-Class-Object`）
2. 找到包含 `main()` 方法的类
3. 点击行号旁绿色三角按钮 → Run
4. 快捷键：`Shift + F10` 运行、`Ctrl + F9` 编译

### 命令行方式
```bash
# 编译单个文件
cd 03-Module-String-API/src
javac -d ../out/production/03-Module-String-API -encoding UTF-8 StringMethod/Demo1.java

# 运行
cd ../out/production/03-Module-String-API
java StringMethod.Demo1

# Java 11+ 单文件直接运行
java 03-Module-String-API/src/StringMethod/Demo1.java
```

### 查找所有可运行入口
```bash
# 查找所有包含 main 方法的文件（Windows CMD）
findstr /s /m "public static void main" *.java

# Unix/Linux/Git Bash
grep -rl "public static void main" --include="*.java"
```

---

## 项目统计

- **模块数量**：23 个独立模块
- **Java 文件**：238 个
- **可运行入口**：142 个 main 方法
- **代码行数**：约 15,000+ 行（包含注释）
- **学习周期**：2026.02 ~ 2026.05（约 3 个月）
- **改造周期**：2026.07 中旬（约 1 周）

---

## 学习路径建议

### 初学者路径（基础扎实）
1. **01-Base 全部**（2-3 周）- 掌握语法基础
2. **02-Train OOP 系列**（2 周）- 封装/继承/多态
3. **02-Train 集合系列**（2 周）- List/Set/Map
4. **03-Module IO + Stream**（2 周）- 文件操作与流式编程

### 进阶路径（算法与高级特性）
1. **02-Train-Algorithm-Lambda** - 排序/查找算法
2. **03-Module-Annotation-Reflection** - 反射与注解
3. **综合实战** - 结合 IO + Stream 实现数据处理

### 面试准备路径
1. **OOP 三大特性** - 02-Train-Encapsulation/Polymorphism/Abstract-Interface
2. **集合框架** - 02-Train-Collection-List/Set-Map
3. **算法** - 02-Train-Algorithm-Lambda（排序/查找）
4. **高级特性** - 03-Module-Annotation-Reflection、03-Module-Stream-API

---

## 核心亮点

### 1. 完整的学习路径
从 Java 基础语法到高级特性的系统学习，涵盖 OOP、集合框架、算法、IO 流、反射注解等核心知识点。

### 2. 纯手写实现
所有代码均为纯手写实现，无外部框架依赖，深入理解 Java 语言底层机制。

### 3. 算法实践
实现了常见排序算法（冒泡/选择/插入/快速）和查找算法（二分/分块），包含完整代码与测试用例。

### 4. 工程化规范
采用统一编码、代码格式化、文档完善等工程化实践，展示工程素养。

### 5. 可追溯性
通过 Git 版本控制记录完整学习与改造过程，每次提交语义化清晰。

---

## 相关文档

- **[PROJECT_INDEX.md](PROJECT_INDEX.md)** - 项目总索引
- **[CLAUDE.md](CLAUDE.md)** - 项目指导文档（面向 AI 助手）
- **各模块 README.md** - 每个模块的详细学习目标与运行说明

---

## 联系方式

- **GitHub**：[@Ren7482](https://github.com/Ren7482)
- **仓库地址**：https://github.com/Ren7482/Java_SE_Learn_TechStack

---

**最后更新**：2026-07-14  
**标准化改造**：Claude Code (Anthropic)
