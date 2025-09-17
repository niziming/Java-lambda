package com.lambda.demo.advanced;

import com.lambda.demo.annotations.LambdaExample;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Lambda表达式高级用法示例
 * 包括高阶函数、函数组合、闭包、柯里化、局部函数等高级概念
 */
@LambdaExample(type = "Advanced", description = "Lambda表达式高级用法和函数式编程技巧")
public class AdvancedLambdaExamples {

    /**
     * 演示高阶函数的使用
     * 高阶函数：接受函数作为参数或返回函数的函数
     */
    public static void higherOrderFunctionExamples() {
        System.out.println("=== 高阶函数示例 ===");
        
        // 1. 接受函数作为参数的高阶函数
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        
        // 通用的列表处理函数
        Function<List<Integer>, Function<Predicate<Integer>, List<Integer>>> filterBy = 
            list -> predicate -> list.stream()
                .filter(predicate)
                .collect(Collectors.toList());
        
        List<Integer> evenNumbers = filterBy.apply(numbers).apply(n -> n % 2 == 0);
        List<Integer> largeNumbers = filterBy.apply(numbers).apply(n -> n > 5);
        
        System.out.println("原数字: " + numbers);
        System.out.println("偶数: " + evenNumbers);
        System.out.println("大于5的数: " + largeNumbers);
        
        // 2. 返回函数的高阶函数
        Function<String, Function<String, String>> createFormatter = prefix -> 
            content -> prefix + ": " + content;
        
        Function<String, String> infoFormatter = createFormatter.apply("INFO");
        Function<String, String> errorFormatter = createFormatter.apply("ERROR");
        
        System.out.println(infoFormatter.apply("应用启动成功"));
        System.out.println(errorFormatter.apply("数据库连接失败"));
        
        // 3. 函数作为返回值的工厂方法
        Function<Integer, Function<Integer, Integer>> powerFactory = exponent -> 
            base -> (int) Math.pow(base, exponent);
        
        Function<Integer, Integer> square = powerFactory.apply(2);
        Function<Integer, Integer> cube = powerFactory.apply(3);
        
        System.out.println("5的平方: " + square.apply(5));
        System.out.println("3的立方: " + cube.apply(3));
        
        // 4. 组合多个函数的高阶函数
        Function<Function<Integer, Integer>, Function<Function<Integer, Integer>, Function<Integer, Integer>>> compose = 
            f1 -> f2 -> x -> f1.apply(f2.apply(x));
        
        Function<Integer, Integer> addOne = x -> x + 1;
        Function<Integer, Integer> multiplyByTwo = x -> x * 2;
        
        Function<Integer, Integer> addOneThenMultiplyByTwo = compose.apply(multiplyByTwo).apply(addOne);
        
        System.out.println("5 先加1再乘2: " + addOneThenMultiplyByTwo.apply(5));
    }

    /**
     * 演示函数组合
     */
    public static void functionCompositionExamples() {
        System.out.println("\n=== 函数组合示例 ===");
        
        // 1. 基础函数组合
        Function<String, String> trim = String::trim;
        Function<String, String> upperCase = String::toUpperCase;
        Function<String, String> addBrackets = s -> "[" + s + "]";
        
        // 使用andThen组合
        Function<String, String> pipeline1 = trim
            .andThen(upperCase)
            .andThen(addBrackets);
        
        // 使用compose组合（逆序）
        Function<String, String> pipeline2 = addBrackets
            .compose(upperCase)
            .compose(trim);
        
        String input = "  hello world  ";
        System.out.println("原字符串: \"" + input + "\"");
        System.out.println("andThen结果: " + pipeline1.apply(input));
        System.out.println("compose结果: " + pipeline2.apply(input));
        
        // 2. 数学函数组合
        Function<Double, Double> sqrt = Math::sqrt;
        Function<Double, Double> square = x -> x * x;
        Function<Double, Double> addTen = x -> x + 10;
        
        Function<Double, Double> mathPipeline = addTen
            .andThen(square)
            .andThen(sqrt);
        
        double value = 6.0;
        System.out.println(value + " -> 加10 -> 平方 -> 开方 = " + mathPipeline.apply(value));
        
        // 3. 条件函数组合
        Function<Integer, Function<Integer, Integer>> conditionalCompose = condition -> 
            condition > 0 ? (x -> x * 2) : (x -> x / 2);
        
        Function<Integer, Integer> positiveTransform = conditionalCompose.apply(1);
        Function<Integer, Integer> negativeTransform = conditionalCompose.apply(-1);
        
        System.out.println("8的正向转换: " + positiveTransform.apply(8));
        System.out.println("8的负向转换: " + negativeTransform.apply(8));
        
        // 4. 多参数函数组合
        BiFunction<Integer, Integer, Integer> add = Integer::sum;
        BiFunction<Integer, Integer, Integer> multiply = (a, b) -> a * b;
        
        Function<Integer, Function<Integer, Integer>> curriedAdd = a -> b -> add.apply(a, b);
        Function<Integer, Function<Integer, Integer>> curriedMultiply = a -> b -> multiply.apply(a, b);
        
        Function<Integer, Integer> addFive = curriedAdd.apply(5);
        Function<Integer, Integer> multiplyByThree = curriedMultiply.apply(3);
        
        Function<Integer, Integer> addFiveThenMultiplyByThree = addFive.andThen(multiplyByThree);
        
        System.out.println("10 先加5再乘3: " + addFiveThenMultiplyByThree.apply(10));
    }

