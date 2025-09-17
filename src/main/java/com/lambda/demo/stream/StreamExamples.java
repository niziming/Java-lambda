package com.lambda.demo.stream;

import com.lambda.demo.annotations.LambdaExample;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Stream API与Lambda表达式结合使用的详细示例
 * 涵盖Stream的创建、中间操作、终端操作等各个方面
 * 展示函数式编程在数据处理中的强大能力
 */
@LambdaExample(type = "Stream", description = "Stream API与Lambda表达式的完整应用示例")
public class StreamExamples {

    /**
     * 演示Stream的创建方式
     */
    public static void streamCreationExamples() {
        System.out.println("=== Stream创建示例 ===");
        
        // 1. 从集合创建Stream
        List<String> list = Arrays.asList("苹果", "香蕉", "橙子", "葡萄");
        Stream<String> fromCollection = list.stream();
        System.out.println("从集合创建: " + fromCollection.collect(Collectors.toList()));
        
        // 2. 从数组创建Stream
        String[] array = {"Java", "Python", "JavaScript", "Go"};
        Stream<String> fromArray = Arrays.stream(array);
        System.out.println("从数组创建: " + fromArray.collect(Collectors.toList()));
        
        // 3. 使用Stream.of()创建
        Stream<Integer> fromValues = Stream.of(1, 2, 3, 4, 5);
        System.out.println("使用of()创建: " + fromValues.collect(Collectors.toList()));
        
        // 4. 创建空Stream
        Stream<String> emptyStream = Stream.empty();
        System.out.println("空Stream元素数量: " + emptyStream.count());
        
        // 5. 无限Stream - generate()
        Stream<Double> randomNumbers = Stream.generate(Math::random).limit(5);
        System.out.println("随机数Stream: " + 
            randomNumbers.map(d -> String.format("%.2f", d)).collect(Collectors.toList()));
        
        // 6. 无限Stream - iterate()
        Stream<Integer> evenNumbers = Stream.iterate(0, n -> n + 2).limit(5);
        System.out.println("偶数序列: " + evenNumbers.collect(Collectors.toList()));
        
        // 7. 范围Stream
        IntStream range = IntStream.range(1, 6); // 1到5
        System.out.println("范围Stream: " + range.boxed().collect(Collectors.toList()));
        
        IntStream rangeClosed = IntStream.rangeClosed(1, 5); // 1到5包含5
        System.out.println("闭区间范围: " + rangeClosed.boxed().collect(Collectors.toList()));
        
        // 8. 从文件创建Stream (模拟)
        Stream<String> lines = Stream.of("第一行", "第二行", "第三行");
        System.out.println("文件行Stream: " + lines.collect(Collectors.toList()));
    }

