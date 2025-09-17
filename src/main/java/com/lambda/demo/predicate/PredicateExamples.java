package com.lambda.demo.predicate;

import com.lambda.demo.annotations.LambdaExample;
import java.util.*;
import java.util.function.*;
import java.util.stream.Collectors;

/**
 * Predicate系列函数式接口详细示例
 * Predicate<T>: 接受一个参数T，返回boolean结果 - 断言型接口
 * BiPredicate<T, U>: 接受两个参数T和U，返回boolean结果
 * IntPredicate, LongPredicate, DoublePredicate: 特定类型的Predicate
 * 适用场景：条件判断、过滤、验证等
 */
@LambdaExample(type = "Predicate", description = "断言型函数式接口的各种用法示例")
public class PredicateExamples {

    /**
     * 演示基础Predicate接口的使用
     * Predicate<T> - 接受参数T，返回boolean结果
     */
    public static void basicPredicateExamples() {
        System.out.println("=== 基础Predicate示例 ===");
        
        // 1. 简单的数字判断Predicate
        Predicate<Integer> isEven = num -> num % 2 == 0;
        Predicate<Integer> isPositive = num -> num > 0;
        Predicate<Integer> isGreaterThan10 = num -> num > 10;
        
        int testNumber = 12;
        System.out.println(testNumber + " 是偶数: " + isEven.test(testNumber));
        System.out.println(testNumber + " 是正数: " + isPositive.test(testNumber));
        System.out.println(testNumber + " 大于10: " + isGreaterThan10.test(testNumber));
        
        // 2. 字符串判断Predicate
        Predicate<String> isEmpty = String::isEmpty;
        Predicate<String> containsJava = str -> str.toLowerCase().contains("java");
        Predicate<String> startsWithHello = str -> str.startsWith("Hello");
        
        List<String> testStrings = Arrays.asList("", "Hello World", "Java Programming", "Python");
        
        for (String str : testStrings) {
            System.out.println("\"" + str + "\":");
            System.out.println("  是空字符串: " + isEmpty.test(str));
            System.out.println("  包含'java': " + containsJava.test(str));
            System.out.println("  以'Hello'开头: " + startsWithHello.test(str));
            System.out.println();
        }
        
        // 3. 对象判断Predicate
        class Person {
            private String name;
            private int age;
            private String city;
            
            public Person(String name, int age, String city) {
                this.name = name; this.age = age; this.city = city;
            }
            
            public String getName() { return name; }
            public int getAge() { return age; }
            public String getCity() { return city; }
            
            @Override
            public String toString() {
                return String.format("Person{name='%s', age=%d, city='%s'}", name, age, city);
            }
        }
        
        Predicate<Person> isAdult = person -> person.getAge() >= 18;
        Predicate<Person> livesInBeijing = person -> "北京".equals(person.getCity());
        
        List<Person> people = Arrays.asList(
            new Person("张三", 25, "北京"),
            new Person("李四", 17, "上海"),
            new Person("王五", 30, "北京"),
            new Person("赵六", 16, "广州")
        );
        
        System.out.println("人员信息判断:");
        for (Person person : people) {
            System.out.println(person);
            System.out.println("  是成年人: " + isAdult.test(person));
            System.out.println("  住在北京: " + livesInBeijing.test(person));
            System.out.println();
        }
    }

