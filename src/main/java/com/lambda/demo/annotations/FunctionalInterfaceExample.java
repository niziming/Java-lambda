package com.lambda.demo.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 用于标记函数式接口的自定义注解
 * 扩展标准的@FunctionalInterface注解，提供更多元信息
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface FunctionalInterfaceExample {
    
    /**
     * 函数式接口类型名称
     */
    String interfaceType();
    
    /**
     * 接口用途说明
     */
    String purpose() default "";
    
    /**
     * 典型使用场景
     */
    String[] useCases() default {};
    
    /**
     * 是否为Java标准库接口
     */
    boolean isStandard() default true;
}