    /**
     * 演示Stream的中间操作
     */
    public static void streamIntermediateOperationsExamples() {
        System.out.println("\n=== Stream中间操作示例 ===");
        
        List<String> cities = Arrays.asList("北京", "上海", "广州", "深圳", "杭州", "成都", "武汉", "西安");
        
        // 1. filter - 过滤操作
        List<String> filteredCities = cities.stream()
            .filter(city -> city.length() == 2)
            .collect(Collectors.toList());
        System.out.println("两个字的城市: " + filteredCities);
        
        // 2. map - 映射转换
        List<String> upperCaseCities = cities.stream()
            .map(String::toUpperCase)
            .collect(Collectors.toList());
        System.out.println("城市名大写: " + upperCaseCities);
        
        // 3. flatMap - 扁平化映射
        List<List<String>> nestedList = Arrays.asList(
            Arrays.asList("Java", "Python"),
            Arrays.asList("JavaScript", "Go"),
            Arrays.asList("C++", "Rust")
        );
        
        List<String> flattenedList = nestedList.stream()
            .flatMap(List::stream)
            .collect(Collectors.toList());
        System.out.println("扁平化结果: " + flattenedList);
        
        // 4. distinct - 去重
        List<Integer> numbersWithDuplicates = Arrays.asList(1, 2, 2, 3, 3, 3, 4, 5, 5);
        List<Integer> distinctNumbers = numbersWithDuplicates.stream()
            .distinct()
            .collect(Collectors.toList());
        System.out.println("去重后: " + distinctNumbers);
        
        // 5. sorted - 排序
        List<String> sortedCities = cities.stream()
            .sorted()
            .collect(Collectors.toList());
        System.out.println("城市排序: " + sortedCities);
        
        // 自定义排序
        List<String> sortedByLength = cities.stream()
            .sorted(Comparator.comparing(String::length).thenComparing(String::compareTo))
            .collect(Collectors.toList());
        System.out.println("按长度排序: " + sortedByLength);
        
        // 6. peek - 中间查看（调试用）
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> processed = numbers.stream()
            .peek(n -> System.out.println("处理前: " + n))
            .map(n -> n * 2)
            .peek(n -> System.out.println("处理后: " + n))
            .collect(Collectors.toList());
        System.out.println("最终结果: " + processed);
        
        // 7. limit - 限制元素数量
        List<String> limitedCities = cities.stream()
            .limit(3)
            .collect(Collectors.toList());
        System.out.println("前3个城市: " + limitedCities);
        
        // 8. skip - 跳过元素
        List<String> skippedCities = cities.stream()
            .skip(3)
            .collect(Collectors.toList());
        System.out.println("跳过前3个: " + skippedCities);
        
        // 9. takeWhile - 满足条件时取元素 (Java 9+)
        List<Integer> orderedNumbers = Arrays.asList(1, 2, 3, 4, 5, 3, 2, 1);
        List<Integer> takenWhile = orderedNumbers.stream()
            .takeWhile(n -> n < 5)
            .collect(Collectors.toList());
        System.out.println("takeWhile(<5): " + takenWhile);
        
        // 10. dropWhile - 满足条件时丢弃元素 (Java 9+)
        List<Integer> droppedWhile = orderedNumbers.stream()
            .dropWhile(n -> n < 3)
            .collect(Collectors.toList());
        System.out.println("dropWhile(<3): " + droppedWhile);
    }

    /**
     * 演示Stream的终端操作
     */
    public static void streamTerminalOperationsExamples() {
        System.out.println("\n=== Stream终端操作示例 ===");
        
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        
        // 1. forEach - 遍历操作
        System.out.print("forEach遍历: ");
        numbers.stream().forEach(n -> System.out.print(n + " "));
        System.out.println();
        
        // 2. collect - 收集操作
        // 收集到List
        List<Integer> evenNumbers = numbers.stream()
            .filter(n -> n % 2 == 0)
            .collect(Collectors.toList());
        System.out.println("偶数List: " + evenNumbers);
        
        // 收集到Set
        Set<Integer> numberSet = numbers.stream()
            .collect(Collectors.toSet());
        System.out.println("数字Set大小: " + numberSet.size());
        
        // 收集到Map
        Map<Boolean, List<Integer>> partitioned = numbers.stream()
            .collect(Collectors.partitioningBy(n -> n % 2 == 0));
        System.out.println("按奇偶分组: " + partitioned);
        
        // 3. reduce - 归约操作
        // 求和
        Optional<Integer> sum = numbers.stream().reduce(Integer::sum);
        System.out.println("数字总和: " + sum.orElse(0));
        
        // 带初始值的reduce
        Integer product = numbers.stream()
            .limit(4) // 只取前4个数，避免溢出
            .reduce(1, (a, b) -> a * b);
        System.out.println("前4个数的乘积: " + product);
        
        // 找最大值
        Optional<Integer> max = numbers.stream().reduce(Integer::max);
        System.out.println("最大值: " + max.orElse(0));
        
        // 4. count - 计数
        long count = numbers.stream()
            .filter(n -> n > 5)
            .count();
        System.out.println("大于5的数字个数: " + count);
        
        // 5. anyMatch, allMatch, noneMatch - 匹配操作
        boolean hasEven = numbers.stream().anyMatch(n -> n % 2 == 0);
        System.out.println("是否有偶数: " + hasEven);
        
        boolean allPositive = numbers.stream().allMatch(n -> n > 0);
        System.out.println("是否都是正数: " + allPositive);
        
        boolean noneNegative = numbers.stream().noneMatch(n -> n < 0);
        System.out.println("是否没有负数: " + noneNegative);
        
        // 6. findFirst, findAny - 查找操作
        Optional<Integer> first = numbers.stream()
            .filter(n -> n > 5)
            .findFirst();
        System.out.println("第一个大于5的数: " + first.orElse(-1));
        
        Optional<Integer> any = numbers.parallelStream()
            .filter(n -> n > 5)
            .findAny();
        System.out.println("任意一个大于5的数: " + any.orElse(-1));
        
        // 7. min, max - 最值操作
        Optional<Integer> minimum = numbers.stream().min(Integer::compareTo);
        Optional<Integer> maximum = numbers.stream().max(Integer::compareTo);
        System.out.println("最小值: " + minimum.orElse(0) + ", 最大值: " + maximum.orElse(0));
        
        // 8. toArray - 转数组
        Integer[] array = numbers.stream()
            .filter(n -> n % 2 == 0)
            .toArray(Integer[]::new);
        System.out.println("偶数数组: " + Arrays.toString(array));
    }

