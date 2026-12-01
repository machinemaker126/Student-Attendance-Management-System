@echo off
cd /d "%~dp0"
set "JAVA_HOME=C:\Users\aksha\jdk-17"
set "PATH=C:\Users\aksha\jdk-17\bin;%PATH%"

echo ===================================================
echo   Student Attendance Management System (SAMS)
echo ===================================================
echo Starting application...

start "" "C:\Users\aksha\jdk-17\bin\javaw.exe" -cp "build/classes;lib/AbsoluteLayout.jar;lib/mysql-connector-j-8.3.0.jar" sams.Login