    /**
     * 演示闭包的概念和使用
     */
    public static void closureExamples() {
        System.out.println("\n=== 闭包示例 ===");
        
        // 1. 基础闭包
        int baseValue = 10; // 外部变量
        
        Function<Integer, Integer> addBase = x -> x + baseValue; // 闭包捕获baseValue
        
        System.out.println("闭包计算: 5 + " + baseValue + " = " + addBase.apply(5));
        
        // 2. 闭包工厂
        Function<Integer, Function<Integer, Integer>> createAdder = base -> 
            x -> x + base; // 内部函数捕获参数base
        
        Function<Integer, Integer> add10 = createAdder.apply(10);
        Function<Integer, Integer> add20 = createAdder.apply(20);
        
        System.out.println("add10(5) = " + add10.apply(5));
        System.out.println("add20(5) = " + add20.apply(5));
        
        // 3. 状态保持的闭包
        class Counter {
            private int count = 0;
            
            public Supplier<Integer> getIncrementer() {
                return () -> ++count; // 闭包捕获实例变量
            }
            
            public Supplier<Integer> getDecrementer() {
                return () -> --count;
            }
            
            public Supplier<Integer> getCurrentCount() {
                return () -> count;
            }
        }
        
        Counter counter = new Counter();
        Supplier<Integer> increment = counter.getIncrementer();
        Supplier<Integer> decrement = counter.getDecrementer();
        Supplier<Integer> current = counter.getCurrentCount();
        
        System.out.println("当前计数: " + current.get());
        System.out.println("递增后: " + increment.get());
        System.out.println("递增后: " + increment.get());
        System.out.println("递减后: " + decrement.get());
        System.out.println("当前计数: " + current.get());
        
        // 4. 配置闭包
        Map<String, String> config = Map.of(
            "database.url", "jdbc:mysql://localhost:3306/db",
            "cache.size", "1000",
            "timeout", "30"
        );
        
        Function<String, Function<String, String>> createConfigGetter = defaultValue -> 
            key -> config.getOrDefault(key, defaultValue);
        
        Function<String, String> getWithEmptyDefault = createConfigGetter.apply("");
        Function<String, String> getWithUnknownDefault = createConfigGetter.apply("UNKNOWN");
        
        System.out.println("数据库URL: " + getWithEmptyDefault.apply("database.url"));
        System.out.println("不存在的配置: " + getWithUnknownDefault.apply("nonexistent.key"));
    }

    /**
     * 演示柯里化技术
     */
    public static void curryingExamples() {
        System.out.println("\n=== 柯里化示例 ===");
        
        // 1. 基础柯里化
        // 先定义三参数函数接口
        @FunctionalInterface
        interface TriFunction<T, U, V, R> {
            R apply(T t, U u, V v);
        }
        
        // 原始的三参数函数
        TriFunction<Integer, Integer, Integer, Integer> add3Numbers = (a, b, c) -> a + b + c;
        
        // 柯里化版本
        Function<Integer, Function<Integer, Function<Integer, Integer>>> curriedAdd3 = 
            a -> b -> c -> a + b + c;
        
        // 部分应用
        Function<Integer, Function<Integer, Integer>> add10AndSomething = curriedAdd3.apply(10);
        Function<Integer, Integer> add10And20AndSomething = add10AndSomething.apply(20);
        
        System.out.println("柯里化计算: 10 + 20 + 5 = " + add10And20AndSomething.apply(5));
        
        // 2. 字符串格式化的柯里化
        Function<String, Function<Object, String>> curriedFormat = template -> 
            value -> String.format(template, value);
        
        Function<Object, String> percentageFormatter = curriedFormat.apply("%.2f%%");
        Function<Object, String> currencyFormatter = curriedFormat.apply("$%.2f");
        
        double value = 123.456;
        System.out.println("百分比格式: " + percentageFormatter.apply(value));
        System.out.println("货币格式: " + currencyFormatter.apply(value));
        
        // 3. 验证器的柯里化
        BiFunction<String, Predicate<String>, Boolean> validate = (input, predicate) -> predicate.test(input);
        
        Function<Predicate<String>, Function<String, Boolean>> curriedValidate = 
            predicate -> input -> validate.apply(input, predicate);
        
        Function<String, Boolean> emailValidator = curriedValidate.apply(s -> s.contains("@"));
        Function<String, Boolean> lengthValidator = curriedValidate.apply(s -> s.length() >= 5);
        
        List<String> testInputs = Arrays.asList("test@example.com", "short", "validinput", "a@b");
        
        System.out.println("邮箱验证结果:");
        testInputs.forEach(input -> 
            System.out.println("  " + input + ": " + emailValidator.apply(input)));
        
        System.out.println("长度验证结果:");
        testInputs.forEach(input -> 
            System.out.println("  " + input + ": " + lengthValidator.apply(input)));
        
        // 4. 数学运算的柯里化
        Function<Double, Function<Double, Function<Double, Double>>> curriedQuadratic = 
            a -> b -> c -> a * c * c + b * c; // ax² + bx
        
        Function<Double, Function<Double, Double>> parabola = curriedQuadratic.apply(1.0); // a=1
        Function<Double, Double> standardParabola = parabola.apply(0.0); // b=0, so f(x) = x²
        
        System.out.println("抛物线计算:");
        for (int x = 1; x <= 5; x++) {
            System.out.println("  f(" + x + ") = " + standardParabola.apply((double) x));
        }
    }