    /**
     * 演示复杂的Stream操作链
     */
    public static void complexStreamChainExamples() {
        System.out.println("\n=== 复杂Stream操作链示例 ===");
        
        // 定义学生类
        class Student {
            private String name;
            private int age;
            private String major;
            private double gpa;
            
            public Student(String name, int age, String major, double gpa) {
                this.name = name; this.age = age; this.major = major; this.gpa = gpa;
            }
            
            public String getName() { return name; }
            public int getAge() { return age; }
            public String getMajor() { return major; }
            public double getGpa() { return gpa; }
            
            @Override
            public String toString() {
                return String.format("Student{name='%s', age=%d, major='%s', gpa=%.2f}", 
                    name, age, major, gpa);
            }
        }
        
        List<Student> students = Arrays.asList(
            new Student("张三", 20, "计算机科学", 3.8),
            new Student("李四", 19, "数学", 3.9),
            new Student("王五", 21, "计算机科学", 3.5),
            new Student("赵六", 20, "物理", 3.7),
            new Student("刘七", 22, "数学", 3.6),
            new Student("陈八", 19, "计算机科学", 3.9),
            new Student("周九", 20, "物理", 3.4)
        );
        
        // 1. 复杂过滤和排序
        System.out.println("GPA > 3.6的计算机科学专业学生(按GPA降序):");
        students.stream()
            .filter(s -> "计算机科学".equals(s.getMajor()))
            .filter(s -> s.getGpa() > 3.6)
            .sorted(Comparator.comparing(Student::getGpa).reversed())
            .forEach(System.out::println);
        
        // 2. 分组统计
        Map<String, Long> majorCounts = students.stream()
            .collect(Collectors.groupingBy(Student::getMajor, Collectors.counting()));
        System.out.println("\n各专业学生数量:");
        majorCounts.forEach((major, count) -> 
            System.out.println(major + ": " + count + " 人"));
        
        // 3. 按专业分组并计算平均GPA
        Map<String, Double> avgGpaByMajor = students.stream()
            .collect(Collectors.groupingBy(
                Student::getMajor,
                Collectors.averagingDouble(Student::getGpa)
            ));
        System.out.println("\n各专业平均GPA:");
        avgGpaByMajor.forEach((major, avgGpa) -> 
            System.out.println(major + ": " + String.format("%.2f", avgGpa)));
        
        // 4. 查找每个专业GPA最高的学生
        Map<String, Optional<Student>> topStudentByMajor = students.stream()
            .collect(Collectors.groupingBy(
                Student::getMajor,
                Collectors.maxBy(Comparator.comparing(Student::getGpa))
            ));
        System.out.println("\n各专业GPA最高的学生:");
        topStudentByMajor.forEach((major, student) -> 
            System.out.println(major + ": " + student.orElse(null)));
        
        // 5. 复杂的数据转换和聚合
        String summary = students.stream()
            .filter(s -> s.getAge() >= 20)
            .sorted(Comparator.comparing(Student::getGpa).reversed())
            .limit(3)
            .map(s -> s.getName() + "(" + s.getGpa() + ")")
            .collect(Collectors.joining(" | ", "前3名20岁以上学生: ", ""));
        System.out.println("\n" + summary);
        
        // 6. 自定义收集器示例
        String studentReport = students.stream()
            .collect(Collector.of(
                StringBuilder::new,
                (sb, student) -> sb.append(student.getName()).append(" "),
                StringBuilder::append,
                StringBuilder::toString
            ));
        System.out.println("所有学生姓名: " + studentReport.trim());
    }

