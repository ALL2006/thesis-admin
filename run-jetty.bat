@echo off
chcp 65001 > nul
echo ========================================
echo 启动项目 (使用Jetty)
echo ========================================
echo.

cd /d "%~dp0"
echo 正在编译项目...
call mvn clean compile -DskipTests

if %errorlevel% neq 0 (
    echo [错误] 编译失败！
    pause
    exit /b 1
)

echo.
echo 编译成功！正在启动服务器...
echo.
echo 系统将在浏览器中自动打开
echo 请使用以下账号登录：
echo   管理员: admin / 123456
echo   教师: teacher1 / 123456
echo   学生: student1 / 123456
echo.

REM 启动Jetty并自动打开浏览器
call mvn jetty:run

pause
