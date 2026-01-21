@echo off
javac -cp ".;lib/mysql-connector-j-9.3.0.jar" CreateTable.java
java -cp ".;lib/mysql-connector-j-9.3.0.jar" CreateTable
pause