    /**
     * 演示Predicate的逻辑组合操作
     * and(), or(), negate()方法的使用
     */
    public static void predicateLogicalOperationsExamples() {
        System.out.println("=== Predicate逻辑组合示例 ===");
        
        // 定义基础Predicate
        Predicate<Integer> isPositive = num -> num > 0;
        Predicate<Integer> isEven = num -> num % 2 == 0;
        Predicate<Integer> isLessThan100 = num -> num < 100;
        
        // 使用and()组合
        Predicate<Integer> isPositiveEven = isPositive.and(isEven);
        Predicate<Integer> isValidRange = isPositive.and(isLessThan100);
        
        // 使用or()组合
        Predicate<Integer> isZeroOrPositive = num -> num == 0;
        Predicate<Integer> isNonNegative = isZeroOrPositive.or(isPositive);
        
        // 使用negate()取反
        Predicate<Integer> isOdd = isEven.negate();
        Predicate<Integer> isNegative = isPositive.negate();
        
        List<Integer> testNumbers = Arrays.asList(-5, 0, 3, 8, 15, 102);
        
        System.out.println("数字逻辑判断:");
        for (Integer num : testNumbers) {
            System.out.println("数字 " + num + ":");
            System.out.println("  正数且偶数: " + isPositiveEven.test(num));
            System.out.println("  有效范围(0-100): " + isValidRange.test(num));
            System.out.println("  非负数: " + isNonNegative.test(num));
            System.out.println("  奇数: " + isOdd.test(num));
            System.out.println("  负数: " + isNegative.test(num));
            System.out.println();
        }
        
        // 复杂逻辑组合示例
        Predicate<String> isNotEmpty = str -> !str.isEmpty();
        Predicate<String> isLongEnough = str -> str.length() >= 5;
        Predicate<String> containsDigit = str -> str.matches(".*\\d.*");
        
        // 密码强度验证：非空 且 长度>=5 且 包含数字
        Predicate<String> isStrongPassword = isNotEmpty
            .and(isLongEnough)
            .and(containsDigit);
        
        List<String> passwords = Arrays.asList("", "abc", "password", "pass1", "mypassword123");
        
        System.out.println("密码强度验证:");
        for (String password : passwords) {
            System.out.println("\"" + password + "\" 是强密码: " + isStrongPassword.test(password));
        }
    }

    /**
     * 演示BiPredicate接口的使用
     * BiPredicate<T, U> - 接受两个参数T和U，返回boolean结果
     */
    public static void biPredicateExamples() {
        System.out.println("\n=== BiPredicate示例 ===");
        
        // 1. 基础数学比较BiPredicate
        BiPredicate<Integer, Integer> isGreater = (a, b) -> a > b;
        BiPredicate<Integer, Integer> isEqual = (a, b) -> a.equals(b);
        BiPredicate<Integer, Integer> isSumEven = (a, b) -> (a + b) % 2 == 0;
        
        System.out.println("数学比较:");
        System.out.println("10 > 5: " + isGreater.test(10, 5));
        System.out.println("5 == 5: " + isEqual.test(5, 5));
        System.out.println("3 + 7 是偶数: " + isSumEven.test(3, 7));
        
        // 2. 字符串比较BiPredicate
        BiPredicate<String, String> startsWith = (str, prefix) -> str.startsWith(prefix);
        BiPredicate<String, String> contains = (str, substring) -> str.contains(substring);
        BiPredicate<String, String> sameLength = (str1, str2) -> str1.length() == str2.length();
        
        System.out.println("\n字符串比较:");
        System.out.println("'Hello World' 以 'Hello' 开头: " + startsWith.test("Hello World", "Hello"));
        System.out.println("'Java Programming' 包含 'gram': " + contains.test("Java Programming", "gram"));
        System.out.println("'Java' 和 'Code' 长度相同: " + sameLength.test("Java", "Code"));
        
        // 3. 对象关系判断BiPredicate
        class Student {
            private String name;
            private int grade;
            private String subject;
            
            public Student(String name, int grade, String subject) {
                this.name = name; this.grade = grade; this.subject = subject;
            }
            
            public String getName() { return name; }
            public int getGrade() { return grade; }
            public String getSubject() { return subject; }
            
            @Override
            public String toString() {
                return String.format("Student{name='%s', grade=%d, subject='%s'}", name, grade, subject);
            }
        }
        
        BiPredicate<Student, Student> sameSubject = (s1, s2) -> s1.getSubject().equals(s2.getSubject());
        BiPredicate<Student, Student> betterGrade = (s1, s2) -> s1.getGrade() > s2.getGrade();
        BiPredicate<Student, Integer> passedGrade = (student, passingGrade) -> student.getGrade() >= passingGrade;
        
        Student student1 = new Student("张三", 85, "数学");
        Student student2 = new Student("李四", 92, "数学");
        Student student3 = new Student("王五", 78, "英语");
        
        System.out.println("\n学生比较:");
        System.out.println(student1.getName() + " 和 " + student2.getName() + " 同科目: " + 
            sameSubject.test(student1, student2));
        System.out.println(student2.getName() + " 成绩比 " + student1.getName() + " 好: " + 
            betterGrade.test(student2, student1));
        System.out.println(student3.getName() + " 及格(>=80): " + passedGrade.test(student3, 80));
        
        // 4. Map键值判断BiPredicate
        Map<String, Integer> scores = Map.of("语文", 85, "数学", 92, "英语", 78, "物理", 88);
        
        BiPredicate<String, Integer> subjectScoreMatch = (subject, expectedScore) -> 
            scores.getOrDefault(subject, 0) >= expectedScore;
        
        System.out.println("\n成绩查询:");
        System.out.println("数学成绩 >= 90: " + subjectScoreMatch.test("数学", 90));
        System.out.println("英语成绩 >= 80: " + subjectScoreMatch.test("英语", 80));
        System.out.println("化学成绩 >= 60: " + subjectScoreMatch.test("化学", 60));
    }

