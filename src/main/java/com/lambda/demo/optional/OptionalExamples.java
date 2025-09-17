package com.lambda.demo.optional;

import com.lambda.demo.annotations.LambdaExample;
import java.util.*;
import java.util.function.*;

/**
 * Optional与Lambda表达式结合使用的详细示例
 * Optional是Java 8引入的容器类，用于避免null值导致的NullPointerException
 * 与Lambda表达式结合使用，可以实现优雅的函数式编程风格
 */
@LambdaExample(type = "Optional", description = "Optional与Lambda表达式的完整应用示例")
public class OptionalExamples {

    /**
     * 演示Optional的基础创建和使用
     */
    public static void basicOptionalExamples() {
        System.out.println("=== Optional基础示例 ===");
        
        // 1. 创建Optional的几种方式
        // 创建空的Optional
        Optional<String> empty = Optional.empty();
        System.out.println("空Optional: " + empty);
        
        // 创建包含非null值的Optional
        Optional<String> nonEmpty = Optional.of("Hello Optional");
        System.out.println("非空Optional: " + nonEmpty);
        
        // 创建可能为null的Optional
        String nullableValue = null;
        Optional<String> nullable = Optional.ofNullable(nullableValue);
        System.out.println("可空Optional: " + nullable);
        
        String nonNullValue = "Not Null";
        Optional<String> notNull = Optional.ofNullable(nonNullValue);
        System.out.println("非空ofNullable: " + notNull);
        
        // 2. 检查Optional是否有值
        System.out.println("empty是否有值: " + empty.isPresent());
        System.out.println("nonEmpty是否有值: " + nonEmpty.isPresent());
        System.out.println("empty是否为空: " + empty.isEmpty()); // Java 11+
        
        // 3. 获取Optional中的值
        if (nonEmpty.isPresent()) {
            System.out.println("获取值: " + nonEmpty.get());
        }
        
        // 4. 提供默认值
        String defaultValue = empty.orElse("默认值");
        System.out.println("使用默认值: " + defaultValue);
        
        String lazyDefault = empty.orElseGet(() -> "延迟生成的默认值");
        System.out.println("延迟默认值: " + lazyDefault);
    }

    /**
     * 演示Optional与Lambda表达式的函数式操作
     */
    public static void optionalFunctionalOperationsExamples() {
        System.out.println("\n=== Optional函数式操作示例 ===");
        
        // 1. map操作 - 转换Optional中的值
        Optional<String> name = Optional.of("张三");
        Optional<Integer> nameLength = name.map(String::length);
        System.out.println("姓名长度: " + nameLength.orElse(0));
        
        Optional<String> upperCaseName = name.map(String::toUpperCase);
        System.out.println("大写姓名: " + upperCaseName.orElse(""));
        
        // 对空Optional进行map操作
        Optional<String> emptyName = Optional.empty();
        Optional<Integer> emptyLength = emptyName.map(String::length);
        System.out.println("空姓名长度: " + emptyLength.orElse(-1));
        
        // 2. flatMap操作 - 避免嵌套Optional
        Function<String, Optional<String>> findNickname = name2 -> {
            Map<String, String> nicknames = Map.of("张三", "小张", "李四", "小李");
            return Optional.ofNullable(nicknames.get(name2));
        };
        
        Optional<String> nickname = name.flatMap(findNickname);
        System.out.println("昵称: " + nickname.orElse("没有昵称"));
        
        // 如果使用map会产生Optional<Optional<String>>
        // Optional<Optional<String>> nestedOptional = name.map(findNickname);
        
        // 3. filter操作 - 条件过滤
        Optional<String> longName = name.filter(n -> n.length() > 2);
        System.out.println("长姓名: " + longName.orElse("姓名太短"));
        
        Optional<String> shortName = name.filter(n -> n.length() <= 1);
        System.out.println("短姓名: " + shortName.orElse("姓名不够短"));
        
        // 4. ifPresent操作 - 如果有值则执行
        name.ifPresent(n -> System.out.println("处理姓名: " + n));
        emptyName.ifPresent(n -> System.out.println("这不会执行"));
        
        // 5. ifPresentOrElse操作 - 有值执行一个动作，无值执行另一个动作 (Java 9+)
        name.ifPresentOrElse(
            n -> System.out.println("姓名存在: " + n),
            () -> System.out.println("姓名不存在")
        );
        
        emptyName.ifPresentOrElse(
            n -> System.out.println("这不会执行"),
            () -> System.out.println("确实没有姓名")
        );
        
        // 6. or操作 - 提供替代的Optional (Java 9+)
        Optional<String> alternative = emptyName.or(() -> Optional.of("替代值"));
        System.out.println("替代值: " + alternative.get());
        
        // 7. stream操作 - 将Optional转为Stream (Java 9+)
        List<String> nameList = name.stream().collect(java.util.stream.Collectors.toList());
        System.out.println("姓名列表: " + nameList);
    }

