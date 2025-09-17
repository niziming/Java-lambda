package com.lambda.demo.concurrent;

import com.lambda.demo.annotations.LambdaExample;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.stream.IntStream;

/**
 * 并发编程与Lambda表达式结合使用的详细示例
 * 展示CompletableFuture、并行Stream、线程池等在函数式编程中的应用
 */
@LambdaExample(type = "Concurrent", description = "并发编程与Lambda表达式的完整应用示例")
public class ConcurrentExamples {

    /**
     * 演示CompletableFuture与Lambda的基础用法
     */
    public static void basicCompletableFutureExamples() {
        System.out.println("=== CompletableFuture基础示例 ===");
        
        // 1. 创建CompletableFuture的几种方式
        // 已完成的Future
        CompletableFuture<String> completed = CompletableFuture.completedFuture("已完成的任务");
        System.out.println("已完成任务结果: " + completed.join());
        
        // 异步执行Supplier
        CompletableFuture<String> asyncSupplier = CompletableFuture.supplyAsync(() -> {
            System.out.println("异步执行线程: " + Thread.currentThread().getName());
            try {
                Thread.sleep(1000); // 模拟耗时操作
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return "异步计算结果";
        });
        
        System.out.println("主线程继续执行: " + Thread.currentThread().getName());
        System.out.println("异步结果: " + asyncSupplier.join());
        
        // 异步执行Runnable
        CompletableFuture<Void> asyncRunnable = CompletableFuture.runAsync(() -> {
            System.out.println("异步执行Runnable: " + Thread.currentThread().getName());
            System.out.println("执行一些副作用操作...");
        });
        
        asyncRunnable.join(); // 等待完成
        
        // 2. 手动完成Future
        CompletableFuture<String> future = new CompletableFuture<>();
        
        // 在另一个线程中完成Future
        CompletableFuture.runAsync(() -> {
            try {
                Thread.sleep(500);
                future.complete("手动完成的结果");
            } catch (InterruptedException e) {
                future.completeExceptionally(e);
            }
        });
        
        System.out.println("手动完成结果: " + future.join());
        
        // 3. 异常处理
        CompletableFuture<String> failingFuture = CompletableFuture.supplyAsync(() -> {
            if (Math.random() > 0.5) {
                throw new RuntimeException("随机异常");
            }
            return "成功结果";
        }).exceptionally(throwable -> {
            System.out.println("捕获异常: " + throwable.getMessage());
            return "异常时的默认值";
        });
        
        System.out.println("异常处理结果: " + failingFuture.join());
    }

    /**
     * 演示CompletableFuture的链式操作
     */
    public static void completableFutureChainExamples() {
        System.out.println("\n=== CompletableFuture链式操作示例 ===");
        
        // 1. thenApply - 转换结果
        CompletableFuture<Integer> numberFuture = CompletableFuture.supplyAsync(() -> 10);
        
        CompletableFuture<String> resultFuture = numberFuture
            .thenApply(num -> num * 2)
            .thenApply(num -> "计算结果: " + num);
        
        System.out.println("链式转换结果: " + resultFuture.join());
        
        // 2. thenCompose - 扁平化操作
        Function<Integer, CompletableFuture<String>> asyncOperation = num -> 
            CompletableFuture.supplyAsync(() -> {
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                return "处理数字: " + num;
            });
        
        CompletableFuture<String> composedFuture = numberFuture
            .thenCompose(asyncOperation);
        
        System.out.println("组合操作结果: " + composedFuture.join());
        
        // 3. thenAccept - 消费结果
        CompletableFuture<Void> acceptFuture = numberFuture
            .thenAccept(num -> System.out.println("消费数字: " + num));
        
        acceptFuture.join();
        
        // 4. thenRun - 执行后续操作
        CompletableFuture<Void> runFuture = numberFuture
            .thenRun(() -> System.out.println("数字处理完成"));
        
        runFuture.join();
        
        // 5. 复杂链式操作
        CompletableFuture<String> complexChain = CompletableFuture
            .supplyAsync(() -> "Hello")
            .thenApply(String::toUpperCase)
            .thenCompose(str -> CompletableFuture.supplyAsync(() -> str + " World"))
            .thenApply(str -> str + "!")
            .whenComplete((result, throwable) -> {
                if (throwable != null) {
                    System.out.println("操作失败: " + throwable.getMessage());
                } else {
                    System.out.println("操作成功: " + result);
                }
            });
        
        System.out.println("复杂链式结果: " + complexChain.join());
    }

    /**
     * 演示CompletableFuture的组合操作
     */
    public static void completableFutureCombineExamples() {
        System.out.println("\n=== CompletableFuture组合操作示例 ===");
        
        // 1. thenCombine - 组合两个Future的结果
        CompletableFuture<Integer> future1 = CompletableFuture.supplyAsync(() -> {
            sleep(1000);
            return 10;
        });
        
        CompletableFuture<Integer> future2 = CompletableFuture.supplyAsync(() -> {
            sleep(1000);
            return 20;
        });
        
        long start = System.currentTimeMillis();
        CompletableFuture<Integer> combined = future1.thenCombine(future2, Integer::sum);
        System.out.println("组合结果: " + combined.join() + 
            ", 耗时: " + (System.currentTimeMillis() - start) + "ms");
        
        // 2. thenAcceptBoth - 消费两个Future的结果
        CompletableFuture<String> stringFuture = CompletableFuture.supplyAsync(() -> "Hello");
        CompletableFuture<Integer> intFuture = CompletableFuture.supplyAsync(() -> 42);
        
        CompletableFuture<Void> acceptBoth = stringFuture.thenAcceptBoth(intFuture, 
            (str, num) -> System.out.println("字符串: " + str + ", 数字: " + num));
        
        acceptBoth.join();
        
        // 3. runAfterBoth - 两个Future都完成后执行
        CompletableFuture<Void> runAfterBoth = future1.runAfterBoth(future2, 
            () -> System.out.println("两个任务都完成了"));
        
        runAfterBoth.join();
        
        // 4. applyToEither - 使用首先完成的结果
        CompletableFuture<String> fastFuture = CompletableFuture.supplyAsync(() -> {
            sleep(500);
            return "快速任务";
        });
        
        CompletableFuture<String> slowFuture = CompletableFuture.supplyAsync(() -> {
            sleep(1500);
            return "慢速任务";
        });
        
        start = System.currentTimeMillis();
        CompletableFuture<String> either = fastFuture.applyToEither(slowFuture, 
            result -> "首先完成: " + result);
        
        System.out.println("Either结果: " + either.join() + 
            ", 耗时: " + (System.currentTimeMillis() - start) + "ms");
        
        // 5. allOf - 等待所有Future完成
        CompletableFuture<String> task1 = CompletableFuture.supplyAsync(() -> { sleep(1000); return "任务1"; });
        CompletableFuture<String> task2 = CompletableFuture.supplyAsync(() -> { sleep(1500); return "任务2"; });
        CompletableFuture<String> task3 = CompletableFuture.supplyAsync(() -> { sleep(800); return "任务3"; });
        
        final long allTasksStart = System.currentTimeMillis();
        CompletableFuture<Void> allTasks = CompletableFuture.allOf(task1, task2, task3);
        
        allTasks.thenRun(() -> {
            System.out.println("所有任务完成，耗时: " + (System.currentTimeMillis() - allTasksStart) + "ms");
            System.out.println("结果: " + task1.join() + ", " + task2.join() + ", " + task3.join());
        }).join();
        
        // 6. anyOf - 等待任一Future完成
        start = System.currentTimeMillis();
        CompletableFuture<Object> anyTask = CompletableFuture.anyOf(task1, task2, task3);
        
        System.out.println("首个完成任务: " + anyTask.join() + 
            ", 耗时: " + (System.currentTimeMillis() - start) + "ms");
    }

    /**
     * 演示自定义线程池与CompletableFuture
     */
    public static void customExecutorExamples() {
        System.out.println("\n=== 自定义线程池示例 ===");
        
        // 1. 创建自定义线程池
        ExecutorService customExecutor = Executors.newFixedThreadPool(4, r -> {
            Thread t = new Thread(r);
            t.setName("Custom-Thread-" + t.getId());
            t.setDaemon(true);
            return t;
        });
        
        try {
            // 使用自定义线程池
            CompletableFuture<String> customFuture = CompletableFuture
                .supplyAsync(() -> {
                    System.out.println("自定义线程池执行: " + Thread.currentThread().getName());
                    return "自定义线程池结果";
                }, customExecutor);
            
            System.out.println("自定义线程池结果: " + customFuture.join());
            
            // 2. CPU密集型任务 vs IO密集型任务的线程池选择
            // CPU密集型线程池
            ExecutorService cpuExecutor = Executors.newFixedThreadPool(
                Runtime.getRuntime().availableProcessors());
            
            // IO密集型线程池
            ExecutorService ioExecutor = Executors.newFixedThreadPool(
                Runtime.getRuntime().availableProcessors() * 2);
            
            // CPU密集型任务示例
            CompletableFuture<Long> cpuTask = CompletableFuture.supplyAsync(() -> {
                System.out.println("CPU任务线程: " + Thread.currentThread().getName());
                return IntStream.rangeClosed(1, 1000000)
                    .parallel()
                    .mapToLong(i -> i * i)
                    .sum();
            }, cpuExecutor);
            
            // IO密集型任务示例
            CompletableFuture<String> ioTask = CompletableFuture.supplyAsync(() -> {
                System.out.println("IO任务线程: " + Thread.currentThread().getName());
                sleep(2000); // 模拟IO等待
                return "IO任务完成";
            }, ioExecutor);
            
            System.out.println("CPU任务结果: " + cpuTask.join());
            System.out.println("IO任务结果: " + ioTask.join());
            
            // 关闭线程池
            cpuExecutor.shutdown();
            ioExecutor.shutdown();
            
        } finally {
            customExecutor.shutdown();
        }
    }

    /**
     * 演示并行Stream的使用
     */
    public static void parallelStreamExamples() {
        System.out.println("\n=== 并行Stream示例 ===");
        
        // 1. 并行处理大量数据
        List<Integer> largeList = IntStream.rangeClosed(1, 1000000)
            .boxed()
            .collect(java.util.stream.Collectors.toList());
        
        // 顺序处理
        long start = System.currentTimeMillis();
        long sequentialSum = largeList.stream()
            .filter(n -> n % 2 == 0)
            .mapToLong(n -> n * n)
            .sum();
        long sequentialTime = System.currentTimeMillis() - start;
        
        // 并行处理
        start = System.currentTimeMillis();
        long parallelSum = largeList.parallelStream()
            .filter(n -> n % 2 == 0)
            .mapToLong(n -> n * n)
            .sum();
        long parallelTime = System.currentTimeMillis() - start;
        
        System.out.println("顺序处理: 结果=" + sequentialSum + ", 耗时=" + sequentialTime + "ms");
        System.out.println("并行处理: 结果=" + parallelSum + ", 耗时=" + parallelTime + "ms");
        System.out.println("性能提升: " + String.format("%.2f", (double)sequentialTime / parallelTime) + "倍");
        
        // 2. 并行归约操作
        start = System.currentTimeMillis();
        Optional<Integer> max = largeList.parallelStream()
            .reduce(Integer::max);
        long parallelReduceTime = System.currentTimeMillis() - start;
        
        System.out.println("并行查找最大值: " + max.orElse(0) + ", 耗时: " + parallelReduceTime + "ms");
        
        // 3. 并行收集操作
        start = System.currentTimeMillis();
        Map<Boolean, Long> partitioned = largeList.parallelStream()
            .collect(java.util.stream.Collectors.partitioningBy(n -> n % 2 == 0, 
                java.util.stream.Collectors.counting()));
        long partitionTime = System.currentTimeMillis() - start;
        
        System.out.println("并行分区统计: 偶数=" + partitioned.get(true) + 
            ", 奇数=" + partitioned.get(false) + ", 耗时=" + partitionTime + "ms");
    }

    /**
     * 演示实际应用场景
     */
    public static void practicalConcurrentExamples() {
        System.out.println("\n=== 并发编程实际应用示例 ===");
        
        // 1. 并发爬虫示例
        class WebCrawler {
            private final ExecutorService executor = Executors.newFixedThreadPool(10);
            
            public CompletableFuture<String> fetchUrl(String url) {
                return CompletableFuture.supplyAsync(() -> {
                    System.out.println("获取URL: " + url + " (线程: " + 
                        Thread.currentThread().getName() + ")");
                    sleep(1000 + (int)(Math.random() * 2000)); // 模拟网络延迟
                    return "内容来自: " + url;
                }, executor);
            }
            
            public CompletableFuture<List<String>> crawlMultipleUrls(List<String> urls) {
                List<CompletableFuture<String>> futures = urls.stream()
                    .map(this::fetchUrl)
                    .collect(java.util.stream.Collectors.toList());
                
                return CompletableFuture.allOf(futures.toArray(new CompletableFuture[0]))
                    .thenApply(v -> futures.stream()
                        .map(CompletableFuture::join)
                        .collect(java.util.stream.Collectors.toList()));
            }
            
            public void shutdown() {
                executor.shutdown();
            }
        }
        
        List<String> urls = Arrays.asList(
            "http://example1.com", 
            "http://example2.com", 
            "http://example3.com",
            "http://example4.com"
        );
        
        WebCrawler crawler = new WebCrawler();
        
        long start = System.currentTimeMillis();
        CompletableFuture<List<String>> crawlResult = crawler.crawlMultipleUrls(urls);
        
        List<String> results = crawlResult.join();
        long crawlTime = System.currentTimeMillis() - start;
        
        System.out.println("爬虫结果:");
        results.forEach(System.out::println);
        System.out.println("总耗时: " + crawlTime + "ms");
        
        crawler.shutdown();
        
        // 2. 缓存预热示例
        class CacheWarmer {
            private final Map<String, String> cache = new ConcurrentHashMap<>();
            private final ExecutorService executor = Executors.newCachedThreadPool();
            
            public CompletableFuture<Void> warmupCache(List<String> keys) {
                List<CompletableFuture<Void>> warmupTasks = keys.stream()
                    .map(key -> CompletableFuture.runAsync(() -> {
                        String value = expensiveOperation(key);
                        cache.put(key, value);
                        System.out.println("缓存预热: " + key + " -> " + value);
                    }, executor))
                    .collect(java.util.stream.Collectors.toList());
                
                return CompletableFuture.allOf(warmupTasks.toArray(new CompletableFuture[0]));
            }
            
            private String expensiveOperation(String key) {
                sleep(500); // 模拟昂贵操作
                return "计算结果_" + key;
            }
            
            public Optional<String> getFromCache(String key) {
                return Optional.ofNullable(cache.get(key));
            }
            
            public void shutdown() {
                executor.shutdown();
            }
        }
        
        CacheWarmer warmer = new CacheWarmer();
        List<String> cacheKeys = Arrays.asList("key1", "key2", "key3", "key4", "key5");
        
        start = System.currentTimeMillis();
        CompletableFuture<Void> warmupFuture = warmer.warmupCache(cacheKeys);
        warmupFuture.join();
        long warmupTime = System.currentTimeMillis() - start;
        
        System.out.println("缓存预热完成，耗时: " + warmupTime + "ms");
        System.out.println("缓存查询key1: " + warmer.getFromCache("key1").orElse("未找到"));
        
        warmer.shutdown();
        
        // 3. 数据处理管道示例
        class DataPipeline {
            private final ExecutorService executor = Executors.newFixedThreadPool(4);
            
            public CompletableFuture<String> processData(String rawData) {
                return CompletableFuture
                    .supplyAsync(() -> validateData(rawData), executor)
                    .thenCompose(this::transformData)
                    .thenCompose(this::enrichData)
                    .thenApply(this::formatOutput)
                    .exceptionally(throwable -> {
                        System.err.println("数据处理失败: " + throwable.getMessage());
                        return "错误结果";
                    });
            }
            
            private String validateData(String data) {
                System.out.println("验证数据: " + data);
                if (data == null || data.trim().isEmpty()) {
                    throw new IllegalArgumentException("数据不能为空");
                }
                return data.trim();
            }
            
            private CompletableFuture<String> transformData(String data) {
                return CompletableFuture.supplyAsync(() -> {
                    System.out.println("转换数据: " + data);
                    sleep(200);
                    return data.toUpperCase();
                }, executor);
            }
            
            private CompletableFuture<String> enrichData(String data) {
                return CompletableFuture.supplyAsync(() -> {
                    System.out.println("丰富数据: " + data);
                    sleep(300);
                    return data + "_ENRICHED";
                }, executor);
            }
            
            private String formatOutput(String data) {
                System.out.println("格式化输出: " + data);
                return "[" + new Date() + "] " + data;
            }
            
            public void shutdown() {
                executor.shutdown();
            }
        }
        
        DataPipeline pipeline = new DataPipeline();
        
        List<String> testData = Arrays.asList("data1", "data2", "", "data3");
        
        System.out.println("\n数据处理管道示例:");
        List<CompletableFuture<String>> pipelineResults = testData.stream()
            .map(pipeline::processData)
            .collect(java.util.stream.Collectors.toList());
        
        pipelineResults.forEach(future -> {
            String result = future.join();
            System.out.println("处理结果: " + result);
        });
        
        pipeline.shutdown();
    }

    /**
     * 辅助方法 - 线程睡眠
     */
    private static void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * 主方法 - 运行所有并发示例
     */
    public static void runAllExamples() {
        System.out.println("并发编程与Lambda表达式完整示例\n");
        
        basicCompletableFutureExamples();
        completableFutureChainExamples();
        completableFutureCombineExamples();
        customExecutorExamples();
        parallelStreamExamples();
        practicalConcurrentExamples();
        
        System.out.println("\n=== 并发编程示例演示完成 ===");
    }
}