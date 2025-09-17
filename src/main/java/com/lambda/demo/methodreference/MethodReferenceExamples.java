package com.lambda.demo.methodreference;

import com.lambda.demo.annotations.LambdaExample;
import java.util.*;
import java.util.function.*;
import java.util.stream.Collectors;

/**
 * 方法引用的详细示例
 * 方法引用是Lambda表达式的简化形式，提供了更简洁的语法
 * 包括静态方法引用、实例方法引用、构造器引用等各种形式
 */
@LambdaExample(type = "MethodReference", description = "方法引用的完整应用示例")
public class MethodReferenceExamples {

    /**
     * 演示静态方法引用
     */
    public static void staticMethodReferenceExamples() {
        System.out.println("=== 静态方法引用示例 ===");
        
        // 1. Integer::parseInt - 字符串转整数
        List<String> numberStrings = Arrays.asList("1", "2", "3", "4", "5");
        
        // Lambda表达式写法
        List<Integer> numbersLambda = numberStrings.stream()
            .map(s -> Integer.parseInt(s))
            .collect(Collectors.toList());
        
        // 方法引用写法
        List<Integer> numbersMethodRef = numberStrings.stream()
            .map(Integer::parseInt)
            .collect(Collectors.toList());
        
        System.out.println("原字符串: " + numberStrings);
        System.out.println("Lambda转换: " + numbersLambda);
        System.out.println("方法引用转换: " + numbersMethodRef);
        
        // 2. Math::abs - 绝对值计算
        List<Integer> numbers = Arrays.asList(-5, -2, 0, 3, 8, -1);
        
        List<Integer> absoluteValues = numbers.stream()
            .map(Math::abs)
            .collect(Collectors.toList());
        
        System.out.println("原数字: " + numbers);
        System.out.println("绝对值: " + absoluteValues);
        
        // 3. Math::max 和 Math::min
        Optional<Integer> maxValue = numbers.stream()
            .reduce(Math::max);
        
        Optional<Integer> minValue = numbers.stream()
            .reduce(Math::min);
        
        System.out.println("最大值: " + maxValue.orElse(0));
        System.out.println("最小值: " + minValue.orElse(0));
        
        // 4. String::valueOf - 转字符串
        List<String> stringNumbers = numbers.stream()
            .map(String::valueOf)
            .collect(Collectors.toList());
        
        System.out.println("转字符串: " + stringNumbers);
        
        // 5. 自定义静态方法引用
        List<String> words = Arrays.asList("hello", "world", "java", "lambda");
        
        List<String> upperCaseWords = words.stream()
            .map(MethodReferenceExamples::toUpperCaseWithPrefix)
            .collect(Collectors.toList());
        
        System.out.println("原单词: " + words);
        System.out.println("处理后: " + upperCaseWords);
    }

    /**
     * 自定义静态方法用于演示
     */
    public static String toUpperCaseWithPrefix(String str) {
        return "[" + str.toUpperCase() + "]";
    }

