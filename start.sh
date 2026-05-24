#!/bin/zsh

export sms_count=2
export every8d_enable=false
export every8d_username=Rickyteset
export every8d_password=Rick1115
export mitake_enable=true
export mitake_username=54052124SMS
export mitake_password=Rhs$1234
export db_host=127.0.0.1
export db_user=root
export is_debug=false

nohup java -jar dqec.jar > dqec.log 2>&1 &
