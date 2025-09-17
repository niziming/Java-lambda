package com.lambda.demo;

import com.lambda.demo.consumer.ConsumerExamples;
import com.lambda.demo.supplier.SupplierExamples;
import com.lambda.demo.function.FunctionExamples;
import com.lambda.demo.predicate.PredicateExamples;
import com.lambda.demo.stream.StreamExamples;
import com.lambda.demo.optional.OptionalExamples;
import com.lambda.demo.concurrent.ConcurrentExamples;
import com.lambda.demo.methodreference.MethodReferenceExamples;
import com.lambda.demo.advanced.AdvancedLambdaExamples;

import java.util.*;

/**
 * Java Lambda表达式和函数式编程示例主程序
 * 
 * 这个类提供了一个统一的入口来运行所有Lambda表达式和函数式编程示例。
 * 用户可以选择运行所有示例，或者运行特定类型的示例。
 * 
 * 使用方法：
 * 1. 运行所有示例: java LambdaDemoRunner
 * 2. 运行特定示例: java LambdaDemoRunner consumer function stream
 * 3. 查看帮助: java LambdaDemoRunner help
 * 
 * 支持的示例类型：
 * - consumer: Consumer系列函数式接口示例
 * - supplier: Supplier系列函数式接口示例  
 * - function: Function系列函数式接口示例
 * - predicate: Predicate系列函数式接口示例
 * - stream: Stream API与Lambda结合示例
 * - optional: Optional与Lambda结合示例
 * - concurrent: 并发编程与Lambda结合示例
 * - methodreference: 方法引用示例
 * - advanced: Lambda表达式高级用法示例
 */
public class LambdaDemoRunner {
    
    /**
     * 示例模块映射表
     */
    private static final Map<String, DemoModule> DEMO_MODULES = new LinkedHashMap<>();
    
    static {
        DEMO_MODULES.put("consumer", new DemoModule(
            "Consumer函数式接口", 
            "演示Consumer、BiConsumer等消费型接口的使用",
            ConsumerExamples::runAllExamples
        ));
        
        DEMO_MODULES.put("supplier", new DemoModule(
            "Supplier函数式接口", 
            "演示Supplier及其变体的供给型接口使用",
            SupplierExamples::runAllExamples
        ));
        
        DEMO_MODULES.put("function", new DemoModule(
            "Function函数式接口", 
            "演示Function、BiFunction、UnaryOperator、BinaryOperator等转换型接口",
            FunctionExamples::runAllExamples
        ));
        
        DEMO_MODULES.put("predicate", new DemoModule(
            "Predicate函数式接口", 
            "演示Predicate、BiPredicate等断言型接口的使用",
            PredicateExamples::runAllExamples
        ));
        
        DEMO_MODULES.put("stream", new DemoModule(
            "Stream API与Lambda", 
            "演示Stream API与Lambda表达式的结合使用",
            StreamExamples::runAllExamples
        ));
        
        DEMO_MODULES.put("optional", new DemoModule(
            "Optional与Lambda", 
            "演示Optional容器类与Lambda表达式的函数式编程",
            OptionalExamples::runAllExamples
        ));
        
        DEMO_MODULES.put("concurrent", new DemoModule(
            "并发编程与Lambda", 
            "演示CompletableFuture、并行Stream等并发编程技术",
            ConcurrentExamples::runAllExamples
        ));
        
        DEMO_MODULES.put("methodreference", new DemoModule(
            "方法引用", 
            "演示静态方法引用、实例方法引用、构造器引用等各种形式",
            MethodReferenceExamples::runAllExamples
        ));
        
        DEMO_MODULES.put("advanced", new DemoModule(
            "Lambda高级用法", 
            "演示高阶函数、函数组合、闭包、柯里化等高级概念",
            AdvancedLambdaExamples::runAllExamples
        ));
    }
    
    /**
     * 主入口方法
     * 
     * @param args 命令行参数，指定要运行的示例模块
     */
    public static void main(String[] args) {
        printWelcomeMessage();
        
        if (args.length == 0) {
            // 无参数时运行所有示例
            runAllDemos();
        } else if (args.length == 1 && "help".equalsIgnoreCase(args[0])) {
            // 显示帮助信息
            printHelp();
        } else {
            // 运行指定的示例模块
            runSpecificDemos(args);
        }
        
        printGoodbyeMessage();
    }
    
    /**
     * 打印欢迎信息
     */
    private static void printWelcomeMessage() {
        System.out.println("╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║              Java Lambda表达式和函数式编程完整示例             ║");
        System.out.println("║                                                                ║");
        System.out.println("║  本项目包含Java中所有Lambda表达式和函数式编程的详细示例        ║");
        System.out.println("║  所有示例都包含详细的中文注释，适合学习和参考                  ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝");
        System.out.println();
    }
    
    /**
     * 打印结束信息
     */
    private static void printGoodbyeMessage() {
        System.out.println();
        System.out.println("╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║                        示例演示完成                           ║");
        System.out.println("║                                                                ║");
        System.out.println("║  感谢使用Java Lambda表达式示例程序！                          ║");
        System.out.println("║  希望这些示例能帮助您更好地理解函数式编程                      ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝");
    }
    