    /**
     * 演示实例方法引用
     */
    public static void instanceMethodReferenceExamples() {
        System.out.println("\n=== 实例方法引用示例 ===");
        
        // 1. String实例方法引用
        List<String> words = Arrays.asList("apple", "banana", "cherry", "date");
        
        // String::length - 获取长度
        List<Integer> lengths = words.stream()
            .map(String::length)
            .collect(Collectors.toList());
        
        System.out.println("单词: " + words);
        System.out.println("长度: " + lengths);
        
        // String::toUpperCase - 转大写
        List<String> upperWords = words.stream()
            .map(String::toUpperCase)
            .collect(Collectors.toList());
        
        System.out.println("大写: " + upperWords);
        
        // String::charAt - 获取首字符
        List<Character> firstChars = words.stream()
            .map(word -> word.charAt(0)) // 这里不能用方法引用，因为需要参数
            .collect(Collectors.toList());
        
        System.out.println("首字符: " + firstChars);
        
        // 2. 特定对象的实例方法引用
        StringBuilder sb = new StringBuilder();
        Consumer<String> appender = sb::append; // 引用特定对象的方法
        
        words.forEach(appender);
        System.out.println("拼接结果: " + sb.toString());
        
        // 3. 自定义类的实例方法引用
        class StringProcessor {
            private String prefix;
            
            public StringProcessor(String prefix) {
                this.prefix = prefix;
            }
            
            public String addPrefix(String str) {
                return prefix + str;
            }
            
            public boolean startsWithPrefix(String str) {
                return str.startsWith(prefix);
            }
        }
        
        StringProcessor processor = new StringProcessor("pre_");
        
        List<String> prefixedWords = words.stream()
            .map(processor::addPrefix)
            .collect(Collectors.toList());
        
        System.out.println("添加前缀: " + prefixedWords);
        
        // 4. 类型的任意对象的实例方法引用
        List<String> sentences = Arrays.asList("Hello World", "Java Lambda", "Method Reference");
        
        // String::toLowerCase 作用于流中的每个对象
        List<String> lowerSentences = sentences.stream()
            .map(String::toLowerCase)
            .collect(Collectors.toList());
        
        System.out.println("原句子: " + sentences);
        System.out.println("小写句子: " + lowerSentences);
        
        // Comparator.comparing with method reference
        List<String> sortedByLength = words.stream()
            .sorted(Comparator.comparing(String::length))
            .collect(Collectors.toList());
        
        System.out.println("按长度排序: " + sortedByLength);
    }

    /**
     * 演示构造器引用
     */
    public static void constructorReferenceExamples() {
        System.out.println("\n=== 构造器引用示例 ===");
        
        // 1. 简单构造器引用
        List<String> names = Arrays.asList("张三", "李四", "王五", "赵六");
        
        // 使用ArrayList构造器引用创建新列表
        Supplier<List<String>> listSupplier = ArrayList::new;
        List<String> newList = listSupplier.get();
        newList.addAll(names);
        System.out.println("构造器创建列表: " + newList);
        
        // 2. 带参数的构造器引用
        class Person {
            private String name;
            private int age;
            
            public Person(String name) {
                this.name = name;
                this.age = 0;
            }
            
            public Person(String name, int age) {
                this.name = name;
                this.age = age;
            }
            
            public String getName() { return name; }
            public int getAge() { return age; }
            
            @Override
            public String toString() {
                return String.format("Person{name='%s', age=%d}", name, age);
            }
        }
        
        // Function<String, Person> - 单参数构造器引用
        Function<String, Person> personCreator = Person::new;
        List<Person> persons = names.stream()
            .map(personCreator)
            .collect(Collectors.toList());
        
        System.out.println("创建Person对象:");
        persons.forEach(System.out::println);
        
        // BiFunction<String, Integer, Person> - 双参数构造器引用
        BiFunction<String, Integer, Person> personWithAgeCreator = Person::new;
        Map<String, Integer> nameAgeMap = Map.of("张三", 25, "李四", 30, "王五", 28);
        
        List<Person> personsWithAge = nameAgeMap.entrySet().stream()
            .map(entry -> personWithAgeCreator.apply(entry.getKey(), entry.getValue()))
            .collect(Collectors.toList());
        
        System.out.println("创建带年龄的Person对象:");
        personsWithAge.forEach(System.out::println);
        
        // 3. 数组构造器引用
        IntFunction<String[]> arrayCreator = String[]::new;
        String[] nameArray = names.stream().toArray(arrayCreator);
        
        System.out.println("数组构造器创建: " + Arrays.toString(nameArray));
        
        // 更简洁的写法
        String[] nameArray2 = names.stream().toArray(String[]::new);
        System.out.println("简洁数组创建: " + Arrays.toString(nameArray2));
        
        // 4. 泛型构造器引用
        class Container<T> {
            private T value;
            
            public Container(T value) {
                this.value = value;
            }
            
            public T getValue() { return value; }
            
            @Override
            public String toString() {
                return "Container{value=" + value + "}";
            }
        }
        
        Function<String, Container<String>> containerCreator = Container::new;
        List<Container<String>> containers = names.stream()
            .map(containerCreator)
            .collect(Collectors.toList());
        
        System.out.println("泛型容器:");
        containers.forEach(System.out::println);
    }

