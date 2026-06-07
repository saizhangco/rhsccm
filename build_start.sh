#!/bin/bash

# 1. 执行 maven 打包
mvn clean package -Dmaven.test.skip=true

# 2. 进入 target 目录（jar 默认输出位置）
cd target

# 3. 匹配当前目录下 jar（适配带随机名/时间戳的 jar）
JAR_NAME=$(ls *.jar | grep -v original | head -n 1)
echo $JAR_NAME
sleep 2s
# 4. 后台启动，日志输出到 app.log
java -jar $JAR_NAME