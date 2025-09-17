package com.lambda.demo.function;

import com.lambda.demo.annotations.LambdaExample;
import java.util.*;
import java.util.function.*;
import java.util.stream.Collectors;

/**
 * Function系列函数式接口详细示例
 * Function<T, R>: 接受一个参数T，返回结果R - 转换型接口
 * BiFunction<T, U, R>: 接受两个参数T和U，返回结果R
 * UnaryOperator<T>: Function<T, T>的特殊形式，输入输出同类型
 * BinaryOperator<T>: BiFunction<T, T, T>的特殊形式，两个输入和输出都是同类型
 * 适用场景：数据转换、映射、计算等
 */
@LambdaExample(type = "Function", description = "转换型函数式接口的各种用法示例")
public class FunctionExamples {

    /**
     * 演示基础Function接口的使用
     * Function<T, R> - 接受参数T，返回结果R
     */
    public static void basicFunctionExamples() {
        System.out.println("=== 基础Function示例 ===");
        
        // 1. 简单的字符串转换Function
        Function<String, Integer> stringLength = str -> str.length();
        System.out.println("字符串长度: " + stringLength.apply("Hello Function!"));
        
        // 2. 数学运算Function
        Function<Integer, Integer> square = x -> x * x;
        System.out.println("平方计算: 5^2 = " + square.apply(5));
        
        // 3. 类型转换Function
        Function<String, Integer> stringToInt = Integer::parseInt;
        System.out.println("字符串转整数: " + stringToInt.apply("123"));
        
        // 4. 对象属性提取Function
        class Person {
            private String name;
            private int age;
            
            public Person(String name, int age) {
                this.name = name; this.age = age;
            }
            
            public String getName() { return name; }
            public int getAge() { return age; }
            
            @Override
            public String toString() {
                return String.format("Person{name='%s', age=%d}", name, age);
            }
        }
        
        Function<Person, String> nameExtractor = Person::getName;
        Function<Person, Integer> ageExtractor = Person::getAge;
        
        Person person = new Person("张三", 25);
        System.out.println("姓名提取: " + nameExtractor.apply(person));
        System.out.println("年龄提取: " + ageExtractor.apply(person));
        
        // 5. 复杂逻辑的Function
        Function<String, String> emailFormatter = email -> {
            if (email == null || !email.contains("@")) {
                return "无效邮箱";
            }
            String[] parts = email.split("@");
            return String.format("用户名: %s, 域名: %s", parts[0], parts[1]);
        };
        System.out.println("邮箱格式化: " + emailFormatter.apply("user@example.com"));
    }

    /**
     * 演示Function的链式操作 - andThen和compose方法
     */
    public static void functionCompositionExamples() {
        System.out.println("\n=== Function链式操作示例 ===");
        
        // 定义基础Function
        Function<String, String> upperCase = String::toUpperCase;
        Function<String, String> addPrefix = str -> ">>> " + str;
        Function<String, String> addSuffix = str -> str + " <<<";
        Function<String, Integer> getLength = String::length;
        
        // 1. 使用andThen串联执行（从左到右）
        Function<String, String> pipeline1 = upperCase
            .andThen(addPrefix)
            .andThen(addSuffix);
        
        String result1 = pipeline1.apply("hello world");
        System.out.println("andThen链式操作: " + result1);
        
        // 2. 使用compose组合执行（从右到左）
        Function<String, String> pipeline2 = addSuffix
            .compose(addPrefix)
            .compose(upperCase);
        
        String result2 = pipeline2.apply("hello world");
        System.out.println("compose链式操作: " + result2);
        
        // 3. 混合类型的Function链
        Function<String, Integer> complexPipeline = upperCase
            .andThen(addPrefix)
            .andThen(getLength);
        
        Integer result3 = complexPipeline.apply("test");
        System.out.println("混合类型链: " + result3);
        
        // 4. 数学运算链
        Function<Integer, Integer> multiplyBy2 = x -> x * 2;
        Function<Integer, Integer> add10 = x -> x + 10;
        Function<Integer, Integer> power2 = x -> x * x;
        
        Function<Integer, Integer> mathPipeline = multiplyBy2
            .andThen(add10)
            .andThen(power2);
        
        System.out.println("数学运算链 f(5): " + mathPipeline.apply(5)); // (5*2+10)^2 = 400
        
        // 5. 条件Function链
        Function<Integer, String> numberClassifier = num -> {
            if (num < 0) return "负数";
            else if (num == 0) return "零";
            else if (num % 2 == 0) return "正偶数";
            else return "正奇数";
        };
        
        Function<String, String> addDescription = classification -> 
            "数字分类: " + classification;
        
        Function<Integer, String> classificationPipeline = numberClassifier
            .andThen(addDescription);
        
        Arrays.asList(-5, 0, 3, 8).forEach(num -> 
            System.out.println(num + " -> " + classificationPipeline.apply(num)));
    }