    /**
     * 演示数组方法引用
     */
    public static void arrayMethodReferenceExamples() {
        System.out.println("\n=== 数组方法引用示例 ===");
        
        List<String> fruits = Arrays.asList("apple", "banana", "cherry", "date", "elderberry");
        
        // 1. 转换为数组
        String[] fruitArray = fruits.stream()
            .toArray(String[]::new);
        
        System.out.println("水果数组: " + Arrays.toString(fruitArray));
        
        // 2. 不同类型的数组创建
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        
        Integer[] numberArray = numbers.stream()
            .toArray(Integer[]::new);
        
        System.out.println("数字数组: " + Arrays.toString(numberArray));
        
        // 3. 二维数组的方法引用
        IntFunction<int[][]> matrix2DCreator = int[][]::new;
        int[][] matrix = matrix2DCreator.apply(3);
        
        for (int i = 0; i < matrix.length; i++) {
            matrix[i] = new int[3];
            Arrays.fill(matrix[i], i + 1);
        }
        
        System.out.println("二维数组:");
        for (int[] row : matrix) {
            System.out.println(Arrays.toString(row));
        }
    }

    /**
     * 演示方法引用与Lambda表达式的对比
     */
    public static void methodReferenceVsLambdaExamples() {
        System.out.println("\n=== 方法引用 vs Lambda表达式对比 ===");
        
        List<String> words = Arrays.asList("hello", "world", "java", "lambda", "reference");
        
        System.out.println("原单词列表: " + words);
        
        // 1. 转大写 - 方法引用 vs Lambda
        List<String> upperLambda = words.stream()
            .map(s -> s.toUpperCase())
            .collect(Collectors.toList());
        
        List<String> upperMethodRef = words.stream()
            .map(String::toUpperCase)
            .collect(Collectors.toList());
        
        System.out.println("Lambda转大写: " + upperLambda);
        System.out.println("方法引用转大写: " + upperMethodRef);
        
        // 2. 获取长度
        List<Integer> lengthsLambda = words.stream()
            .map(s -> s.length())
            .collect(Collectors.toList());
        
        List<Integer> lengthsMethodRef = words.stream()
            .map(String::length)
            .collect(Collectors.toList());
        
        System.out.println("Lambda获取长度: " + lengthsLambda);
        System.out.println("方法引用获取长度: " + lengthsMethodRef);
        
        // 3. 打印 - 方法引用 vs Lambda
        System.out.println("Lambda打印:");
        words.forEach(word -> System.out.println("  " + word));
        
        System.out.println("方法引用打印:");
        words.forEach(System.out::println);
        
        // 4. 何时不能使用方法引用
        System.out.println("不能使用方法引用的情况:");
        
        // 需要额外参数或逻辑
        List<String> prefixed = words.stream()
            .map(word -> "prefix_" + word) // 不能用方法引用
            .collect(Collectors.toList());
        System.out.println("添加前缀: " + prefixed);
        
        // 需要多个操作
        List<String> processed = words.stream()
            .map(word -> word.toUpperCase().substring(0, Math.min(3, word.length()))) // 不能用方法引用
            .collect(Collectors.toList());
        System.out.println("复杂处理: " + processed);
        
        // 条件逻辑
        List<String> conditional = words.stream()
            .map(word -> word.length() > 4 ? word.toUpperCase() : word.toLowerCase()) // 不能用方法引用
            .collect(Collectors.toList());
        System.out.println("条件处理: " + conditional);
    }