    /**
     * 演示并行Stream的使用
     */
    public static void parallelStreamExamples() {
        System.out.println("\n=== 并行Stream示例 ===");
        
        // 生成大量数据用于测试
        List<Integer> largeList = IntStream.rangeClosed(1, 1000000)
            .boxed()
            .collect(Collectors.toList());
        
        // 1. 顺序Stream vs 并行Stream性能对比
        System.out.println("计算1到1000000的平方和:");
        
        // 顺序处理
        long startTime = System.currentTimeMillis();
        long sequentialSum = largeList.stream()
            .mapToLong(n -> (long) n * n)
            .sum();
        long sequentialTime = System.currentTimeMillis() - startTime;
        System.out.println("顺序处理结果: " + sequentialSum + ", 耗时: " + sequentialTime + "ms");
        
        // 并行处理
        startTime = System.currentTimeMillis();
        long parallelSum = largeList.parallelStream()
            .mapToLong(n -> (long) n * n)
            .sum();
        long parallelTime = System.currentTimeMillis() - startTime;
        System.out.println("并行处理结果: " + parallelSum + ", 耗时: " + parallelTime + "ms");
        
        // 2. 并行Stream的注意事项
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        
        // 线程安全的收集
        List<Integer> safeResult = numbers.parallelStream()
            .map(n -> n * 2)
            .collect(Collectors.toList()); // Collectors是线程安全的
        System.out.println("并行处理安全结果: " + safeResult);
        
        // 3. 并行reduce示例
        Optional<Integer> parallelMax = numbers.parallelStream()
            .reduce(Integer::max);
        System.out.println("并行查找最大值: " + parallelMax.orElse(0));
        
        // 4. 检查是否为并行Stream
        System.out.println("顺序Stream是否并行: " + numbers.stream().isParallel());
        System.out.println("并行Stream是否并行: " + numbers.parallelStream().isParallel());
        
        // 5. 切换并行和顺序
        List<String> words = Arrays.asList("apple", "banana", "cherry", "date", "elderberry");
        List<String> processed = words.stream()
            .parallel()  // 切换到并行
            .map(String::toUpperCase)
            .sequential()  // 切换回顺序
            .sorted()
            .collect(Collectors.toList());
        System.out.println("切换并行/顺序处理结果: " + processed);
    }

