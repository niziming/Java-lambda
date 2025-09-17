# Java Lambda和函数式编程完整示例

这是一个comprehensive的Java Lambda表达式和函数式编程示例项目，按功能类型进行组织，包含详细的中文注释。

## 项目特性

- **完整的Lambda表达式语法示例**
- **所有Java函数式接口的使用方法**
- **按功能类型组织的包结构**
- **详细的中文注释和说明**
- **可运行的示例代码**
- **交互式命令行运行器**

## 包结构说明

### 核心功能包
- `com.lambda.demo.annotations` - 自定义注解
- `com.lambda.demo.consumer` - Consumer系列函数式接口示例
- `com.lambda.demo.supplier` - Supplier系列函数式接口示例
- `com.lambda.demo.function` - Function系列函数式接口示例
- `com.lambda.demo.predicate` - Predicate系列函数式接口示例
- `com.lambda.demo.stream` - Stream API Lambda示例
- `com.lambda.demo.optional` - Optional Lambda示例
- `com.lambda.demo.concurrent` - 并发编程Lambda示例
- `com.lambda.demo.methodreference` - 方法引用示例
- `com.lambda.demo.advanced` - Lambda表达式高级用法

## 技术要求

- Java 21或更高版本
- Maven 3.8+

## 运行方式

### 方式一：使用批处理脚本（推荐）
```bash
# Windows系统
run.bat
```

### 方式二：命令行编译和运行
```bash
# 编译项目
javac -cp src\main\java -d target\classes --enable-preview --release 21 src\main\java\com\lambda\demo\**\*.java

# 运行所有示例
java -cp target\classes --enable-preview com.lambda.demo.LambdaDemoRunner

# 运行特定模块
java -cp target\classes --enable-preview com.lambda.demo.LambdaDemoRunner consumer function

# 查看帮助
java -cp target\classes --enable-preview com.lambda.demo.LambdaDemoRunner help
```

### 方式三：使用Maven（需要安装Maven）
```bash
# 编译项目
mvn clean compile

# 运行所有示例
mvn exec:java

# 运行特定模块
mvn exec:java -Dexec.args="consumer function"

# 查看帮助
mvn exec:java -Dexec.args="help"
```

## 项目特色

1. **系统性覆盖** - 包含Java中所有主要的函数式编程概念
2. **实用性强** - 每个示例都是可运行的实际代码
3. **中文注释** - 详细的中文注释帮助理解
4. **类型分组** - 按功能类型清晰组织
5. **最佳实践** - 展示函数式编程的最佳实践

## 学习路径建议

1. 从基础的函数式接口开始（Consumer, Supplier, Function, Predicate）
2. 学习Stream API的Lambda应用
3. 掌握方法引用的各种形式
4. 探索Optional的函数式用法
5. 了解并发编程中的Lambda应用
6. 学习高级Lambda表达式技巧

每个包都包含丰富的示例和详细说明，适合不同水平的Java开发者学习参考。