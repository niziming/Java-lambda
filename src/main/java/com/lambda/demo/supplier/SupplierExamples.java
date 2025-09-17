package com.lambda.demo.supplier;

import com.lambda.demo.annotations.LambdaExample;
import java.util.*;
import java.util.function.*;
import java.util.stream.Stream;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Supplier系列函数式接口详细示例
 * Supplier: 无参数，返回一个结果 - 供给型接口
 * BooleanSupplier, IntSupplier, LongSupplier, DoubleSupplier: 特定类型的Supplier
 * 适用场景：延迟计算、工厂方法、默认值提供、随机数生成等
 */
@LambdaExample(type = "Supplier", description = "供给型函数式接口的各种用法示例")
public class SupplierExamples {

    /**
     * 演示基础Supplier接口的使用
     * Supplier<T> - 无参数，返回类型T的结果
     */
    public static void basicSupplierExamples() {
        System.out.println("=== 基础Supplier示例 ===");
        
        // 1. 简单的字符串Supplier
        Supplier<String> stringSupplier = () -> "Hello Supplier!";
        System.out.println("字符串供给: " + stringSupplier.get());
        
        // 2. 当前时间Supplier
        Supplier<String> timeSupplier = () -> 
            LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        System.out.println("当前时间: " + timeSupplier.get());
        
        // 3. 随机数Supplier
        Supplier<Integer> randomSupplier = () -> new Random().nextInt(100);
        System.out.println("随机数: " + randomSupplier.get());
        System.out.println("另一个随机数: " + randomSupplier.get());
        
        // 4. 复杂对象的Supplier
        Supplier<List<String>> listSupplier = () -> {
            List<String> fruits = new ArrayList<>();
            fruits.add("苹果");
            fruits.add("香蕉");
            fruits.add("橙子");
            return fruits;
        };
        System.out.println("水果列表: " + listSupplier.get());
        
        // 5. 方法引用形式的Supplier
        Supplier<Double> mathSupplier = Math::random;
        System.out.println("随机小数: " + mathSupplier.get());
    }

    /**
     * 演示原始类型特化的Supplier接口
     * 避免装箱拆箱，提高性能
     */
    public static void primitiveSupplierExamples() {
        System.out.println("\n=== 原始类型Supplier示例 ===");
        
        // 1. BooleanSupplier - 返回boolean值
        BooleanSupplier coinFlip = () -> Math.random() > 0.5;
        System.out.println("抛硬币结果: " + (coinFlip.getAsBoolean() ? "正面" : "反面"));
        
        // 2. IntSupplier - 返回int值
        IntSupplier diceRoll = () -> new Random().nextInt(6) + 1;
        System.out.println("掷骰子: " + diceRoll.getAsInt());
        
        // 3. LongSupplier - 返回long值
        LongSupplier timestampSupplier = System::currentTimeMillis;
        System.out.println("当前时间戳: " + timestampSupplier.getAsLong());
        
        // 4. DoubleSupplier - 返回double值
        DoubleSupplier temperatureSupplier = () -> 20.0 + (Math.random() * 15); // 20-35度随机温度
        System.out.println("模拟温度: " + String.format("%.1f°C", temperatureSupplier.getAsDouble()));
        
        // 5. 性能对比示例
        System.out.println("\n性能对比:");
        
        // 使用Supplier<Integer> (会有装箱)
        Supplier<Integer> boxedSupplier = () -> new Random().nextInt(1000);
        
        // 使用IntSupplier (无装箱)
        IntSupplier primitiveSupplier = () -> new Random().nextInt(1000);
        
        System.out.println("装箱版本: " + boxedSupplier.get());
        System.out.println("原始类型版本: " + primitiveSupplier.getAsInt());
    }