    /**
     * 演示原始类型特化的Predicate接口
     * 避免装箱拆箱，提高性能
     */
    public static void primitivePredicateExamples() {
        System.out.println("\n=== 原始类型Predicate示例 ===");
        
        // 1. IntPredicate - 处理int值
        IntPredicate isEvenInt = num -> num % 2 == 0;
        IntPredicate isPositiveInt = num -> num > 0;
        IntPredicate isPrime = num -> {
            if (num < 2) return false;
            for (int i = 2; i <= Math.sqrt(num); i++) {
                if (num % i == 0) return false;
            }
            return true;
        };
        
        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12};
        
        System.out.println("整数判断:");
        for (int num : numbers) {
            System.out.println(num + ": 偶数=" + isEvenInt.test(num) + 
                             ", 正数=" + isPositiveInt.test(num) + 
                             ", 质数=" + isPrime.test(num));
        }
        
        // 2. LongPredicate - 处理long值
        LongPredicate isLargeNumber = num -> num > 1000000L;
        LongPredicate isTimestamp = num -> num > 1000000000000L; // 大于某个时间戳
        
        long[] longNumbers = {999999L, 1000001L, 1609459200000L}; // 包含时间戳
        
        System.out.println("\n长整数判断:");
        for (long num : longNumbers) {
            System.out.println(num + ": 大数=" + isLargeNumber.test(num) + 
                             ", 时间戳=" + isTimestamp.test(num));
        }
        
        // 3. DoublePredicate - 处理double值
        DoublePredicate isPositiveDouble = num -> num > 0.0;
        DoublePredicate isInteger = num -> num == Math.floor(num);
        DoublePredicate isInRange = num -> num >= 0.0 && num <= 1.0;
        
        double[] doubleNumbers = {-1.5, 0.0, 0.5, 1.0, 2.7, 5.0};
        
        System.out.println("\n双精度浮点数判断:");
        for (double num : doubleNumbers) {
            System.out.println(num + ": 正数=" + isPositiveDouble.test(num) + 
                             ", 整数=" + isInteger.test(num) + 
                             ", 在[0,1]范围=" + isInRange.test(num));
        }
        
        // 4. 性能对比示例
        System.out.println("\n性能对比示例:");
        
        // 使用Predicate<Integer> (会有装箱)
        Predicate<Integer> boxedPredicate = num -> num % 2 == 0;
        
        // 使用IntPredicate (无装箱)
        IntPredicate primitivePredicate = num -> num % 2 == 0;
        
