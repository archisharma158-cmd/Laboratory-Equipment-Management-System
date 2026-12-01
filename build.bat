
@echo off
setlocal
cd /d "%~dp0"

if not defined JAVA_HOME (
    echo ERROR: JAVA_HOME is not configured.
    exit /b 1
)

if not defined TOMCAT_HOME (
    echo ERROR: TOMCAT_HOME is not configured.
    exit /b 1
)

set "JAVAC=%JAVA_HOME%\bin\javac.exe"
set "JAR=%JAVA_HOME%\bin\jar.exe"

if not exist "lib\ojdbc6.jar" (
    echo ERROR: Oracle JDBC driver not found.
    exit /b 1
)

if not exist "%TOMCAT_HOME%\lib\servlet-api.jar" (
    echo ERROR: Tomcat Servlet API not found.
    exit /b 1
)

if exist target rmdir /s /q target

mkdir target\classes
mkdir target\war\WEB-INF\classes
mkdir target\war\WEB-INF\lib

"%JAVAC%" -encoding UTF-8 -source 1.8 -target 1.8 ^
  -cp "lib\ojdbc6.jar;%TOMCAT_HOME%\lib\servlet-api.jar;%TOMCAT_HOME%\lib\jsp-api.jar;%TOMCAT_HOME%\lib\el-api.jar" ^
  -d target\classes ^
  src\com\lab\model\*.java ^
  src\com\lab\util\*.java ^
  src\com\lab\dao\*.java ^
  src\com\lab\service\*.java ^
  src\com\lab\controller\*.java ^
  src\com\lab\filter\*.java

if errorlevel 1 exit /b 1

xcopy target\classes target\war\WEB-INF\classes /s /e /y >nul
copy /y lib\ojdbc6.jar target\war\WEB-INF\lib\ojdbc6.jar >nul
xcopy webapp target\war /s /e /y >nul

"%JAR%" cf target\lab-management.war -C target\war .

if errorlevel 1 exit /b 1

echo BUILD SUCCESSFUL: target\lab-management.war