    /**
     * 演示Optional在异常处理中的应用
     */
    public static void optionalExceptionHandlingExamples() {
        System.out.println("\n=== Optional异常处理示例 ===");
        
        // 1. 安全的字符串转数字
        Function<String, Optional<Integer>> safeParseInt = str -> {
            try {
                return Optional.of(Integer.parseInt(str));
            } catch (NumberFormatException e) {
                return Optional.empty();
            }
        };
        
        List<String> numberStrings = Arrays.asList("123", "abc", "456", "", "789");
        
        System.out.println("安全解析数字:");
        for (String str : numberStrings) {
            Optional<Integer> result = safeParseInt.apply(str);
            result.ifPresentOrElse(
                num -> System.out.println("\"" + str + "\" -> " + num),
                () -> System.out.println("\"" + str + "\" -> 解析失败")
            );
        }
        
        // 2. 安全的链式调用
        class City {
            private String name;
            private String zipCode;
            
            public City(String name, String zipCode) {
                this.name = name; this.zipCode = zipCode;
            }
            
            public String getName() { return name; }
            public String getZipCode() { return zipCode; }
        }
        
        class Address {
            private String street;
            private Optional<City> city;
            
            public Address(String street, City city) {
                this.street = street;
                this.city = Optional.ofNullable(city);
            }
            
            public String getStreet() { return street; }
            public Optional<City> getCity() { return city; }
        }
        
        class Person {
            private String name;
            private Optional<Address> address;
            
            public Person(String name, Address address) {
                this.name = name;
                this.address = Optional.ofNullable(address);
            }
            
            public String getName() { return name; }
            public Optional<Address> getAddress() { return address; }
        }
        
        // 创建测试数据
        City beijing = new City("北京", "100000");
        Address address1 = new Address("朝阳路123号", beijing);
        Person person1 = new Person("张三", address1);
        
        Person person2 = new Person("李四", null); // 没有地址
        
        // 安全地获取城市名称
        Function<Person, Optional<String>> getCityName = person ->
            person.getAddress()
                .flatMap(Address::getCity)
                .map(City::getName);
        
        System.out.println("\n安全获取城市名称:");
        System.out.println(person1.getName() + "的城市: " + getCityName.apply(person1).orElse("未知"));
        System.out.println(person2.getName() + "的城市: " + getCityName.apply(person2).orElse("未知"));
        
        // 3. orElseThrow - 抛出异常
        try {
            String requiredValue = Optional.<String>empty()
                .orElseThrow(() -> new IllegalArgumentException("必需的值不存在"));
        } catch (IllegalArgumentException e) {
            System.out.println("捕获异常: " + e.getMessage());
        }
    }

