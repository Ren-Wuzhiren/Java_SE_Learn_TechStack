# 02-Train-Set-Map

**项目类型**：Java SE 专项练习  
**知识点**：Set 集合、Map 集合、TreeSet 排序、HashTable

## 学习目标
- 掌握 TreeSet 的自然排序与比较器排序
- 理解 Comparable 与 Comparator 的区别
- 掌握 HashMap 的增删改查
- 掌握 Map 的三种遍历方式（keySet/entrySet/values）
- 理解 HashTable 与 HashMap 的区别
- 理解 hashCode() 和 equals() 的关系

## 运行方式
```bash
# IntelliJ IDEA
打开模块 → 右键对应包下的 Demo*.java → Run

# 命令行 - TreeSet 示例
cd 02-Train-Set-Map/src
javac -encoding UTF-8 TreeSet/*.java
java TreeSet.TreeSetDemo1

# 命令行 - Map 示例
javac -encoding UTF-8 Map/*.java
java Map.MapDemo1
```

## 核心文件
### TreeSet 排序
- `TreeSet/TreeSetDemo1.java` - TreeSet 基础操作
- `TreeSet/TreeSetDemo2.java` - Comparable 自然排序
- `TreeSet/TreeSetDemo3.java` - Comparator 比较器排序

### Map 集合
- `Map/MapDemo1.java` - HashMap 基础操作
- `Map/MapDemo2.java` - Map 三种遍历方式
- `Map/MapDemo3.java` - Map 综合应用

### HashTable 与 hashCode
- `HashTable/` - HashTable 与 HashMap 对比
- `Hashcode/` - hashCode() 和 equals() 原理
