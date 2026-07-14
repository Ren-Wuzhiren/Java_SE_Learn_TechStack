# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## 项目概述

Java SE 自学作品集（2026.02 ~ 2026.05），包含 26 个独立模块、238 个 Java 文件、142 个可运行示例。每个模块是独立的 IntelliJ IDEA 项目，涵盖从基础语法到高级特性的完整学习路径。

**项目特点**：
- 纯 Java SE 标准库，无外部依赖
- 无构建工具（Maven/Gradle），直接使用 javac 编译
- 每个模块通过 `.iml` 文件独立管理
- JDK 17 统一配置

## 编译与运行

### IntelliJ IDEA 方式（推荐）

```
打开模块 → 找到包含 main() 的类 → 点击行号旁绿色三角 → Run
快捷键：Shift + F10（运行）、Ctrl + F9（编译）
编译输出：<模块>/out/production/<模块名>/
```

### 命令行方式

```cmd
# 编译单个文件
cd Module14\src
javac -d ..\out\production\Module14 -encoding UTF-8 StringMethod\Demo1.java

# 运行
cd ..\out\production\Module14
java StringMethod.Demo1

# Java 11+ 单文件直接运行
java Module14\src\StringMethod\Demo1.java

# 查找所有可运行入口
findstr /s /m "public static void main" *.java
```

## 项目结构

项目按学习阶段分为三类，采用统一三段式命名：01-Base（基础作业）、02-Train（专项练习）、03-Module（专题模块）。

### 01-Base 系列（基础作业）
- `01-Base-Assignment` - 入门练习
- `01-Base-OOP-Basic` - OOP 基础（GirlFriend, Phone, Manager, Coder 类练习）
- `01-Base-API-Practice` - API 练习
- `01-Base-Inheritance-System` - 继承体系（Employee/Teacher/Lecturer）

### 02-Train 系列（专项练习）
- `02-Train-Syntax-Basic` - 基础语法、学生管理系统
- `02-Train-Static-Inheritance` - Static 关键字、继承（oppextends 包：Animal/Dog/Cat 体系）
- `02-Train-Polymorphism` - 多态（polymorphism01-03 包）
- `02-Train-Abstract-Interface` - 抽象类与接口、内部类
- `02-Train-Encapsulation` - 封装（Phone, User 类练习）
- `02-Train-String-Creation` - 字符串创建与操作
- `02-Train-Algorithm-Lambda` - Lambda 表达式、排序算法（冒泡/选择/插入/快速）、查找算法（二分/分块）
  - `LambdaDemo/` - Lambda 语法、函数式接口
  - `sortCode/` - BubbleDemo, QuickSortDemo, InsertDemo, SelectionDemo
  - `searchCode/` - binarySearchDemo, blockSearchDemo, basicSearchDemo
- `02-Train-Collection-Basic` - 集合框架基础
  - `Collection/` - Collection 接口通用方法、Iterator
  - `List/` - ArrayList/LinkedList 操作
- `02-Train-Collection-Advanced` - 高级集合
  - `TreeSet/` - TreeSet 排序、Comparable/Comparator
  - `Map/` - HashMap 操作、三种遍历方式
  - `HashTable/` - HashTable 与 HashMap 区别
  - `Hashcode/` - hashCode() 和 equals() 原理

### 03-Module 系列（专题模块）
- `03-Module-Exception` - 异常处理（ExceptionDemo）
- `03-Module-String-API` - String 类方法（Demo1-5：字符串操作、StringBuilder/StringBuffer）
- `03-Module-Array-Math-Date` - 常用工具类（Arrays, Math, LocalDate）
- `03-Module-IO-Stream` - 文件 IO 操作
  - `fileDemo1-4.java` - File 类的文件和目录操作
  - `inputStream.java`, `outputStream.java` - 字节流
  - `PictureDemo1.java` - 图片文件读写
  - `Person.java` - 对象序列化
- `03-Module-Stream-API` - Stream API（Demo1-2：filter/map/sorted/forEach/collect）
- `03-Module-Annotation-Reflection` - 反射与注解
  - `reflect/reflectDemo1-7.java` - 获取 Class 对象、构造方法、成员变量、方法调用
  - `Annotation/` - 自定义注解、注解解析

## 核心知识点索引

