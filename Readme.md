# 参考链接
[在线加密解密(采用Crypto-JS实现)](https://tool.oschina.net/encrypt?type=2)

# 日志 2022-09-30

> 1. MID : 0123456789
> 2. MKEY : FF046A8F-2FF9-4040-B5FD-4E7000AA7C3B
> 3. IP 检查已经取消。

[绑定Line账号](http://127.0.0.1:8081/jump?Token=0343b26bcc37455a9ef072286e5fccd7)

数据库资源（daqiao\Rhs$1234\daqiao)
EIP
Serverless应用
SLB

# 部署

1、创建数据库 MySQL 8.0 daqiao_ec、daqiao、Rhs$1234

```
every8d_enable      false
every8d_username    Rickyteset
every8d_password    Rick1115

mitake_enable       true
mitake_username     54052124SMS
mitake_password     54052124SMS
```

DyrqqC=jh0_T

[【MySQL 8入门之安装篇】CentOS 7系统下安装MySQL 8](https://juejin.cn/post/7110209311824936991)

```shell
tar -xvf xxxxxx

t_&FefMmw9cX
```

[mac下安装sshpass](https://blog.csdn.net/tt75281920/article/details/117032668)
[几种方法来实现scp拷贝时无需输入密码](https://blog.csdn.net/nfer_zhuang/article/details/42646849)
[mysql 8.0+ 首次更改密码报错解决 You must reset your password using ALTER USER statement before](https://blog.csdn.net/eggsound/article/details/105621149)
[mysql8.0数据库添加用户和授权](https://blog.csdn.net/qq_23859799/article/details/85862821)
[ERROR 1820 (HY000): You must reset your password using ALTER USER statement before executing this statement.](https://www.runoob.com/note/40579)


```shell
alter user 'root'@'localhost' identified by 'Rhs$1234';
flush privileges;

create user 'root'@'%' identified by 'Rhs$1234';
grant all privileges on *.* to 'root'@'%' with grant option;
flush privileges;

create database daqiao_ec;
```

```shell
sms_count=2;every8d_enable=false;every8d_username=Rickyteset;every8d_password=Rick1115;mitake_enable=true;mitake_username=54052124SMS;mitake_password=Rhs$1234;db_host=122.117.3.146;db_user=root
```

```shell
insert into t_product_category(name, img_url, bg_color, en_name) values("飲料", "/static/img/product/icon/1.png", "#87CEFA", "drinks");
insert into t_product_category(name, img_url, bg_color, en_name) values("食品", "/static/img/product/icon/2.png", "#87CEFA", "food");
insert into t_product_category(name, img_url, bg_color, en_name) values("零食", "/static/img/product/icon/3.png", "#87CEFA", "snack");
insert into t_product_category(name, img_url, bg_color, en_name) values("沖泡粉", "/static/img/product/icon/4.png", "#87CEFA", "brewing-powder");
insert into t_product_category(name, img_url, bg_color, en_name) values("家電", "/static/img/product/icon/5.png", "#87CEFA", "home-appliances");
insert into t_product_category(name, img_url, bg_color, en_name) values("視聽", "/static/img/product/icon/1.png", "#87CEFA", "audiovisual");
insert into t_product_category(name, img_url, bg_color, en_name) values("廚房料理配件", "/static/img/product/icon/2.png", "#87CEFA", "kitchen-cooking-accessories");
insert into t_product_category(name, img_url, bg_color, en_name) values("手機", "/static/img/product/icon/3.png", "#87CEFA", "phone");
insert into t_product_category(name, img_url, bg_color, en_name) values("電腦", "/static/img/product/icon/4.png", "#87CEFA", "computer");
insert into t_product_category(name, img_url, bg_color, en_name) values("周邊", "/static/img/product/icon/5.png", "#87CEFA", "around");
insert into t_product_category(name, img_url, bg_color, en_name) values("日用品", "/static/img/product/icon/1.png", "#87CEFA", "daily-necessities");
insert into t_product_category(name, img_url, bg_color, en_name) values("服飾", "/static/img/product/icon/2.png", "#87CEFA", "apparel");
insert into t_product_category(name, img_url, bg_color, en_name) values("配飾", "/static/img/product/icon/3.png", "#87CEFA", "accessories");
insert into t_product_category(name, img_url, bg_color, en_name) values("折扣專區", "/static/img/product/icon/4.png", "#87CEFA", "discount-area");
insert into t_product_category(name, img_url, bg_color, en_name) values("熱銷榜", "/static/img/product/icon/5.png", "#DC143C", "hot-list");
```

```shell
db_host=127.0.0.1;
db_user=root;
is_debug=true;
sms_count=2;
every8d_enable=false;
every8d_username=Rickyteset;
every8d_password=Rick1115;
mitake_enable=true;
mitake_username=54052124SMS;
mitake_password=54052124SMS;
```