    /**
     * 演示BiFunction接口的使用
     * BiFunction<T, U, R> - 接受两个参数T和U，返回结果R
     */
    public static void biFunctionExamples() {
        System.out.println("\n=== BiFunction示例 ===");
        
        // 1. 基础数学运算BiFunction
        BiFunction<Integer, Integer, Integer> add = (a, b) -> a + b;
        BiFunction<Integer, Integer, Integer> multiply = (a, b) -> a * b;
        BiFunction<Double, Double, Double> divide = (a, b) -> b != 0 ? a / b : 0.0;
        
        System.out.println("加法: 10 + 5 = " + add.apply(10, 5));
        System.out.println("乘法: 10 * 5 = " + multiply.apply(10, 5));
        System.out.println("除法: 10.0 / 3.0 = " + divide.apply(10.0, 3.0));
        
        // 2. 字符串操作BiFunction
        BiFunction<String, String, String> stringCombiner = (str1, str2) -> 
            str1 + " & " + str2;
        
        BiFunction<String, Integer, String> stringRepeater = (str, times) -> 
            str.repeat(Math.max(0, times));
        
        System.out.println("字符串组合: " + stringCombiner.apply("Hello", "World"));
        System.out.println("字符串重复: " + stringRepeater.apply("Java ", 3));
        
        // 3. 对象创建BiFunction
        class Rectangle {
            private final double width;
            private final double height;
            
            public Rectangle(double width, double height) {
                this.width = width; this.height = height;
            }
            
            public double getArea() { return width * height; }
            
            @Override
            public String toString() {
                return String.format("Rectangle{width=%.1f, height=%.1f, area=%.1f}", 
                    width, height, getArea());
            }
        }
        
        BiFunction<Double, Double, Rectangle> rectangleFactory = Rectangle::new;
        Rectangle rect = rectangleFactory.apply(5.0, 3.0);
        System.out.println("创建矩形: " + rect);
        
        // 4. 集合操作BiFunction
        BiFunction<List<String>, String, List<String>> listAdder = (list, item) -> {
            List<String> newList = new ArrayList<>(list);
            newList.add(item);
            return newList;
        };
        
        List<String> originalList = Arrays.asList("A", "B", "C");
        List<String> newList = listAdder.apply(originalList, "D");
        System.out.println("原列表: " + originalList);
        System.out.println("新列表: " + newList);
        
        // 5. 复杂对象合并BiFunction
        class Score {
            private String subject;
            private int score;
            
            public Score(String subject, int score) {
                this.subject = subject; this.score = score;
            }
            
            public String getSubject() { return subject; }
            public int getScore() { return score; }
            
            @Override
            public String toString() {
                return String.format("%s: %d分", subject, score);
            }
        }
        
        BiFunction<Score, Score, String> scoreComparator = (score1, score2) -> {
            if (score1.getScore() > score2.getScore()) {
                return score1.getSubject() + " 成绩更高";
            } else if (score1.getScore() < score2.getScore()) {
                return score2.getSubject() + " 成绩更高";
            } else {
                return "两科成绩相同";
            }
        };
        
        Score mathScore = new Score("数学", 85);
        Score englishScore = new Score("英语", 92);
        System.out.println("成绩比较: " + scoreComparator.apply(mathScore, englishScore));
    }

