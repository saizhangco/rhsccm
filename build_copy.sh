#!/bin/zsh

mvn clean package -DskipTests

sshpass -p 1qazXDR% scp target/dqec.jar root@122.117.3.146:/usr/local/daqiao/
sshpass -p 1qazXDR% scp start.sh root@122.117.3.146:/usr/local/daqiao/

echo "copy success"