| 技术领域 | 知识点 | 对应模块 | 关键文件 |
|---------|--------|---------|----------|
| **面向对象** | 继承 | 02-Train-Static-Inheritance | oppextends/Animal.java |
| | 多态 | 02-Train-Polymorphism | polymorphism01/Person.java |
| | 抽象类 | 02-Train-Abstract-Interface | demo1/Animal.java |
| | 接口 | 02-Train-Abstract-Interface | demo1/Swim.java |
| | 封装 | 02-Train-Encapsulation | Phone.java |
| **集合框架** | List | 02-Train-Collection-Basic | List/ListDemo1.java |
| | Set | 02-Train-Collection-Advanced | TreeSet/TreeSetDemo1.java |
| | Map | 02-Train-Collection-Advanced | Map/MapDemo1.java |
| **函数式编程** | Lambda | 02-Train-Algorithm-Lambda | LambdaDemo/LambdaDemo1.java |
| | Stream | 03-Module-Stream-API | StreamDemo/Demo1.java |
| **文件IO** | File 类 | 03-Module-IO-Stream | fileDemo1.java |
| | 字节流 | 03-Module-IO-Stream | inputStream.java |
| | 序列化 | 03-Module-IO-Stream | Person.java |
| **高级特性** | 反射 | 03-Module-Annotation-Reflection | reflect/reflectDemo1.java |
| | 注解 | 03-Module-Annotation-Reflection | Annotation/annotatedDemo1.java |
| **算法** | 排序 | 02-Train-Algorithm-Lambda | sortCode/BubbleDemo.java |
| | 查找 | 02-Train-Algorithm-Lambda | searchCode/binarySearchDemo1.java |

## 学习路径

### 阶段一：Java 基础（2-3周）
- **目标模块**：01-Base 全部
- **核心内容**：变量、数据类型、流程控制、数组、方法

### 阶段二：面向对象与集合（3-4周）
- **学习顺序**：02-Train-Static-Inheritance → 02-Train-Polymorphism → 02-Train-Abstract-Interface → 02-Train-Algorithm-Lambda → 02-Train-Collection-Basic → 02-Train-Collection-Advanced
- **重点难点**：
  - 02-Train-Static-Inheritance: 继承、super 关键字、方法重写
  - 02-Train-Polymorphism: 多态、向上转型、instanceof
  - 02-Train-Abstract-Interface: 抽象类、接口多实现
  - 02-Train-Algorithm-Lambda: Lambda 表达式、函数式接口
  - 02-Train-Collection-Basic/Advanced: ArrayList/LinkedList、HashSet/HashMap

### 阶段三：高级特性（3-4周）
- **目标模块**：03-Module-IO-Stream（IO流）、03-Module-Stream-API（Stream API）、03-Module-Annotation-Reflection（反射+注解）
- **实战方向**：
  - 用 Stream 处理文件数据（结合 03-Module-IO-Stream + 03-Module-Stream-API）
  - 用注解 + 反射实现简单测试框架（03-Module-Annotation-Reflection）

## 代码特点

### 包命名规范
项目中存在三种包结构：
1. **默认包**（早期模块）- 文件直接位于 `src/` 根目录，无 package 声明
2. **子目录包名**（进阶模块）- 如 `oppextends`, `polymorphism01`, `LambdaDemo`
3. **标准包名**（规范示例）- 如 `Demo3` 使用 `com.demo` 包结构

### 入口类查找
项目包含 142 个 main 方法入口，主要命名模式：
- `*Test.java`, `Test.java` - 测试类
- `*Demo*.java` - 演示类
- `practise*.java`, `Assignment*.java` - 练习类
- `StudentSystem.java`, `App.java` - 系统主类

### 代码编码
- 所有源文件使用 UTF-8 编码
- 编译时需指定 `-encoding UTF-8` 参数避免中文乱码

# 全局标准化强制执行约束（人工自定义顶层规则）

> 核心原则：Opus 负责规划评审，Sonnet 负责批量落地；所有批量操作需人工确认，全程不修改手写核心业务逻辑。

## 一、分层模型分工与执行铁律
### 1. 模型分工

- **Opus**：全仓库扫描、方案规划、风险识别、结果评审，不执行大批量机械操作
- **Sonnet**：按确认后的方案落地执行，输出每批次 diff 变更清单，不擅自调整核心规则

### 2. 通用执行铁律

1. 确认前置：所有批量修改、删除、覆盖必须先输出方案/变更清单，收到明确确认才可执行
2. 分批执行：按目录分类分批推进，每批次完成后输出校验结果，确认后进入下一批
3. 核心代码保护：全程保留手写业务逻辑、算法实现，仅调整结构、格式、配置、测试文本
4. Git 可追溯：所有文件操作通过 Git 指令完成，保留完整版本历史，支持回滚