    /**
     * 演示自定义函数式接口
     */
    public static void customFunctionalInterfaceExamples() {
        System.out.println("\n=== 自定义函数式接口示例 ===");
        
        // 1. 三参数函数接口
        @FunctionalInterface
        interface TriFunction<T, U, V, R> {
            R apply(T t, U u, V v);
            
            // 默认方法
            default <W> TriFunction<T, U, V, W> andThen(Function<R, W> after) {
                return (t, u, v) -> after.apply(apply(t, u, v));
            }
        }
        
        TriFunction<Integer, Integer, Integer, Integer> sum3 = (a, b, c) -> a + b + c;
        TriFunction<Integer, Integer, Integer, String> sum3ToString = sum3.andThen(String::valueOf);
        
        System.out.println("三数相加: " + sum3.apply(1, 2, 3));
        System.out.println("三数相加转字符串: " + sum3ToString.apply(1, 2, 3));
        
        // 2. 可能抛异常的函数接口
        @FunctionalInterface
        interface ThrowingFunction<T, R, E extends Exception> {
            R apply(T t) throws E;
            
            static <T, R, E extends Exception> Function<T, Optional<R>> lifting(ThrowingFunction<T, R, E> f) {
                return t -> {
                    try {
                        return Optional.of(f.apply(t));
                    } catch (Exception e) {
                        return Optional.empty();
                    }
                };
            }
        }
        
        ThrowingFunction<String, Integer, NumberFormatException> parseInt = Integer::parseInt;
        Function<String, Optional<Integer>> safeParseInt = ThrowingFunction.lifting(parseInt);
        
        List<String> numberStrings = Arrays.asList("123", "abc", "456", "xyz");
        
        List<Optional<Integer>> results = numberStrings.stream()
            .map(safeParseInt)
            .collect(Collectors.toList());
        
        System.out.println("安全解析结果: " + results);
        
        // 3. 条件执行接口
        @FunctionalInterface
        interface ConditionalAction<T> {
            void execute(T t);
            
            static <T> ConditionalAction<T> when(Predicate<T> condition, Consumer<T> action) {
                return t -> {
                    if (condition.test(t)) {
                        action.accept(t);
                    }
                };
            }
        }
        
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        
        ConditionalAction<Integer> evenAction = ConditionalAction.when(
            n -> n % 2 == 0,
            n -> System.out.println("偶数: " + n)
        );
        
        ConditionalAction<Integer> largeAction = ConditionalAction.when(
            n -> n > 5,
            n -> System.out.println("大数: " + n)
        );
        
        System.out.println("条件执行示例:");
        numbers.forEach(evenAction::execute);
        numbers.forEach(largeAction::execute);
        
        // 4. 流水线处理接口
        @FunctionalInterface
        interface Pipeline<T> {
            T process(T input);
            
            default Pipeline<T> then(Pipeline<T> next) {
                return input -> next.process(this.process(input));
            }
            
            static <T> Pipeline<T> of(Function<T, T> function) {
                return function::apply;
            }
        }
        
        Pipeline<String> trimPipeline = Pipeline.of(String::trim);
        Pipeline<String> upperCasePipeline = Pipeline.of(String::toUpperCase);
        Pipeline<String> bracketPipeline = Pipeline.of(s -> "[" + s + "]");
        
        Pipeline<String> fullPipeline = trimPipeline
            .then(upperCasePipeline)
            .then(bracketPipeline);
        
        String testString = "  hello world  ";
        System.out.println("管道处理: \"" + testString + "\" -> " + fullPipeline.process(testString));
    }

