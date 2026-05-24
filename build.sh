aws ecr get-login-password --region ap-northeast-1 | docker login --username AWS --password-stdin 117317580729.dkr.ecr.ap-northeast-1.amazonaws.com/daqiao_ec
mvn package -Dmaven.test.skip=true
docker build -t daqiao .
docker tag daqiao 117317580729.dkr.ecr.ap-northeast-1.amazonaws.com/daqiao_ec
docker push 117317580729.dkr.ecr.ap-northeast-1.amazonaws.com/daqiao_ec

export sms_count=2
export every8d_enable=false
export every8d_username=Rickyteset
export every8d_password=Rick1115
export mitake_enable=true
export mitake_username=54052124SMS
export mitake_password=Rhs$1234
export db_host=34.80.98.131
export db_user=daqiao
