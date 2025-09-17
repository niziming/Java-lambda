package com.lambda.demo.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 用于标记Lambda表达式功能示例的自定义注解
 * 用于标识不同类型的函数式编程示例
 */
@Target({ElementType.TYPE, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
public @interface LambdaExample {
    
    /**
     * 示例类型：如Consumer、Supplier、Function等
     */
    String type() default "";
    
    /**
     * 示例描述：说明该示例演示的具体功能
     */
    String description() default "";
    
    /**
     * 难度级别：初级、中级、高级
     */
    String level() default "初级";
    
    /**
     * 相关的Java版本特性
     */
    String javaVersion() default "Java 8+";
}