        // 模拟性能测试
        int testValue = 42;
        System.out.println("装箱版本测试: " + boxedPredicate.test(testValue));
        System.out.println("原始类型版本测试: " + primitivePredicate.test(testValue));
        System.out.println("原始类型版本避免了装箱拆箱，性能更好");
    }

    /**
     * 演示Predicate与Stream API的结合使用
     */
    public static void predicateWithStreamExamples() {
        System.out.println("\n=== Predicate与Stream结合示例 ===");
        
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 15, 20);
        
        // 1. 基础过滤操作
        Predicate<Integer> isEven = num -> num % 2 == 0;
        Predicate<Integer> isGreaterThan5 = num -> num > 5;
        
        List<Integer> evenNumbers = numbers.stream()
            .filter(isEven)
            .collect(Collectors.toList());
        System.out.println("偶数: " + evenNumbers);
        
        List<Integer> largeNumbers = numbers.stream()
            .filter(isGreaterThan5)
            .collect(Collectors.toList());
        System.out.println("大于5的数: " + largeNumbers);
        
        // 2. 组合Predicate过滤
        List<Integer> evenAndLarge = numbers.stream()
            .filter(isEven.and(isGreaterThan5))
            .collect(Collectors.toList());
        System.out.println("偶数且大于5: " + evenAndLarge);
        
        List<Integer> oddOrSmall = numbers.stream()
            .filter(isEven.negate().or(isGreaterThan5.negate()))
            .collect(Collectors.toList());
        System.out.println("奇数或不大于5: " + oddOrSmall);
        
        // 3. 复杂对象过滤
        class Product {
            private String name;
            private double price;
            private String category;
            private boolean inStock;
            
            public Product(String name, double price, String category, boolean inStock) {
                this.name = name; this.price = price; this.category = category; this.inStock = inStock;
            }
            
            public String getName() { return name; }
            public double getPrice() { return price; }
            public String getCategory() { return category; }
            public boolean isInStock() { return inStock; }
            
            @Override
            public String toString() {
                return String.format("Product{name='%s', price=%.2f, category='%s', inStock=%s}", 
                    name, price, category, inStock);
            }
        }
        
        List<Product> products = Arrays.asList(
            new Product("笔记本电脑", 5999.99, "电子产品", true),
            new Product("鼠标", 99.99, "电子产品", false),
            new Product("书籍", 29.99, "图书", true),
            new Product("手机", 3999.99, "电子产品", true),
            new Product("耳机", 299.99, "电子产品", true)
        );
        
        Predicate<Product> isElectronics = product -> "电子产品".equals(product.getCategory());
        Predicate<Product> isAffordable = product -> product.getPrice() < 1000;
        Predicate<Product> isAvailable = Product::isInStock;
        
        System.out.println("\n商品过滤示例:");
        
        // 电子产品
        List<Product> electronics = products.stream()
            .filter(isElectronics)
            .collect(Collectors.toList());
        System.out.println("电子产品:");
        electronics.forEach(System.out::println);
        
        // 便宜且有库存的商品
        List<Product> affordableInStock = products.stream()
            .filter(isAffordable.and(isAvailable))
            .collect(Collectors.toList());
        System.out.println("\n便宜且有库存的商品:");
        affordableInStock.forEach(System.out::println);
        
        // 4. 使用anyMatch, allMatch, noneMatch
        boolean hasExpensiveItem = products.stream()
            .anyMatch(product -> product.getPrice() > 5000);
        System.out.println("\n是否有昂贵商品(>5000): " + hasExpensiveItem);
        
        boolean allInStock = products.stream()
            .allMatch(Product::isInStock);
        System.out.println("所有商品都有库存: " + allInStock);
        
        boolean noOutOfStockElectronics = products.stream()
            .filter(isElectronics)
            .noneMatch(product -> !product.isInStock());
        System.out.println("电子产品都有库存: " + noOutOfStockElectronics);
        
        // 5. 分组和统计
        Map<Boolean, List<Product>> groupedByPrice = products.stream()
            .collect(Collectors.partitioningBy(isAffordable));
        
        System.out.println("\n按价格分组:");
        System.out.println("便宜商品: " + groupedByPrice.get(true).size() + " 件");
        System.out.println("昂贵商品: " + groupedByPrice.get(false).size() + " 件");
    }

    /**
     * 演示Predicate的实际应用场景
     */
    public static void practicalPredicateExamples() {
        System.out.println("\n=== Predicate实际应用示例 ===");
        
        // 1. 数据验证器
        class ValidationRule<T> {
            private final String ruleName;
            private final Predicate<T> predicate;
            private final String errorMessage;
            
            public ValidationRule(String ruleName, Predicate<T> predicate, String errorMessage) {
                this.ruleName = ruleName;
                this.predicate = predicate;
                this.errorMessage = errorMessage;
            }
            
            public boolean validate(T value) {
                return predicate.test(value);
            }
            
            public String getRuleName() { return ruleName; }
            public String getErrorMessage() { return errorMessage; }
        }
        
        class Validator<T> {
            private final List<ValidationRule<T>> rules = new ArrayList<>();
            
            public Validator<T> addRule(String name, Predicate<T> predicate, String errorMessage) {
                rules.add(new ValidationRule<>(name, predicate, errorMessage));
                return this;
            }
            
            public List<String> validate(T value) {
                List<String> errors = new ArrayList<>();
                for (ValidationRule<T> rule : rules) {
                    if (!rule.validate(value)) {
                        errors.add(rule.getErrorMessage());
                    }
                }
                return errors;
            }
        }
        
        // 用户信息验证示例
        class User {
            private String username;
            private String email;
            private int age;
            
            public User(String username, String email, int age) {
                this.username = username; this.email = email; this.age = age;
            }
            
            public String getUsername() { return username; }
            public String getEmail() { return email; }
            public int getAge() { return age; }
        }
        
        Validator<User> userValidator = new Validator<User>()
            .addRule("用户名长度", user -> user.getUsername() != null && user.getUsername().length() >= 3, 
                    "用户名长度至少3个字符")
            .addRule("邮箱格式", user -> user.getEmail() != null && user.getEmail().contains("@"), 
                    "邮箱格式不正确")
            .addRule("年龄范围", user -> user.getAge() >= 18 && user.getAge() <= 120, 
                    "年龄必须在18-120之间");
        
        List<User> testUsers = Arrays.asList(
            new User("张三", "zhang@example.com", 25),
            new User("李", "invalid-email", 30),
            new User("王五", "wang@example.com", 15)
        );
        
        System.out.println("用户验证结果:");
        for (User user : testUsers) {
            List<String> errors = userValidator.validate(user);
            System.out.println("用户: " + user.getUsername());
            if (errors.isEmpty()) {
                System.out.println("  验证通过");
            } else {
                System.out.println("  验证失败:");
                errors.forEach(error -> System.out.println("    - " + error));
            }
            System.out.println();
        }
        
        // 2. 权限检查系统
        enum Permission { READ, WRITE, DELETE, ADMIN }
        
        class Role {
            private String name;
            private Set<Permission> permissions;
            
            public Role(String name, Permission... permissions) {
                this.name = name;
                this.permissions = EnumSet.of(permissions[0], permissions);
            }
            
            public String getName() { return name; }
            public Set<Permission> getPermissions() { return permissions; }
        }
        
        class UserAccount {
            private String username;
            private Set<Role> roles;
            
            public UserAccount(String username, Role... roles) {
                this.username = username;
                this.roles = new HashSet<>(Arrays.asList(roles));
            }
            
            public String getUsername() { return username; }
            public Set<Role> getRoles() { return roles; }
        }
        
        // 权限检查Predicate
        BiPredicate<UserAccount, Permission> hasPermission = (user, permission) ->
            user.getRoles().stream()
                .flatMap(role -> role.getPermissions().stream())
                .anyMatch(p -> p == permission);
        
        Predicate<UserAccount> isAdmin = user -> hasPermission.test(user, Permission.ADMIN);
        Predicate<UserAccount> canWrite = user -> hasPermission.test(user, Permission.WRITE);
        Predicate<UserAccount> canDelete = user -> hasPermission.test(user, Permission.DELETE);
        
        // 创建角色和用户
        Role viewerRole = new Role("查看者", Permission.READ);
        Role editorRole = new Role("编辑者", Permission.READ, Permission.WRITE);
        Role adminRole = new Role("管理员", Permission.READ, Permission.WRITE, Permission.DELETE, Permission.ADMIN);
        
        List<UserAccount> users = Arrays.asList(
            new UserAccount("普通用户", viewerRole),
            new UserAccount("编辑用户", editorRole),
            new UserAccount("管理员用户", adminRole),
            new UserAccount("混合权限用户", viewerRole, editorRole)
        );
        
        System.out.println("权限检查结果:");
        for (UserAccount user : users) {
            System.out.println("用户: " + user.getUsername());
            System.out.println("  是管理员: " + isAdmin.test(user));
            System.out.println("  可写入: " + canWrite.test(user));
            System.out.println("  可删除: " + canDelete.test(user));
            System.out.println();
        }
        
        // 3. 动态过滤器
        class DynamicFilter<T> {
            private final List<Predicate<T>> filters = new ArrayList<>();
            
            public DynamicFilter<T> addFilter(Predicate<T> filter) {
                filters.add(filter);
                return this;
            }
            
            public List<T> filter(List<T> items) {
                Predicate<T> combinedFilter = filters.stream()
                    .reduce(Predicate::and)
                    .orElse(item -> true);
                
                return items.stream()
                    .filter(combinedFilter)
                    .collect(Collectors.toList());
            }
            
            public void clearFilters() {
                filters.clear();
            }
        }
        
        // 商品动态过滤示例
        class SimpleProduct {
            private String name;
            private double price;
            private String brand;
            
            public SimpleProduct(String name, double price, String brand) {
                this.name = name; this.price = price; this.brand = brand;
            }
            
            public String getName() { return name; }
            public double getPrice() { return price; }
            public String getBrand() { return brand; }
            
            @Override
            public String toString() {
                return String.format("%s (%.2f, %s)", name, price, brand);
            }
        }
        
        List<SimpleProduct> allProducts = Arrays.asList(
            new SimpleProduct("iPhone", 999.99, "Apple"),
            new SimpleProduct("Galaxy", 899.99, "Samsung"),
            new SimpleProduct("MacBook", 1299.99, "Apple"),
            new SimpleProduct("ThinkPad", 799.99, "Lenovo"),
            new SimpleProduct("iPad", 599.99, "Apple")
        );
        
        DynamicFilter<SimpleProduct> productFilter = new DynamicFilter<>();
        
        System.out.println("动态过滤示例:");
        System.out.println("所有商品: " + allProducts.size() + " 件");
        
        // 添加价格过滤器
        productFilter.addFilter(product -> product.getPrice() < 1000);
        List<SimpleProduct> filtered1 = productFilter.filter(allProducts);
        System.out.println("价格<1000: " + filtered1.size() + " 件");
        
        // 添加品牌过滤器
        productFilter.addFilter(product -> "Apple".equals(product.getBrand()));
        List<SimpleProduct> filtered2 = productFilter.filter(allProducts);
        System.out.println("价格<1000且是Apple: " + filtered2.size() + " 件");
        filtered2.forEach(product -> System.out.println("  " + product));
    }

    /**
     * 主方法 - 运行所有Predicate示例
     */
    public static void runAllExamples() {
        System.out.println("Predicate函数式接口完整示例\n");
        
        basicPredicateExamples();
        predicateLogicalOperationsExamples();
        biPredicateExamples();
        primitivePredicateExamples();
        predicateWithStreamExamples();
        practicalPredicateExamples();
        
        System.out.println("\n=== Predicate示例演示完成 ===");
    }
}