    /**
     * 运行所有示例模块
     */
    private static void runAllDemos() {
        System.out.println("🚀 开始运行所有Lambda表达式示例...\n");
        
        int totalModules = DEMO_MODULES.size();
        int currentModule = 1;
        
        for (Map.Entry<String, DemoModule> entry : DEMO_MODULES.entrySet()) {
            String moduleName = entry.getKey();
            DemoModule module = entry.getValue();
            
            System.out.println(String.format("📦 [%d/%d] 正在运行 %s 示例...", 
                currentModule, totalModules, module.getTitle()));
            System.out.println("   " + module.getDescription());
            System.out.println("   " + "=".repeat(80));
            
            long startTime = System.currentTimeMillis();
            
            try {
                module.getRunnable().run();
                long endTime = System.currentTimeMillis();
                System.out.println("   ✅ " + module.getTitle() + " 示例完成 (耗时: " + 
                    (endTime - startTime) + "ms)");
            } catch (Exception e) {
                System.err.println("   ❌ " + module.getTitle() + " 示例运行失败: " + e.getMessage());
                e.printStackTrace();
            }
            
            System.out.println();
            currentModule++;
            
            // 添加模块间的分隔
            if (currentModule <= totalModules) {
                System.out.println("⏳ 准备运行下一个模块...\n");
                try {
                    Thread.sleep(1000); // 短暂暂停，便于阅读
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
        
        System.out.println("🎉 所有示例模块运行完成！");
    }
    
    /**
     * 运行指定的示例模块
     * 
     * @param moduleNames 要运行的模块名称数组
     */
    private static void runSpecificDemos(String[] moduleNames) {
        List<String> validModules = new ArrayList<>();
        List<String> invalidModules = new ArrayList<>();
        
        // 验证模块名称
        for (String moduleName : moduleNames) {
            String lowerModuleName = moduleName.toLowerCase();
            if (DEMO_MODULES.containsKey(lowerModuleName)) {
                validModules.add(lowerModuleName);
            } else {
                invalidModules.add(moduleName);
            }
        }
        
        // 显示无效模块
        if (!invalidModules.isEmpty()) {
            System.out.println("⚠️  无效的模块名称: " + String.join(", ", invalidModules));
            System.out.println("   请使用 'help' 参数查看可用的模块列表");
            System.out.println();
        }
        
        // 运行有效模块
        if (!validModules.isEmpty()) {
            System.out.println("🚀 开始运行指定的示例模块...\n");
            
            for (int i = 0; i < validModules.size(); i++) {
                String moduleName = validModules.get(i);
                DemoModule module = DEMO_MODULES.get(moduleName);
                
                System.out.println(String.format("📦 [%d/%d] 正在运行 %s 示例...", 
                    i + 1, validModules.size(), module.getTitle()));
                System.out.println("   " + module.getDescription());
                System.out.println("   " + "=".repeat(80));
                
                long startTime = System.currentTimeMillis();
                
                try {
                    module.getRunnable().run();
                    long endTime = System.currentTimeMillis();
                    System.out.println("   ✅ " + module.getTitle() + " 示例完成 (耗时: " + 
                        (endTime - startTime) + "ms)");
                } catch (Exception e) {
                    System.err.println("   ❌ " + module.getTitle() + " 示例运行失败: " + e.getMessage());
                    e.printStackTrace();
                }
                
                System.out.println();
                
                // 添加模块间的分隔
                if (i < validModules.size() - 1) {
                    System.out.println("⏳ 准备运行下一个模块...\n");
                    try {
                        Thread.sleep(500);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
            
            System.out.println("🎉 指定示例模块运行完成！");
        }
        
        if (validModules.isEmpty() && !invalidModules.isEmpty()) {
            System.out.println("❌ 没有找到有效的模块，程序退出");
        }
    }
    
    /**
     * 打印帮助信息
     */
    private static void printHelp() {
        System.out.println("📖 Java Lambda表达式示例程序使用帮助\n");
        
        System.out.println("用法:");
        System.out.println("  java " + LambdaDemoRunner.class.getSimpleName() + " [模块名...]");
        System.out.println("  mvn exec:java                                    # 运行所有示例");
        System.out.println("  mvn exec:java -Dexec.args=\"help\"                # 显示帮助");
        System.out.println("  mvn exec:java -Dexec.args=\"consumer function\"  # 运行指定模块");
        System.out.println();
        
        System.out.println("可用的示例模块:");
        System.out.println("  " + "─".repeat(70));
        
        for (Map.Entry<String, DemoModule> entry : DEMO_MODULES.entrySet()) {
            String key = entry.getKey();
            DemoModule module = entry.getValue();
            System.out.printf("  %-15s │ %s%n", key, module.getTitle());
            System.out.printf("  %-15s │ %s%n", "", module.getDescription());
            System.out.println("  " + "─".repeat(70));
        }
        
        System.out.println();
        System.out.println("示例:");
        System.out.println("  # 运行所有示例");
        System.out.println("  mvn exec:java");
        System.out.println();
        System.out.println("  # 只运行Consumer和Function示例");
        System.out.println("  mvn exec:java -Dexec.args=\"consumer function\"");
        System.out.println();
        System.out.println("  # 运行Stream和并发编程示例");
        System.out.println("  mvn exec:java -Dexec.args=\"stream concurrent\"");
        System.out.println();
        
        System.out.println("💡 提示:");
        System.out.println("  • 模块名称不区分大小写");
        System.out.println("  • 可以同时指定多个模块名称");
        System.out.println("  • 建议按顺序学习：consumer → supplier → function → predicate → stream → optional → concurrent → methodreference → advanced");
    }
    
    /**
     * 示例模块内部类
     */
    private static class DemoModule {
        private final String title;
        private final String description;
        private final Runnable runnable;
        
        public DemoModule(String title, String description, Runnable runnable) {
            this.title = title;
            this.description = description;
            this.runnable = runnable;
        }
        
        public String getTitle() { return title; }
        public String getDescription() { return description; }
        public Runnable getRunnable() { return runnable; }
    }
}