    /**
     * 演示Lambda表达式的性能优化技巧
     */
    public static void performanceOptimizationExamples() {
        System.out.println("\n=== 性能优化示例 ===");
        
        List<Integer> largeList = IntStream.rangeClosed(1, 1000000)
            .boxed()
            .collect(Collectors.toList());
        
        // 1. 避免重复的Lambda创建
        System.out.println("避免重复Lambda创建:");
        
        // 不好的做法 - 每次都创建新的Lambda
        long start = System.currentTimeMillis();
        long result1 = largeList.stream()
            .filter(n -> n % 2 == 0) // 每次调用都创建新的Lambda
            .count();
        long time1 = System.currentTimeMillis() - start;
        
        // 好的做法 - 重用Lambda
        Predicate<Integer> isEven = n -> n % 2 == 0;
        start = System.currentTimeMillis();
        long result2 = largeList.stream()
            .filter(isEven) // 重用预定义的Lambda
            .count();
        long time2 = System.currentTimeMillis() - start;
        
        System.out.println("重复创建Lambda: " + result1 + ", 耗时: " + time1 + "ms");
        System.out.println("重用Lambda: " + result2 + ", 耗时: " + time2 + "ms");
        
        // 2. 方法引用 vs Lambda表达式
        System.out.println("\n方法引用 vs Lambda表达式:");
        
        start = System.currentTimeMillis();
        List<String> strings1 = largeList.stream()
            .limit(10000)
            .map(n -> n.toString()) // Lambda表达式
            .collect(Collectors.toList());
        time1 = System.currentTimeMillis() - start;
        
        start = System.currentTimeMillis();
        List<String> strings2 = largeList.stream()
            .limit(10000)
            .map(Object::toString) // 方法引用
            .collect(Collectors.toList());
        time2 = System.currentTimeMillis() - start;
        
        System.out.println("Lambda表达式: " + strings1.size() + " 个元素, 耗时: " + time1 + "ms");
        System.out.println("方法引用: " + strings2.size() + " 个元素, 耗时: " + time2 + "ms");
        
        // 3. 惰性求值的利用
        System.out.println("\n惰性求值优化:");
        
        Supplier<String> expensiveComputation = () -> {
            // 模拟昂贵计算
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return "昂贵的计算结果";
        };
        
        // 立即求值
        start = System.currentTimeMillis();
        String eagerResult = expensiveComputation.get();
        boolean eagerCondition = false;
        if (eagerCondition) {
            System.out.println("使用结果: " + eagerResult);
        }
        time1 = System.currentTimeMillis() - start;
        
        // 惰性求值
        start = System.currentTimeMillis();
        boolean lazyCondition = false;
        if (lazyCondition) {
            String lazyResult = expensiveComputation.get();
            System.out.println("使用结果: " + lazyResult);
        }
        time2 = System.currentTimeMillis() - start;
        
        System.out.println("立即求值耗时: " + time1 + "ms");
        System.out.println("惰性求值耗时: " + time2 + "ms");
        
        // 4. 并行流的使用场景
        System.out.println("\n并行流优化:");
        
        // CPU密集型任务适合并行流
        start = System.currentTimeMillis();
        long sum1 = largeList.stream()
            .mapToLong(n -> heavyComputation(n))
            .sum();
        time1 = System.currentTimeMillis() - start;
        
        start = System.currentTimeMillis();
        long sum2 = largeList.parallelStream()
            .mapToLong(n -> heavyComputation(n))
            .sum();
        time2 = System.currentTimeMillis() - start;
        
        System.out.println("顺序流计算: " + sum1 + ", 耗时: " + time1 + "ms");
        System.out.println("并行流计算: " + sum2 + ", 耗时: " + time2 + "ms");
        System.out.println("性能提升: " + String.format("%.2f", (double)time1 / time2) + "倍");
    }
    
    /**
     * 模拟CPU密集型计算
     */
    private static long heavyComputation(int n) {
        long result = 0;
        for (int i = 0; i < 1000; i++) {
            result += n * i;
        }
        return result;
    }

    /**
     * 主方法 - 运行所有高级Lambda示例
     */
    public static void runAllExamples() {
        System.out.println("Lambda表达式高级用法完整示例\n");
        
        higherOrderFunctionExamples();
        functionCompositionExamples();
        closureExamples();
        curryingExamples();
        customFunctionalInterfaceExamples();
        performanceOptimizationExamples();
        
        System.out.println("\n=== Lambda高级用法示例演示完成 ===");
    }
}