## 二、前置安全兜底规则
### 1. 双重备份（批量改造前必做）
- **Git 快照**：先执行全量提交固化原始状态，提供全局回滚指令
- **物理备份**：多批次叠加改造时，生成项目同级完整备份文件夹，改造完成前不得删除

### 2. 分级回滚机制
- 局部偏差：单文件/单目录错误，局部恢复指定路径
- 全局异常：全仓库回滚至备份提交点
- 极端损坏：使用本地物理备份完整覆盖原仓库

## 三、仓库工程规范
### 1. 文件夹命名规范
- 自主练习：`Practise+序号-核心知识点`
- 课程模块：`Module+序号-模块名称`
- 阶段作业：`Assignment+序号-任务主题`
- 仅重命名文件夹，不改动内部代码；通过 `git mv` 执行，保留文件历史

### 2. 编码统一规范
- 所有 `.java` 源码统一为 **UTF-8 无 BOM** 编码，禁止使用 IDEA 一键转换功能
- 生成 `.idea/encodings.xml` 锁定全局编码，纳入 Git 追踪

### 3. 代码格式化规范
- 4 空格缩进、LF 换行、标准导包顺序、统一命名规范
- 生成 `.editorconfig` 固化格式，批量格式化仅调整空格/换行/导包，不修改业务逻辑

### 4. Maven 工程标准化
- 裸 Java 项目统一为标准 Maven 结构，Java SE 项目保持轻量化，仅保留基础依赖
- 原有源码通过 `git mv` 迁移，不修改手写代码，仅补充工程骨架

### 5. .gitignore 全局规范
- 统一过滤 IDE 缓存、编译产物、敏感配置、临时文件，纳入 Git 追踪

## 四、代码架构分层规则
### 1. Java SE 项目（禁止强行引入 Web 代码）
- 采用 Entity 实体层、Util 工具层、Test 入口层三层轻量化拆分，降低耦合

### 2. Web 业务项目
- 严格遵循 Controller / Service / Mapper 三层架构，职责边界清晰

### 3. 权限规则
- 缺失分层仅可主动提醒，未收到用户确认，禁止擅自新增 Controller、Web 配置与依赖

## 五、内容安全与伦理规范
### 1. 敏感信息脱敏
- 全量扫描源码与配置文件，数据库凭证、API 密钥、低俗测试文本统一替换为中性占位符
- 输出风险清单，用户确认后批量替换，仅修改字符串字面量

### 2. 争议内容管控
- 重度争议项目：说明风险，确认后通过 `git rm` 删除，保留版本记录
- 轻度违和内容：重构为通用中立实体，完整保留核心训练逻辑，仅替换案例描述

### 3. 测试样例规范
- 实体姓名使用标准中性英文双名，禁止低俗、婚恋相关命名

## 六、文档与项目定性规则
1. **项目定性**：每个子项目生成独立 README，首行标注项目类型与知识点定位；根目录生成 `PROJECT_INDEX.md` 总索引，按学习阶段分组汇总
2. **单元测试骨架**：基于 JUnit 5 生成核心类测试骨架，仅保留注解与方法定义，不写断言逻辑
3. **主 README**：包含学习背景、技术时间线、仓库导航、改造说明，体现成长叙事与工程规范

## 七、标准工作流执行顺序
1. 前置双重备份
2. 统一文件夹命名
3. 批量统一 UTF-8 编码
4. 全仓库代码格式化
5. 分层架构解耦
6. Maven 工程标准化
7. 单元测试骨架生成
8. 敏感信息脱敏
9. 争议内容规范化
10. 生成全局 .gitignore
11. 项目定性 + 子项目 README + 总索引
12. 完善根目录主 README

## 八、红线禁止项与 Git 规范
### 1. 红线禁止行为
- 未完成备份擅自执行批量修改、删除、覆盖
- 擅自修改手写核心业务逻辑、算法实现
- 未确认执行高风险操作（项目删除、新增 Web 层、编码转换）
- 提交敏感密钥、低俗内容、争议案例到远程仓库
- 混淆三层架构职责，在非业务层编写核心逻辑

### 2. Git 提交规范
- 单工作流单独提交，语义化提交信息：`类型: 具体内容`
- 禁止单次提交混杂多类无关变更，保证版本历史清晰可追溯