    /**
     * 演示Optional在集合处理中的应用
     */
    public static void optionalCollectionExamples() {
        System.out.println("\n=== Optional集合处理示例 ===");
        
        // 1. 查找集合中的元素
        List<String> fruits = Arrays.asList("苹果", "香蕉", "橙子", "葡萄", "西瓜");
        
        // 查找第一个包含"瓜"的水果
        Optional<String> melonFruit = fruits.stream()
            .filter(fruit -> fruit.contains("瓜"))
            .findFirst();
        
        System.out.println("第一个包含'瓜'的水果: " + melonFruit.orElse("未找到"));
        
        // 查找最长的水果名
        Optional<String> longestFruit = fruits.stream()
            .max(Comparator.comparing(String::length));
        
        System.out.println("最长的水果名: " + longestFruit.orElse("未找到"));
        
        // 2. 安全的集合操作
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        
        // 安全的reduce操作
        Optional<Integer> sum = numbers.stream().reduce(Integer::sum);
        Optional<Integer> max = numbers.stream().reduce(Integer::max);
        
        System.out.println("数字总和: " + sum.orElse(0));
        System.out.println("最大数字: " + max.orElse(0));
        
        // 空集合的操作
        List<Integer> emptyNumbers = Collections.emptyList();
        Optional<Integer> emptySum = emptyNumbers.stream().reduce(Integer::sum);
        System.out.println("空集合总和: " + emptySum.orElse(0));
        
        // 3. Optional与Map的结合
        Map<String, Integer> scores = Map.of(
            "张三", 85,
            "李四", 92,
            "王五", 78
        );
        
        Function<String, Optional<Integer>> getScore = name ->
            Optional.ofNullable(scores.get(name));
        
        List<String> students = Arrays.asList("张三", "李四", "赵六");
        
        System.out.println("\n学生成绩查询:");
        for (String student : students) {
            getScore.apply(student).ifPresentOrElse(
                score -> System.out.println(student + ": " + score + "分"),
                () -> System.out.println(student + ": 成绩未录入")
            );
        }
        
        // 4. 过滤和转换Optional流
        List<String> possibleNumbers = Arrays.asList("123", "abc", "456", "xyz", "789");
        
        Function<String, Optional<Integer>> parseNumber = str -> {
            try {
                return Optional.of(Integer.parseInt(str));
            } catch (NumberFormatException e) {
                return Optional.empty();
            }
        };
        
        List<Integer> validNumbers = possibleNumbers.stream()
            .map(parseNumber)
            .filter(Optional::isPresent)
            .map(Optional::get)
            .collect(java.util.stream.Collectors.toList());
        
        System.out.println("\n有效数字: " + validNumbers);
        
        // 使用flatMap更优雅的方式
        List<Integer> validNumbers2 = possibleNumbers.stream()
            .map(parseNumber)
            .flatMap(Optional::stream) // Java 9+
            .collect(java.util.stream.Collectors.toList());
        
        System.out.println("有效数字(flatMap方式): " + validNumbers2);
    }

