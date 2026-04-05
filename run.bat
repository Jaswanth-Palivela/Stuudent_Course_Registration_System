@echo off
echo Compiling Java files...
cd src
javac -cp ".;../lib/ojdbc11.jar" *.java

echo Running program...
java -cp ".;../lib/ojdbc11.jar" LoginFrame
pause