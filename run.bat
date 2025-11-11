@echo off
echo Starting Word Count Tool...
java -cp "target\classes;lib\h2-2.1.214.jar" com.wordcount.WordCountApplication
pause