    /**
     * 演示原始类型Stream的使用
     */
    public static void primitiveStreamExamples() {
        System.out.println("\n=== 原始类型Stream示例 ===");
        
        // 1. IntStream示例
        System.out.println("IntStream示例:");
        IntStream.rangeClosed(1, 10)
            .filter(n -> n % 2 == 0)
            .map(n -> n * n)
            .forEach(n -> System.out.print(n + " "));
        System.out.println();
        
        // 统计操作
        IntSummaryStatistics intStats = IntStream.rangeClosed(1, 100)
            .summaryStatistics();
        System.out.println("1-100统计信息:");
        System.out.println("  数量: " + intStats.getCount());
        System.out.println("  总和: " + intStats.getSum());
        System.out.println("  平均值: " + String.format("%.2f", intStats.getAverage()));
        System.out.println("  最小值: " + intStats.getMin());
        System.out.println("  最大值: " + intStats.getMax());
        
        // 2. DoubleStream示例
        System.out.println("\nDoubleStream示例:");
        double[] temperatures = {20.5, 22.3, 19.8, 25.1, 23.7, 21.2};
        
        DoubleStream temperatureStream = Arrays.stream(temperatures);
        DoubleSummaryStatistics tempStats = temperatureStream.summaryStatistics();
        
        System.out.println("温度统计:");
        System.out.println("  平均温度: " + String.format("%.2f°C", tempStats.getAverage()));
        System.out.println("  最高温度: " + tempStats.getMax() + "°C");
        System.out.println("  最低温度: " + tempStats.getMin() + "°C");
        
        // 3. LongStream示例
        System.out.println("\nLongStream示例:");
        LongStream.iterate(1L, n -> n * 2)
            .limit(10)
            .forEach(n -> System.out.print(n + " "));
        System.out.println();
        
        // 4. 类型转换
        System.out.println("\n类型转换示例:");
        List<Double> doubleList = IntStream.rangeClosed(1, 5)
            .asDoubleStream()  // int -> double
            .boxed()          // double -> Double
            .collect(Collectors.toList());
        System.out.println("int转Double列表: " + doubleList);
        
        // 5. 数学运算
        System.out.println("\n数学运算示例:");
        double geometricMean = IntStream.rangeClosed(1, 5)
            .asDoubleStream()
            .reduce(1.0, (a, b) -> a * b);
        geometricMean = Math.pow(geometricMean, 1.0/5);
        System.out.println("1-5的几何平均数: " + String.format("%.2f", geometricMean));
    }