    /**
     * 演示Optional的实际应用场景
     */
    public static void practicalOptionalExamples() {
        System.out.println("\n=== Optional实际应用示例 ===");
        
        // 1. 配置管理
        class ConfigManager {
            private Map<String, String> config = Map.of(
                "database.url", "jdbc:mysql://localhost:3306/db",
                "server.port", "8080",
                "app.name", "Lambda Demo"
            );
            
            public Optional<String> getConfig(String key) {
                return Optional.ofNullable(config.get(key));
            }
            
            public String getConfigWithDefault(String key, String defaultValue) {
                return getConfig(key).orElse(defaultValue);
            }
            
            public Optional<Integer> getIntConfig(String key) {
                return getConfig(key)
                    .flatMap(value -> {
                        try {
                            return Optional.of(Integer.parseInt(value));
                        } catch (NumberFormatException e) {
                            return Optional.empty();
                        }
                    });
            }
        }
        
        ConfigManager configManager = new ConfigManager();
        
        System.out.println("配置管理示例:");
        System.out.println("数据库URL: " + configManager.getConfig("database.url").orElse("未配置"));
        System.out.println("服务器端口: " + configManager.getIntConfig("server.port").orElse(3000));
        System.out.println("调试模式: " + configManager.getConfigWithDefault("debug.enabled", "false"));
        
        // 2. 用户查找服务
        class User {
            private String id;
            private String name;
            private String email;
            
            public User(String id, String name, String email) {
                this.id = id; this.name = name; this.email = email;
            }
            
            public String getId() { return id; }
            public String getName() { return name; }
            public String getEmail() { return email; }
            
            @Override
            public String toString() {
                return String.format("User{id='%s', name='%s', email='%s'}", id, name, email);
            }
        }
        
        class UserService {
            private Map<String, User> users = Map.of(
                "001", new User("001", "张三", "zhang@example.com"),
                "002", new User("002", "李四", "li@example.com"),
                "003", new User("003", "王五", "wang@example.com")
            );
            
            public Optional<User> findById(String id) {
                return Optional.ofNullable(users.get(id));
            }
            
            public Optional<User> findByEmail(String email) {
                return users.values().stream()
                    .filter(user -> email.equals(user.getEmail()))
                    .findFirst();
            }
            
            public String getUserDisplayName(String userId) {
                return findById(userId)
                    .map(User::getName)
                    .orElse("未知用户");
            }
            
            public boolean isValidUser(String userId) {
                return findById(userId).isPresent();
            }
        }
        
        UserService userService = new UserService();
        
        System.out.println("\n用户查找服务示例:");
        System.out.println("用户001: " + userService.findById("001").orElse(null));
        System.out.println("用户999: " + userService.findById("999").orElse(null));
        System.out.println("用户001显示名: " + userService.getUserDisplayName("001"));
        System.out.println("用户999显示名: " + userService.getUserDisplayName("999"));
        System.out.println("用户001是否有效: " + userService.isValidUser("001"));
        
        // 3. 缓存服务
        class CacheService<K, V> {
            private Map<K, V> cache = new HashMap<>();
            
            public Optional<V> get(K key) {
                return Optional.ofNullable(cache.get(key));
            }
            
            public V getOrCompute(K key, Function<K, V> computer) {
                return get(key).orElseGet(() -> {
                    V value = computer.apply(key);
                    cache.put(key, value);
                    return value;
                });
            }
            
            public void put(K key, V value) {
                cache.put(key, value);
            }
            
            public boolean evict(K key) {
                return Optional.ofNullable(cache.remove(key)).isPresent();
            }
        }
        
        CacheService<String, String> cache = new CacheService<>();
        
        // 模拟昂贵的计算
        Function<String, String> expensiveComputation = key -> {
            System.out.println("执行昂贵计算: " + key);
            return "计算结果_" + key;
        };
        
        System.out.println("\n缓存服务示例:");
        System.out.println("首次获取key1: " + cache.getOrCompute("key1", expensiveComputation));
        System.out.println("再次获取key1: " + cache.getOrCompute("key1", expensiveComputation));
        System.out.println("直接获取key2: " + cache.get("key2").orElse("不存在"));
        
        // 4. 责任链模式
        abstract class ValidationRule {
            protected Optional<ValidationRule> next = Optional.empty();
            
            public ValidationRule setNext(ValidationRule next) {
                this.next = Optional.of(next);
                return next;
            }
            
            public Optional<String> validate(String input) {
                Optional<String> result = doValidate(input);
                if (result.isPresent()) {
                    return result;
                }
                return next.flatMap(rule -> rule.validate(input));
            }
            
            protected abstract Optional<String> doValidate(String input);
        }
        
        class NotEmptyRule extends ValidationRule {
            @Override
            protected Optional<String> doValidate(String input) {
                return (input == null || input.trim().isEmpty()) ? 
                    Optional.of("输入不能为空") : Optional.empty();
            }
        }
        
        class MinLengthRule extends ValidationRule {
            private final int minLength;
            
            public MinLengthRule(int minLength) {
                this.minLength = minLength;
            }
            
            @Override
            protected Optional<String> doValidate(String input) {
                return (input.length() < minLength) ? 
                    Optional.of("长度至少" + minLength + "个字符") : Optional.empty();
            }
        }
        
        class ContainsNumberRule extends ValidationRule {
            @Override
            protected Optional<String> doValidate(String input) {
                return input.matches(".*\\d.*") ? 
                    Optional.empty() : Optional.of("必须包含数字");
            }
        }
        
        // 构建验证链
        ValidationRule validator = new NotEmptyRule();
        validator.setNext(new MinLengthRule(6))
                .setNext(new ContainsNumberRule());
        
        List<String> testInputs = Arrays.asList("", "short", "longenough", "hasnum123");
        
        System.out.println("\n验证链示例:");
        for (String input : testInputs) {
            Optional<String> error = validator.validate(input);
            error.ifPresentOrElse(
                err -> System.out.println("\"" + input + "\" 验证失败: " + err),
                () -> System.out.println("\"" + input + "\" 验证通过")
            );
        }
    }

    /**
     * 主方法 - 运行所有Optional示例
     */
    public static void runAllExamples() {
        System.out.println("Optional与Lambda表达式完整示例\n");
        
        basicOptionalExamples();
        optionalFunctionalOperationsExamples();
        optionalExceptionHandlingExamples();
        optionalCollectionExamples();
        practicalOptionalExamples();
        
        System.out.println("\n=== Optional示例演示完成 ===");
    }
}