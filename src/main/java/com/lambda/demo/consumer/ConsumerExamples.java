package com.lambda.demo.consumer;

import com.lambda.demo.annotations.LambdaExample;
import java.util.*;
import java.util.function.*;

/**
 * Consumer系列函数式接口详细示例
 * Consumer: 接受一个参数，无返回值 - 消费型接口
 * BiConsumer: 接受两个参数，无返回值
 * 适用场景：打印、日志记录、数据修改等副作用操作
 */
@LambdaExample(type = "Consumer", description = "消费型函数式接口的各种用法示例")
public class ConsumerExamples {

    /**
     * 演示基础Consumer接口的使用
     * Consumer<T> - 接受一个参数T，无返回值
     */
    public static void basicConsumerExamples() {
        System.out.println("=== 基础Consumer示例 ===");
        
        // 1. 简单的打印Consumer
        Consumer<String> printConsumer = str -> System.out.println("输出: " + str);
        printConsumer.accept("Hello Lambda!");
        
        // 2. 使用方法引用的Consumer
        Consumer<String> methodRefConsumer = System.out::println;
        methodRefConsumer.accept("使用方法引用的Consumer");
        
        // 3. 复杂逻辑的Consumer
        Consumer<Integer> mathConsumer = num -> {
            System.out.println("数字: " + num);
            System.out.println("平方: " + (num * num));
            System.out.println("立方: " + (num * num * num));
        };
        mathConsumer.accept(5);
        
        // 4. 对象操作的Consumer
        List<String> names = new ArrayList<>(Arrays.asList("张三", "李四", "王五"));
        Consumer<List<String>> listConsumer = list -> {
            list.add("赵六");
            System.out.println("修改后的列表: " + list);
        };
        listConsumer.accept(names);
    }

    /**
     * 演示Consumer的链式操作 - andThen方法
     * andThen允许将多个Consumer串联执行
     */
    public static void consumerChainingExamples() {
        System.out.println("\n=== Consumer链式操作示例 ===");
        
        // 定义多个Consumer
        Consumer<String> upperCase = str -> System.out.println("大写: " + str.toUpperCase());
        Consumer<String> lowerCase = str -> System.out.println("小写: " + str.toLowerCase());
        Consumer<String> length = str -> System.out.println("长度: " + str.length());
        
        // 使用andThen串联Consumer
        String text = "Hello World";
        upperCase.andThen(lowerCase).andThen(length).accept(text);
        
        // 更复杂的链式操作示例
        Consumer<Integer> printNumber = num -> System.out.print(num + " ");
        Consumer<Integer> printSquare = num -> System.out.print("(平方:" + (num * num) + ") ");
        Consumer<Integer> printNewLine = num -> System.out.println();
        
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        numbers.forEach(printNumber.andThen(printSquare).andThen(printNewLine));
    }

    /**
     * 演示BiConsumer接口的使用
     * BiConsumer<T, U> - 接受两个参数T和U，无返回值
     */
    public static void biConsumerExamples() {
        System.out.println("\n=== BiConsumer示例 ===");
        
        // 1. 基础BiConsumer - 两个字符串操作
        BiConsumer<String, String> stringCombiner = (str1, str2) -> 
            System.out.println("组合结果: " + str1 + " + " + str2 + " = " + str1 + str2);
        stringCombiner.accept("Hello", "World");
        
        // 2. 数学运算BiConsumer
        BiConsumer<Integer, Integer> mathOperations = (a, b) -> {
            System.out.println("数字a: " + a + ", 数字b: " + b);
            System.out.println("加法: " + (a + b));
            System.out.println("减法: " + (a - b));
            System.out.println("乘法: " + (a * b));
            if (b != 0) {
                System.out.println("除法: " + (a / b));
            }
        };
        mathOperations.accept(10, 3);
        
        // 3. Map操作的BiConsumer
        Map<String, Integer> scores = new HashMap<>();
        scores.put("语文", 85);
        scores.put("数学", 92);
        scores.put("英语", 78);
        
        BiConsumer<String, Integer> scoreProcessor = (subject, score) -> {
            String grade = score >= 90 ? "优秀" : score >= 80 ? "良好" : score >= 60 ? "及格" : "不及格";
            System.out.println(subject + ": " + score + "分 (" + grade + ")");
        };
        
        scores.forEach(scoreProcessor);
    }

