@echo off
chcp 65001 > nul
echo ========================================
echo 科研项目申报与进度管理系统 - 数据库初始化
echo ========================================
echo.

set /p DB_HOST="请输入数据库主机地址 (默认: localhost): "
if "%DB_HOST%"=="" set DB_HOST=localhost

set /p DB_PORT="请输入数据库端口 (默认: 3306): "
if "%DB_PORT%"=="" set DB_PORT=3306

set /p DB_USER="请输入数据库用户名 (默认: root): "
if "%DB_USER%"=="" set DB_USER=root

set /p DB_PASS="请输入数据库密码: "

echo.
echo 正在连接数据库并执行初始化脚本...
echo.

mysql -h %DB_HOST% -P %DB_PORT% -u %DB_USER% -p%DB_PASS% < "research-admin\src\main\resources\schema.sql"

if %errorlevel% equ 0 (
    echo.
    echo ========================================
    echo 数据库初始化成功！
    echo ========================================
) else (
    echo.
    echo ========================================
    echo 数据库初始化失败，请检查配置！
    echo ========================================
)

echo.
pause
