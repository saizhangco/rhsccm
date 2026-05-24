
use daqiao_ec;

create TABLE IF NOT EXISTS t_user (
	id                bigint NOT NULL AUTO_INCREMENT,
	name              varchar(255)    comment '',
    phone_prefix      varchar(10)     comment '',
	phone_number      varchar(255)    comment '',
	line_uid          varchar(255)    comment '',
	password          varchar(255)    comment '',
	sms               varchar(255)    comment '',
	last_login_time   bigint          comment '',
	PRIMARY KEY (id)
) ENGINE = InnoDB
  AUTO_INCREMENT = 1
  DEFAULT CHARSET = utf8mb4 comment '用户表';

create TABLE IF NOT EXISTS t_product (
    id                      bigint NOT NULL AUTO_INCREMENT comment '流水号',
    customer                varchar(50)     comment '客户',
    p_no                    varchar(100)    comment '商品号',
    p_code                  varchar(100)    comment '商品代码',
    p_code2                 varchar(100)    comment '商品代码2',
    active                  bit             comment '启用',
    p_name                  varchar(4000)   comment '商品名称',
    price                   float           comment '售价（前台参考）',
    import_price            float           comment '进价（库用）',
    agio                    float           comment '差价（库用）',
    redeem_point            int             comment '折扣点数',
    after_discount_price    float           comment '折扣后价格',
    bargains                bit             comment '是否为特价商品',
    bargains_expired_date   varchar(50)     comment '特价截止日期',
    photo                   varchar(200)    comment '商品外观图片',
    cooling                 bit             comment '冷藏商品',
    weight                  varchar(50)     comment '容量重量',
    type                    varchar(50)     comment '类别',
    size                    varchar(100)    comment '尺寸',
    PRIMARY KEY (id)
)ENGINE = InnoDB
  AUTO_INCREMENT = 1
  DEFAULT CHARSET = utf8mb4 comment 'Products';

create TABLE IF NOT EXISTS t_vm_address (
    id              bigint NOT NULL AUTO_INCREMENT comment '流水号',
    customer        varchar(50)    comment '客户',
    vm_id           varchar(100)   comment '机台编号（店号）',
    vm_name         varchar(500)   comment '机台名称（店名）',
    active          bit             comment '启用',
    address         varchar(4000)  comment '地址',
    PRIMARY KEY (id)
)ENGINE = InnoDB
  AUTO_INCREMENT = 1
  DEFAULT CHARSET = utf8mb4 comment 'VM_Address';

create TABLE IF NOT EXISTS t_vm_content (
    id              bigint NOT NULL AUTO_INCREMENT comment '流水号',
    customer        varchar(50)     comment '客户',
    vm_id           varchar(100)    comment '机台编号（店号）',
    server_id       int             comment '伺服器 流水号',
    sel_id          int             comment '货道编号 1-70',
    sel             varchar(100)    comment '货道号（内容为 PNo）',
    PRIMARY KEY (id)
)ENGINE = InnoDB
  AUTO_INCREMENT = 1
  DEFAULT CHARSET = utf8mb4 comment 'VM_Content';

create TABLE IF NOT EXISTS t_buy_history (
    id                      bigint NOT NULL AUTO_INCREMENT comment '编号',
    line_uid                varchar(200)    comment 'lineUID',
    tran_number             varchar(200)    comment '交易单号',
    tran_amt                varchar(200)    comment '交易金额',
    server_number           varchar(200)    comment 'TPAPI单号',
    server_time             varchar(200)    comment 'TPAPI时间',
    point_balance_last      varchar(200)    comment '交易前余额',
    point_balance_now       varchar(200)    comment '交易后余额',
    qty                     int             comment '商品数量',
    p_code                  varchar(200)    comment '商品代码',
    p_name                  varchar(200)    comment '商品名称',
    PRIMARY KEY (id)
)ENGINE = InnoDB
  AUTO_INCREMENT = 1
  DEFAULT CHARSET = utf8mb4 comment 't_buy_history';

create TABLE IF NOT EXISTS t_code_history (
    id                bigint NOT NULL AUTO_INCREMENT comment '编号',
    phone_prefix      varchar(10)     comment '手机号码前缀',
    phone_number      varchar(255)    comment '手机号码',
    tag               varchar(20)     comment '标签',
    count             int             comment '次数',
    PRIMARY KEY (id)
    )ENGINE = InnoDB
    AUTO_INCREMENT = 1
    DEFAULT CHARSET = utf8mb4 comment 't_code_history';