    /**
     * 演示Consumer的实际应用场景
     */
    public static void practicalConsumerExamples() {
        System.out.println("\n=== Consumer实际应用示例 ===");
        
        // 1. 数据验证和处理
        List<String> emails = Arrays.asList(
            "user@example.com", 
            "invalid-email", 
            "admin@company.org", 
            ""
        );
        
        Consumer<String> emailValidator = email -> {
            if (email == null || email.isEmpty()) {
                System.out.println("错误: 邮箱地址不能为空");
            } else if (!email.contains("@")) {
                System.out.println("错误: 无效的邮箱地址 - " + email);
            } else {
                System.out.println("有效邮箱: " + email);
            }
        };
        
        emails.forEach(emailValidator);
        
        // 2. 日志记录Consumer
        Consumer<String> logger = message -> 
            System.out.println("[" + new Date() + "] LOG: " + message);
        
        logger.accept("系统启动");
        logger.accept("用户登录");
        logger.accept("数据备份完成");
        
        // 3. 数据统计Consumer
        List<Double> sales = Arrays.asList(1200.5, 890.0, 1500.75, 2100.0, 750.25);
        
        Consumer<List<Double>> salesAnalyzer = salesList -> {
            double total = salesList.stream().mapToDouble(Double::doubleValue).sum();
            double average = total / salesList.size();
            double max = salesList.stream().mapToDouble(Double::doubleValue).max().orElse(0);
            double min = salesList.stream().mapToDouble(Double::doubleValue).min().orElse(0);
            
            System.out.println("销售数据分析:");
            System.out.println("总销售额: " + total);
            System.out.println("平均销售额: " + String.format("%.2f", average));
            System.out.println("最高销售额: " + max);
            System.out.println("最低销售额: " + min);
        };
        
        salesAnalyzer.accept(sales);
    }

    /**
     * 演示自定义Consumer的创建和使用
     */
    public static void customConsumerExamples() {
        System.out.println("\n=== 自定义Consumer示例 ===");
        
        // 1. 创建一个学生信息处理的Consumer
        class Student {
            private String name;
            private int age;
            private double score;
            
            public Student(String name, int age, double score) {
                this.name = name; this.age = age; this.score = score;
            }
            
            // getters
            public String getName() { return name; }
            public int getAge() { return age; }
            public double getScore() { return score; }
            
            @Override
            public String toString() {
                return String.format("Student{name='%s', age=%d, score=%.1f}", name, age, score);
            }
        }
        
        List<Student> students = Arrays.asList(
            new Student("张三", 20, 85.5),
            new Student("李四", 19, 92.0),
            new Student("王五", 21, 78.5)
        );
        
        // 学生信息打印Consumer
        Consumer<Student> studentPrinter = student -> 
            System.out.println("学生信息: " + student);
        
        // 成绩等级评定Consumer
        Consumer<Student> gradeEvaluator = student -> {
            String grade = student.getScore() >= 90 ? "A" :
                          student.getScore() >= 80 ? "B" :
                          student.getScore() >= 70 ? "C" : "D";
            System.out.println(student.getName() + " 的成绩等级: " + grade);
        };
        
        // 年龄分组Consumer
        Consumer<Student> ageGrouper = student -> {
            String group = student.getAge() < 20 ? "年轻组" : "成熟组";
            System.out.println(student.getName() + " 属于: " + group);
        };
        
        // 综合处理：链式使用多个Consumer
        Consumer<Student> comprehensiveProcessor = studentPrinter
            .andThen(gradeEvaluator)
            .andThen(ageGrouper)
            .andThen(s -> System.out.println("---"));
        
        students.forEach(comprehensiveProcessor);
    }

    /**
     * 演示Consumer与Stream API的结合使用
     */
    public static void consumerWithStreamExamples() {
        System.out.println("\n=== Consumer与Stream结合示例 ===");
        
        List<String> cities = Arrays.asList("北京", "上海", "广州", "深圳", "杭州", "成都");
        
        // 1. 使用forEach with Consumer
        System.out.println("所有城市:");
        cities.stream().forEach(city -> System.out.println("- " + city));
        
        // 2. 条件过滤后的Consumer处理
        System.out.println("\n包含'州'字的城市:");
        cities.stream()
            .filter(city -> city.contains("州"))
            .forEach(city -> System.out.println("特殊城市: " + city));
        
        // 3. 复杂的数据处理流程
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        
        System.out.println("\n偶数处理:");
        numbers.stream()
            .filter(n -> n % 2 == 0)
            .map(n -> n * n)
            .forEach(square -> {
                System.out.println("偶数的平方: " + square);
                if (square > 20) {
                    System.out.println("  -> 这是一个大的平方数!");
                }
            });
    }

    /**
     * 主方法 - 运行所有Consumer示例
     */
    public static void runAllExamples() {
        System.out.println("Consumer函数式接口完整示例\n");
        
        basicConsumerExamples();
        consumerChainingExamples();
        biConsumerExamples();
        practicalConsumerExamples();
        customConsumerExamples();
        consumerWithStreamExamples();
        
        System.out.println("\n=== Consumer示例演示完成 ===");
    }
}