@echo off
echo 正在编译Java Lambda表达式示例项目...
echo.

rem 设置类路径
set CLASSPATH=src\main\java

rem 编译所有Java文件
javac -cp %CLASSPATH% -d target\classes --enable-preview --release 21 src\main\java\com\lambda\demo\annotations\*.java src\main\java\com\lambda\demo\consumer\*.java src\main\java\com\lambda\demo\supplier\*.java src\main\java\com\lambda\demo\function\*.java src\main\java\com\lambda\demo\predicate\*.java src\main\java\com\lambda\demo\stream\*.java src\main\java\com\lambda\demo\optional\*.java src\main\java\com\lambda\demo\concurrent\*.java src\main\java\com\lambda\demo\methodreference\*.java src\main\java\com\lambda\demo\advanced\*.java src\main\java\com\lambda\demo\*.java

if %ERRORLEVEL% EQU 0 (
    echo ✅ 编译成功！
    echo.
    echo 运行示例程序...
    echo.
    
    rem 运行主程序
    java -cp target\classes --enable-preview com.lambda.demo.LambdaDemoRunner help
    
    echo.
    echo 🎉 项目创建完成！
    echo.
    echo 使用方法：
    echo   1. 运行所有示例：java -cp target\classes --enable-preview com.lambda.demo.LambdaDemoRunner
    echo   2. 运行特定示例：java -cp target\classes --enable-preview com.lambda.demo.LambdaDemoRunner consumer function
    echo   3. 查看帮助：java -cp target\classes --enable-preview com.lambda.demo.LambdaDemoRunner help
    echo.
    echo 支持的模块：consumer, supplier, function, predicate, stream, optional, concurrent, methodreference, advanced
) else (
    echo ❌ 编译失败，请检查代码错误
)

pause