    /**
     * 演示UnaryOperator接口的使用
     * UnaryOperator<T> - Function<T, T>的特殊形式，输入输出同类型
     */
    public static void unaryOperatorExamples() {
        System.out.println("\n=== UnaryOperator示例 ===");
        
        // 1. 基础数学UnaryOperator
        UnaryOperator<Integer> increment = x -> x + 1;
        UnaryOperator<Integer> square = x -> x * x;
        UnaryOperator<Double> sqrt = Math::sqrt;
        
        System.out.println("自增: 5 -> " + increment.apply(5));
        System.out.println("平方: 5 -> " + square.apply(5));
        System.out.println("开方: 16.0 -> " + sqrt.apply(16.0));
        
        // 2. 字符串处理UnaryOperator
        UnaryOperator<String> capitalize = str -> 
            str.substring(0, 1).toUpperCase() + str.substring(1).toLowerCase();
        
        UnaryOperator<String> reverse = str -> 
            new StringBuilder(str).reverse().toString();
        
        UnaryOperator<String> removeSpaces = str -> str.replaceAll("\\s+", "");
        
        System.out.println("首字母大写: " + capitalize.apply("hello WORLD"));
        System.out.println("字符串反转: " + reverse.apply("Hello"));
        System.out.println("移除空格: " + removeSpaces.apply("Hello World Java"));
        
        // 3. 链式UnaryOperator操作
        Function<String, String> pipeline = removeSpaces
            .andThen(capitalize)
            .andThen(reverse);
        
        System.out.println("链式操作: " + pipeline.apply("hello world java"));
        
        // 4. 列表处理UnaryOperator
        UnaryOperator<List<Integer>> sortList = list -> 
            list.stream().sorted().collect(Collectors.toList());
        
        UnaryOperator<List<Integer>> removeDuplicates = list -> 
            list.stream().distinct().collect(Collectors.toList());
        
        UnaryOperator<List<Integer>> doubleValues = list -> 
            list.stream().map(x -> x * 2).collect(Collectors.toList());
        
        List<Integer> numbers = Arrays.asList(5, 2, 8, 2, 1, 9, 5);
        System.out.println("原始列表: " + numbers);
        
        List<Integer> processed = sortList
            .andThen(removeDuplicates)
            .andThen(doubleValues)
            .apply(numbers);
        
        System.out.println("处理后列表: " + processed);
        
        // 5. 对象修改UnaryOperator
        class Counter {
            private int count;
            
            public Counter(int count) { this.count = count; }
            public int getCount() { return count; }
            public void setCount(int count) { this.count = count; }
            
            @Override
            public String toString() { return "Counter{count=" + count + "}"; }
        }
        
        UnaryOperator<Counter> incrementCounter = counter -> {
            counter.setCount(counter.getCount() + 1);
            return counter;
        };
        
        UnaryOperator<Counter> doubleCounter = counter -> {
            counter.setCount(counter.getCount() * 2);
            return counter;
        };
        
        Counter counter = new Counter(5);
        System.out.println("初始计数器: " + counter);
        
        counter = incrementCounter.andThen(doubleCounter).apply(counter);
        System.out.println("处理后计数器: " + counter);
    }