    /**
     * 演示Supplier的延迟计算特性
     * 只有在调用get()方法时才会执行计算
     */
    public static void lazyEvaluationExamples() {
        System.out.println("\n=== 延迟计算示例 ===");
        
        // 1. 昂贵操作的延迟执行
        System.out.println("创建延迟计算的Supplier...");
        Supplier<Integer> expensiveCalculation = () -> {
            System.out.println("正在执行昂贵的计算...");
            try {
                Thread.sleep(1000); // 模拟耗时操作
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return 42;
        };
        
        System.out.println("Supplier已创建，但计算尚未执行");
        System.out.println("现在调用get()方法:");
        int result = expensiveCalculation.get();
        System.out.println("计算结果: " + result);
        
        // 2. 条件性执行
        boolean needExpensiveComputation = false;
        Supplier<String> conditionalSupplier = () -> {
            System.out.println("执行条件性计算");
            return "条件性计算的结果";
        };
        
        if (needExpensiveComputation) {
            System.out.println(conditionalSupplier.get());
        } else {
            System.out.println("跳过了昂贵的计算");
        }
        
        // 3. 缓存机制示例
        class CachedSupplier<T> implements Supplier<T> {
            private final Supplier<T> supplier;
            private T cached;
            private boolean computed = false;
            
            public CachedSupplier(Supplier<T> supplier) {
                this.supplier = supplier;
            }
            
            @Override
            public T get() {
                if (!computed) {
                    System.out.println("首次计算并缓存结果");
                    cached = supplier.get();
                    computed = true;
                } else {
                    System.out.println("返回缓存的结果");
                }
                return cached;
            }
        }
        
        CachedSupplier<String> cachedSupplier = new CachedSupplier<>(() -> {
            System.out.println("执行实际计算");
            return "缓存的计算结果";
        });
        
        System.out.println("\n缓存示例:");
        System.out.println("第一次调用: " + cachedSupplier.get());
        System.out.println("第二次调用: " + cachedSupplier.get());
    }

    /**
     * 演示Supplier在工厂模式中的应用
     */
    public static void factoryPatternExamples() {
        System.out.println("\n=== 工厂模式示例 ===");
        
        // 1. 简单工厂示例
        Map<String, Supplier<List<String>>> listFactories = new HashMap<>();
        listFactories.put("水果", () -> Arrays.asList("苹果", "香蕉", "橙子"));
        listFactories.put("颜色", () -> Arrays.asList("红色", "绿色", "蓝色"));
        listFactories.put("动物", () -> Arrays.asList("猫", "狗", "鸟"));
        
        // 使用工厂创建对象
        for (String category : listFactories.keySet()) {
            List<String> items = listFactories.get(category).get();
            System.out.println(category + "列表: " + items);
        }
        
        // 2. 复杂对象工厂
        class Person {
            private String name;
            private int age;
            private String occupation;
            
            public Person(String name, int age, String occupation) {
                this.name = name;
                this.age = age;
                this.occupation = occupation;
            }
            
            @Override
            public String toString() {
                return String.format("Person{name='%s', age=%d, occupation='%s'}", 
                    name, age, occupation);
            }
        }
        
        // 不同类型人员的工厂
        Map<String, Supplier<Person>> personFactories = new HashMap<>();
        personFactories.put("学生", () -> new Person("张三", 20, "学生"));
        personFactories.put("教师", () -> new Person("李老师", 35, "教师"));
        personFactories.put("工程师", () -> new Person("王工", 28, "软件工程师"));
        
        System.out.println("\n人员工厂示例:");
        personFactories.forEach((type, factory) -> {
            Person person = factory.get();
            System.out.println(type + ": " + person);
        });
        
        // 3. 随机对象工厂
        List<String> names = Arrays.asList("小明", "小红", "小李", "小王", "小张");
        List<String> jobs = Arrays.asList("程序员", "设计师", "产品经理", "测试员", "运维");
        
        Supplier<Person> randomPersonFactory = () -> {
            Random random = new Random();
            String name = names.get(random.nextInt(names.size()));
            int age = 20 + random.nextInt(40); // 20-60岁
            String job = jobs.get(random.nextInt(jobs.size()));
            return new Person(name, age, job);
        };
        
        System.out.println("\n随机人员生成:");
        for (int i = 0; i < 3; i++) {
            System.out.println("随机人员 " + (i + 1) + ": " + randomPersonFactory.get());
        }
    }

    /**
     * 演示Supplier与Stream API的结合使用
     */
    public static void supplierWithStreamExamples() {
        System.out.println("\n=== Supplier与Stream结合示例 ===");
        
        // 1. Stream.generate() 使用Supplier生成无限流
        System.out.println("生成随机数流:");
        Stream.generate(() -> new Random().nextInt(10))
            .limit(10)
            .forEach(num -> System.out.print(num + " "));
        System.out.println();
        
        // 2. 生成序列号流
        class SequenceGenerator implements Supplier<String> {
            private int counter = 1;
            
            @Override
            public String get() {
                return "SEQ-" + String.format("%04d", counter++);
            }
        }
        
        System.out.println("\n生成序列号:");
        Stream.generate(new SequenceGenerator())
            .limit(5)
            .forEach(System.out::println);
        
        // 3. 生成日期序列
        Supplier<LocalDateTime> dateSupplier = () -> LocalDateTime.now().plusDays(new Random().nextInt(30));
        
        System.out.println("\n随机未来日期:");
        Stream.generate(dateSupplier)
            .limit(3)
            .map(date -> date.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")))
            .forEach(date -> System.out.println("日期: " + date));
        
        // 4. 无限的斐波那契数列
        class FibonacciSupplier implements Supplier<Long> {
            private long prev = 0;
            private long curr = 1;
            
            @Override
            public Long get() {
                long next = prev + curr;
                prev = curr;
                curr = next;
                return prev;
            }
        }
        
        System.out.println("\n斐波那契数列:");
        Stream.generate(new FibonacciSupplier())
            .limit(10)
            .forEach(num -> System.out.print(num + " "));
        System.out.println();
    }

    /**
     * 演示Supplier的实际应用场景
     */
    public static void practicalSupplierExamples() {
        System.out.println("\n=== Supplier实际应用示例 ===");
        
        // 1. 配置提供者
        Map<String, Supplier<String>> configSuppliers = new HashMap<>();
        configSuppliers.put("database.url", () -> "jdbc:mysql://localhost:3306/testdb");
        configSuppliers.put("server.port", () -> "8080");
        configSuppliers.put("app.version", () -> "1.0.0");
        configSuppliers.put("current.user", () -> System.getProperty("user.name"));
        
        System.out.println("应用配置:");
        configSuppliers.forEach((key, supplier) -> {
            System.out.println(key + " = " + supplier.get());
        });
        
        // 2. 默认值提供者
        class DefaultValueProvider {
            public static <T> T getValueOrDefault(T value, Supplier<T> defaultSupplier) {
                return value != null ? value : defaultSupplier.get();
            }
        }
        
        String userInput = null; // 模拟用户未输入
        String result = DefaultValueProvider.getValueOrDefault(
            userInput, 
            () -> "默认值"
        );
        System.out.println("\n默认值示例: " + result);
        
        // 3. 重试机制
        class RetrySupplier<T> implements Supplier<T> {
            private final Supplier<T> supplier;
            private final int maxRetries;
            private final String description;
            
            public RetrySupplier(Supplier<T> supplier, int maxRetries, String description) {
                this.supplier = supplier;
                this.maxRetries = maxRetries;
                this.description = description;
            }
            
            @Override
            public T get() {
                Exception lastException = null;
                for (int i = 0; i <= maxRetries; i++) {
                    try {
                        if (i > 0) {
                            System.out.println("重试 " + description + " (第" + i + "次)");
                        }
                        return supplier.get();
                    } catch (Exception e) {
                        lastException = e;
                        if (i < maxRetries) {
                            try {
                                Thread.sleep(100); // 短暂等待
                            } catch (InterruptedException ie) {
                                Thread.currentThread().interrupt();
                                break;
                            }
                        }
                    }
                }
                throw new RuntimeException("重试失败: " + description, lastException);
            }
        }
        
        // 模拟可能失败的操作
        Random random = new Random();
        Supplier<String> unreliableOperation = () -> {
            if (random.nextDouble() < 0.7) { // 70%概率失败
                throw new RuntimeException("操作失败");
            }
            return "操作成功";
        };
        
        RetrySupplier<String> retrySupplier = new RetrySupplier<>(
            unreliableOperation, 
            3, 
            "网络请求"
        );
        
        try {
            String result2 = retrySupplier.get();
            System.out.println("\n重试机制示例: " + result2);
        } catch (RuntimeException e) {
            System.out.println("\n重试机制示例: 最终失败 - " + e.getMessage());
        }
    }

    /**
     * 演示Supplier的组合和转换
     */
    public static void supplierCompositionExamples() {
        System.out.println("\n=== Supplier组合和转换示例 ===");
        
        // 1. Supplier转换
        Supplier<Integer> numberSupplier = () -> 42;
        Supplier<String> stringSupplier = () -> "数字: " + numberSupplier.get();
        System.out.println("转换结果: " + stringSupplier.get());
        
        // 2. 组合多个Supplier
        Supplier<String> firstNameSupplier = () -> "张";
        Supplier<String> lastNameSupplier = () -> "三";
        Supplier<String> fullNameSupplier = () -> firstNameSupplier.get() + lastNameSupplier.get();
        System.out.println("组合姓名: " + fullNameSupplier.get());
        
        // 3. 条件性Supplier
        class ConditionalSupplier<T> implements Supplier<T> {
            private final BooleanSupplier condition;
            private final Supplier<T> trueSupplier;
            private final Supplier<T> falseSupplier;
            
            public ConditionalSupplier(BooleanSupplier condition, 
                                     Supplier<T> trueSupplier, 
                                     Supplier<T> falseSupplier) {
                this.condition = condition;
                this.trueSupplier = trueSupplier;
                this.falseSupplier = falseSupplier;
            }
            
            @Override
            public T get() {
                return condition.getAsBoolean() ? trueSupplier.get() : falseSupplier.get();
            }
        }
        
        ConditionalSupplier<String> weatherSupplier = new ConditionalSupplier<>(
            () -> Math.random() > 0.5,
            () -> "晴天",
            () -> "雨天"
        );
        
        System.out.println("今天天气: " + weatherSupplier.get());
        
        // 4. 链式Supplier
        Supplier<Integer> base = () -> 10;
        Supplier<Integer> doubled = () -> base.get() * 2;
        Supplier<Integer> squared = () -> {
            int value = doubled.get();
            return value * value;
        };
        
        System.out.println("链式计算: " + base.get() + " -> " + 
                          doubled.get() + " -> " + squared.get());
    }

    /**
     * 主方法 - 运行所有Supplier示例
     */
    public static void runAllExamples() {
        System.out.println("Supplier函数式接口完整示例\n");
        
        basicSupplierExamples();
        primitiveSupplierExamples();
        lazyEvaluationExamples();
        factoryPatternExamples();
        supplierWithStreamExamples();
        practicalSupplierExamples();
        supplierCompositionExamples();
        
        System.out.println("\n=== Supplier示例演示完成 ===");
    }
}