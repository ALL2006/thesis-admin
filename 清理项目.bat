@echo off
chcp 65001 > nul
echo ========================================
echo 清理项目冗余文件
echo ========================================
echo.

cd /d "%~dp0"

echo 当前项目大小:
dir /s "%~dp0" | find "个文件"
echo.

echo 将要删除以下冗余文件:
echo   1. target 目录 (编译产物，约 1.0M)
echo   2. research-admin 目录 (科研项目系统，约 4.7M)
echo   3. start.bat (旧启动脚本)
echo.

set /p confirm="确认删除吗？(Y/N): "
if /i not "%confirm%"=="Y" (
    echo 已取消清理
    pause
    exit /b 0
)

echo.
echo 正在清理...

REM 删除编译产物
if exist "target" (
    echo 删除 target 目录...
    rmdir /s /q "target"
)

REM 删除冗余项目
if exist "research-admin" (
    echo 删除 research-admin 目录...
    rmdir /s /q "research-admin"
)

REM 删除旧启动脚本
if exist "start.bat" (
    echo 删除 start.bat...
    del /f /q "start.bat"
)

echo.
echo ========================================
echo 清理完成！
echo ========================================
echo.
echo 清理后项目只包含毕业设计课题管理系统(thesis-admin)
echo 启动项目请运行: run-jetty.bat
echo.
pause