    /**
     * 演示BinaryOperator接口的使用
     * BinaryOperator<T> - BiFunction<T, T, T>的特殊形式，两个输入和输出都是同类型
     */
    public static void binaryOperatorExamples() {
        System.out.println("\n=== BinaryOperator示例 ===");
        
        // 1. 基础数学BinaryOperator
        BinaryOperator<Integer> add = (a, b) -> a + b;
        BinaryOperator<Integer> max = Integer::max;
        BinaryOperator<Integer> min = Integer::min;
        BinaryOperator<Double> multiply = (a, b) -> a * b;
        
        System.out.println("加法: 10 + 15 = " + add.apply(10, 15));
        System.out.println("最大值: max(10, 15) = " + max.apply(10, 15));
        System.out.println("最小值: min(10, 15) = " + min.apply(10, 15));
        System.out.println("乘法: 2.5 * 4.0 = " + multiply.apply(2.5, 4.0));
        
        // 2. 字符串BinaryOperator
        BinaryOperator<String> concatenate = (s1, s2) -> s1 + s2;
        BinaryOperator<String> longerString = (s1, s2) -> 
            s1.length() >= s2.length() ? s1 : s2;
        
        BinaryOperator<String> combineWithSeparator = (s1, s2) -> s1 + " | " + s2;
        
        System.out.println("字符串连接: " + concatenate.apply("Hello", "World"));
        System.out.println("较长字符串: " + longerString.apply("Java", "Programming"));
        System.out.println("分隔符连接: " + combineWithSeparator.apply("Apple", "Orange"));
        
        // 3. 集合合并BinaryOperator
        BinaryOperator<List<String>> listCombiner = (list1, list2) -> {
            List<String> combined = new ArrayList<>(list1);
            combined.addAll(list2);
            return combined;
        };
        
        List<String> fruits = Arrays.asList("苹果", "香蕉");
        List<String> vegetables = Arrays.asList("胡萝卜", "白菜");
        List<String> combined = listCombiner.apply(fruits, vegetables);
        System.out.println("列表合并: " + combined);
        
        // 4. 复杂对象比较BinaryOperator
        class Product {
            private String name;
            private double price;
            
            public Product(String name, double price) {
                this.name = name; this.price = price;
            }
            
            public String getName() { return name; }
            public double getPrice() { return price; }
            
            @Override
            public String toString() {
                return String.format("Product{name='%s', price=%.2f}", name, price);
            }
        }
        
        BinaryOperator<Product> cheaperProduct = (p1, p2) -> 
            p1.getPrice() <= p2.getPrice() ? p1 : p2;
        
        BinaryOperator<Product> expensiveProduct = (p1, p2) -> 
            p1.getPrice() >= p2.getPrice() ? p1 : p2;
        
        Product laptop = new Product("笔记本电脑", 5999.99);
        Product mouse = new Product("鼠标", 99.99);
        
        System.out.println("较便宜商品: " + cheaperProduct.apply(laptop, mouse));
        System.out.println("较昂贵商品: " + expensiveProduct.apply(laptop, mouse));
        
        // 5. 使用reduce进行聚合操作
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        
        // 求和
        Integer sum = numbers.stream().reduce(0, add);
        System.out.println("数字求和: " + sum);
        
        // 求最大值
        Optional<Integer> maximum = numbers.stream().reduce(max);
        System.out.println("最大值: " + maximum.orElse(0));
        
        // 字符串连接
        List<String> words = Arrays.asList("Java", "Lambda", "Function", "Example");
        String sentence = words.stream().reduce("", combineWithSeparator);
        System.out.println("单词连接: " + sentence);
    }

    /**
     * 演示Function与Stream API的结合使用
     */
    public static void functionWithStreamExamples() {
        System.out.println("\n=== Function与Stream结合示例 ===");
        
        List<String> names = Arrays.asList("张三", "李四", "王五", "赵六", "刘七");
        
        // 1. map操作使用Function
        Function<String, String> addTitle = name -> "先生/女士 " + name;
        List<String> titledNames = names.stream()
            .map(addTitle)
            .collect(Collectors.toList());
        System.out.println("添加称谓: " + titledNames);
        
        // 2. 多重转换
        List<Integer> nameLengths = names.stream()
            .map(String::length)  // Function<String, Integer>
            .map(len -> len * 2)  // Function<Integer, Integer>
            .collect(Collectors.toList());
        System.out.println("姓名长度的两倍: " + nameLengths);
        
        // 3. flatMap使用Function
        List<String> sentences = Arrays.asList("Hello World", "Java Lambda", "Function Example");
        
        Function<String, String[]> splitToWords = sentence -> sentence.split(" ");
        List<String> allWords = sentences.stream()
            .flatMap(sentence -> Arrays.stream(splitToWords.apply(sentence)))
            .collect(Collectors.toList());
        System.out.println("拆分所有单词: " + allWords);
        
        // 4. 复杂数据转换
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
        
        // 部门分组并计算平均薪资
        Map<String, Double> avgSalaryByDept = employees.stream()
            .collect(Collectors.groupingBy(
                Employee::getDepartment,  // Function<Employee, String>
                Collectors.averagingDouble(Employee::getSalary)  // Function<Employee, Double>
            ));
        
        System.out.println("各部门平均薪资:");
        avgSalaryByDept.forEach((dept, avgSalary) -> 
            System.out.println(dept + ": " + String.format("%.0f", avgSalary)));
        
        // 5. 自定义收集器使用Function
        Function<Employee, String> employeeFormatter = emp -> 
            String.format("%s(%s)", emp.getName(), emp.getDepartment());
        
        String employeeList = employees.stream()
            .map(employeeFormatter)
            .collect(Collectors.joining(" | "));
        
        System.out.println("员工列表: " + employeeList);
    }