    /**
     * 演示方法引用的实际应用场景
     */
    public static void practicalMethodReferenceExamples() {
        System.out.println("\n=== 方法引用实际应用示例 ===");
        
        // 1. 数据转换管道
        class DataProcessor {
            public static String sanitize(String data) {
                return data.trim().replaceAll("[^a-zA-Z0-9\\s]", "");
            }
            
            public static String normalize(String data) {
                return data.toLowerCase();
            }
            
            public static String validate(String data) {
                if (data.length() < 3) {
                    throw new IllegalArgumentException("数据太短: " + data);
                }
                return data;
            }
        }
        
        List<String> rawData = Arrays.asList(" Hello! ", " WORLD@ ", "Java#Lambda ", "   a  ");
        
        System.out.println("原始数据: " + rawData);
        
        try {
            List<String> processedData = rawData.stream()
                .map(DataProcessor::sanitize)
                .map(DataProcessor::normalize)
                .map(DataProcessor::validate)
                .collect(Collectors.toList());
            
            System.out.println("处理后数据: " + processedData);
        } catch (Exception e) {
            System.out.println("数据处理错误: " + e.getMessage());
        }
        
        // 2. 对象属性提取
        class Employee {
            private String name;
            private String department;
            private double salary;
            
            public Employee(String name, String department, double salary) {
                this.name = name; this.department = department; this.salary = salary;
            }
            
            public String getName() { return name; }
            public String getDepartment() { return department; }
            public double getSalary() { return salary; }
            
            @Override
            public String toString() {
                return String.format("Employee{name='%s', dept='%s', salary=%.0f}", 
                    name, department, salary);
            }
        }
        
        List<Employee> employees = Arrays.asList(
            new Employee("张三", "开发部", 8000),
            new Employee("李四", "测试部", 7000),
            new Employee("王五", "开发部", 9000),
            new Employee("赵六", "产品部", 7500)
        );
        
        // 提取姓名
        List<String> names = employees.stream()
            .map(Employee::getName)
            .collect(Collectors.toList());
        System.out.println("员工姓名: " + names);
        
        // 按部门分组
        Map<String, List<Employee>> byDepartment = employees.stream()
            .collect(Collectors.groupingBy(Employee::getDepartment));
        System.out.println("按部门分组: " + byDepartment);
        
        // 按薪资排序
        List<Employee> sortedBySalary = employees.stream()
            .sorted(Comparator.comparing(Employee::getSalary).reversed())
            .collect(Collectors.toList());
        System.out.println("按薪资排序:");
        sortedBySalary.forEach(System.out::println);
        
        // 3. 函数组合
        Function<String, String> pipeline = Function.<String>identity()
            .andThen(String::trim)
            .andThen(String::toLowerCase)
            .andThen(str -> str.replaceAll("\\s+", "_"));
        
        List<String> testStrings = Arrays.asList("  Hello World  ", " Java Lambda ", "  Method Reference  ");
        
        List<String> transformedStrings = testStrings.stream()
            .map(pipeline)
            .collect(Collectors.toList());
        
        System.out.println("原字符串: " + testStrings);
        System.out.println("转换后: " + transformedStrings);
        
        // 4. 事件处理
        class EventProcessor {
            public void processEvent(String event) {
                System.out.println("处理事件: " + event);
            }
            
            public void logEvent(String event) {
                System.out.println("记录事件: " + event);
            }
            
            public void notifyEvent(String event) {
                System.out.println("通知事件: " + event);
            }
        }
        
        EventProcessor processor = new EventProcessor();
        List<String> events = Arrays.asList("用户登录", "数据更新", "系统告警");
        
        // 使用方法引用处理事件
        Consumer<String> eventHandler = processor::processEvent;
        Consumer<String> eventLogger = processor::logEvent;
        Consumer<String> eventNotifier = processor::notifyEvent;
        
        // 组合处理器
        Consumer<String> combinedHandler = eventHandler
            .andThen(eventLogger)
            .andThen(eventNotifier);
        
        System.out.println("事件处理链:");
        events.forEach(combinedHandler);
    }

    /**
     * 主方法 - 运行所有方法引用示例
     */
    public static void runAllExamples() {
        System.out.println("方法引用完整示例\n");
        
        staticMethodReferenceExamples();
        instanceMethodReferenceExamples();
        constructorReferenceExamples();
        arrayMethodReferenceExamples();
        methodReferenceVsLambdaExamples();
        practicalMethodReferenceExamples();
        
        System.out.println("\n=== 方法引用示例演示完成 ===");
    }
}