    /**
     * 演示Stream的实际应用场景
     */
    public static void practicalStreamExamples() {
        System.out.println("\n=== Stream实际应用示例 ===");
        
        // 1. 订单处理系统
        class Order {
            private String id;
            private String customerId;
            private LocalDate orderDate;
            private double amount;
            private String status;
            
            public Order(String id, String customerId, LocalDate orderDate, double amount, String status) {
                this.id = id; this.customerId = customerId; this.orderDate = orderDate;
                this.amount = amount; this.status = status;
            }
            
            public String getId() { return id; }
            public String getCustomerId() { return customerId; }
            public LocalDate getOrderDate() { return orderDate; }
            public double getAmount() { return amount; }
            public String getStatus() { return status; }
            
            @Override
            public String toString() {
                return String.format("Order{id='%s', customer='%s', date=%s, amount=%.2f, status='%s'}", 
                    id, customerId, orderDate, amount, status);
            }
        }
        
        List<Order> orders = Arrays.asList(
            new Order("O001", "C001", LocalDate.of(2024, 1, 15), 299.99, "完成"),
            new Order("O002", "C002", LocalDate.of(2024, 1, 16), 149.50, "处理中"),
            new Order("O003", "C001", LocalDate.of(2024, 1, 17), 599.99, "完成"),
            new Order("O004", "C003", LocalDate.of(2024, 1, 18), 89.99, "取消"),
            new Order("O005", "C002", LocalDate.of(2024, 1, 19), 199.99, "完成"),
            new Order("O006", "C001", LocalDate.of(2024, 1, 20), 399.99, "完成")
        );
        
        // 计算已完成订单的总金额
        double completedOrdersTotal = orders.stream()
            .filter(order -> "完成".equals(order.getStatus()))
            .mapToDouble(Order::getAmount)
            .sum();
        System.out.println("已完成订单总金额: " + String.format("%.2f", completedOrdersTotal));
        
        // 找出消费最多的客户
        Map<String, Double> customerTotalSpending = orders.stream()
            .filter(order -> "完成".equals(order.getStatus()))
            .collect(Collectors.groupingBy(
                Order::getCustomerId,
                Collectors.summingDouble(Order::getAmount)
            ));
        
        Optional<Map.Entry<String, Double>> topCustomer = customerTotalSpending.entrySet().stream()
            .max(Map.Entry.comparingByValue());
        
        if (topCustomer.isPresent()) {
            System.out.println("消费最多的客户: " + topCustomer.get().getKey() + 
                " (总金额: " + String.format("%.2f", topCustomer.get().getValue()) + ")");
        }
        
        // 按月份统计订单数量
        Map<Integer, Long> ordersByMonth = orders.stream()
            .collect(Collectors.groupingBy(
                order -> order.getOrderDate().getMonthValue(),
                Collectors.counting()
            ));
        System.out.println("按月份统计订单: " + ordersByMonth);
        
        // 2. 日志分析示例
        class LogEntry {
            private String timestamp;
            private String level;
            private String message;
            private String component;
            
            public LogEntry(String timestamp, String level, String message, String component) {
                this.timestamp = timestamp; this.level = level; 
                this.message = message; this.component = component;
            }
            
            public String getTimestamp() { return timestamp; }
            public String getLevel() { return level; }
            public String getMessage() { return message; }
            public String getComponent() { return component; }
        }
        
        List<LogEntry> logs = Arrays.asList(
            new LogEntry("2024-01-20 10:00:00", "INFO", "应用启动成功", "应用"),
            new LogEntry("2024-01-20 10:01:00", "ERROR", "数据库连接失败", "数据库"),
            new LogEntry("2024-01-20 10:02:00", "WARN", "内存使用率过高", "系统"),
            new LogEntry("2024-01-20 10:03:00", "INFO", "用户登录", "认证"),
            new LogEntry("2024-01-20 10:04:00", "ERROR", "请求超时", "网络"),
            new LogEntry("2024-01-20 10:05:00", "DEBUG", "缓存清理完成", "缓存")
        );
        
        // 统计各级别日志数量
        Map<String, Long> logLevelCounts = logs.stream()
            .collect(Collectors.groupingBy(LogEntry::getLevel, Collectors.counting()));
        System.out.println("\n日志级别统计: " + logLevelCounts);
        
        // 找出错误日志
        List<String> errorMessages = logs.stream()
            .filter(log -> "ERROR".equals(log.getLevel()))
            .map(LogEntry::getMessage)
            .collect(Collectors.toList());
        System.out.println("错误日志: " + errorMessages);
        
        // 按组件分组并统计
        Map<String, List<LogEntry>> logsByComponent = logs.stream()
            .collect(Collectors.groupingBy(LogEntry::getComponent));
        System.out.println("各组件日志数量:");
        logsByComponent.forEach((component, componentLogs) -> 
            System.out.println("  " + component + ": " + componentLogs.size() + " 条"));
        
        // 3. 文本处理示例
        String text = "Java Lambda表达式和Stream API是函数式编程的重要特性 " +
                     "它们使得数据处理变得更加简洁和优雅 " + 
                     "函数式编程范式在Java中得到了很好的支持";
        
        // 词频统计
        Map<String, Long> wordFrequency = Arrays.stream(text.split("[\\s\\p{Punct}]+"))
            .filter(word -> !word.isEmpty())
            .map(String::toLowerCase)
            .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        
        System.out.println("\n词频统计(前5个):");
        wordFrequency.entrySet().stream()
            .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
            .limit(5)
            .forEach(entry -> System.out.println("  " + entry.getKey() + ": " + entry.getValue()));
        
        // 找出最长的单词
        Optional<String> longestWord = Arrays.stream(text.split("[\\s\\p{Punct}]+"))
            .filter(word -> !word.isEmpty())
            .max(Comparator.comparing(String::length));
        System.out.println("最长单词: " + longestWord.orElse("未找到"));
    }

    /**
     * 主方法 - 运行所有Stream示例
     */
    public static void runAllExamples() {
        System.out.println("Stream API与Lambda表达式完整示例\n");
        
        streamCreationExamples();
        streamIntermediateOperationsExamples();
        streamTerminalOperationsExamples();
        complexStreamChainExamples();
        parallelStreamExamples();
        primitiveStreamExamples();
        practicalStreamExamples();
        
        System.out.println("\n=== Stream示例演示完成 ===");
    }
}