    /**
     * 演示Function的实际应用场景
     */
    public static void practicalFunctionExamples() {
        System.out.println("\n=== Function实际应用示例 ===");
        
        // 1. 数据验证器
        Function<String, Boolean> isValidEmail = email -> 
            email != null && email.contains("@") && email.contains(".");
        
        Function<String, Boolean> isValidPhone = phone -> 
            phone != null && phone.matches("\\d{11}");
        
        List<String> emails = Arrays.asList("user@example.com", "invalid-email", "admin@company.org");
        List<String> phones = Arrays.asList("13812345678", "123", "15987654321");
        
        System.out.println("邮箱验证:");
        emails.forEach(email -> 
            System.out.println(email + " -> " + (isValidEmail.apply(email) ? "有效" : "无效")));
        
        System.out.println("手机号验证:");
        phones.forEach(phone -> 
            System.out.println(phone + " -> " + (isValidPhone.apply(phone) ? "有效" : "无效")));
        
        // 2. 数据转换器
        Map<String, Function<String, Object>> converters = new HashMap<>();
        converters.put("toInteger", Integer::parseInt);
        converters.put("toDouble", Double::parseDouble);
        converters.put("toUpperCase", String::toUpperCase);
        converters.put("getLength", String::length);
        
        String inputData = "123";
        System.out.println("\n数据转换示例:");
        converters.forEach((converterName, converter) -> {
            try {
                Object result = converter.apply(inputData);
                System.out.println(converterName + ": " + inputData + " -> " + result + 
                    " (" + result.getClass().getSimpleName() + ")");
            } catch (Exception e) {
                System.out.println(converterName + ": 转换失败 - " + e.getMessage());
            }
        });
        
        // 3. 配置处理器
        class ConfigProcessor {
            private Map<String, Function<String, Object>> processors = new HashMap<>();
            
            public ConfigProcessor() {
                processors.put("timeout", value -> Integer.parseInt(value) * 1000); // 转为毫秒
                processors.put("enabled", Boolean::parseBoolean);
                processors.put("url", value -> value.startsWith("http") ? value : "http://" + value);
                processors.put("count", Integer::parseInt);
            }
            
            public Object processConfig(String key, String value) {
                Function<String, Object> processor = processors.get(key);
                return processor != null ? processor.apply(value) : value;
            }
        }
        
        ConfigProcessor configProcessor = new ConfigProcessor();
        Map<String, String> rawConfig = Map.of(
            "timeout", "30",
            "enabled", "true", 
            "url", "example.com",
            "count", "100"
        );
        
        System.out.println("\n配置处理示例:");
        rawConfig.forEach((key, value) -> {
            Object processed = configProcessor.processConfig(key, value);
            System.out.println(key + ": " + value + " -> " + processed + 
                " (" + processed.getClass().getSimpleName() + ")");
        });
        
        // 4. 策略模式应用
        enum DiscountType { STUDENT, SENIOR, MEMBER, NONE }
        
        Map<DiscountType, Function<Double, Double>> discountStrategies = new HashMap<>();
        discountStrategies.put(DiscountType.STUDENT, price -> price * 0.8);  // 8折
        discountStrategies.put(DiscountType.SENIOR, price -> price * 0.7);   // 7折
        discountStrategies.put(DiscountType.MEMBER, price -> price * 0.9);   // 9折
        discountStrategies.put(DiscountType.NONE, price -> price);           // 原价
        
        double originalPrice = 100.0;
        System.out.println("\n折扣策略示例:");
        for (DiscountType type : DiscountType.values()) {
            Function<Double, Double> strategy = discountStrategies.get(type);
            double discountedPrice = strategy.apply(originalPrice);
            System.out.println(type + ": " + originalPrice + " -> " + 
                String.format("%.2f", discountedPrice));
        }
    }

    /**
     * 主方法 - 运行所有Function示例
     */
    public static void runAllExamples() {
        System.out.println("Function函数式接口完整示例\n");
        
        basicFunctionExamples();
        functionCompositionExamples();
        biFunctionExamples();
        unaryOperatorExamples();
        binaryOperatorExamples();
        functionWithStreamExamples();
        practicalFunctionExamples();
        
        System.out.println("\n=== Function示例演示完成 ===");
    }
}