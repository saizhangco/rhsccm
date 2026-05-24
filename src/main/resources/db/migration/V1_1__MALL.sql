
create TABLE IF NOT EXISTS t_product_category (
    id              int NOT NULL AUTO_INCREMENT comment '编号',
    name            varchar(50)     comment '商品范围',
    en_name         varchar(50)     comment '英文名称',
    img_url         varchar(200)    comment '图片路径',
    bg_color        varchar(20)     comment '背景颜色',
    description     varchar(200)    comment '描述',
    PRIMARY KEY (id)
)ENGINE = InnoDB
  AUTO_INCREMENT = 1
  DEFAULT CHARSET = utf8mb4 comment 'Product Category';

/* -----------------------------------------------------
-- 修改表结构`t_product`
-- ---------------------------------------------------*/
DROP PROCEDURE IF EXISTS t_product_change;
DELIMITER //
CREATE PROCEDURE t_product_change()
BEGIN
    DECLARE CurrentDatabase VARCHAR(100);
SELECT DATABASE() INTO CurrentDatabase;
IF NOT EXISTS(SELECT *
                  FROM information_schema.columns
                  WHERE table_schema = CurrentDatabase
                    AND table_name = 't_product'
                    AND column_name = 'description') THEN
ALTER TABLE t_product
    ADD COLUMN `description` varchar(4096) NOT NULL DEFAULT '' comment '商品介绍';
END IF;
END//
DELIMITER ;
CALL t_product_change();

create TABLE IF NOT EXISTS t_online_history (
    id                      bigint NOT NULL AUTO_INCREMENT comment '编号',
    line_uid                varchar(200)    comment 'lineUID',
    tran_number             varchar(200)    comment '交易单号',
    tran_amt                varchar(200)    comment '交易金额',
    qty                     int             comment '商品数量',
    p_code                  varchar(200)    comment '商品代码',
    p_name                  varchar(200)    comment '商品名称',
    address                 varchar(1024)   comment '配送地址',
    PRIMARY KEY (id)
    )ENGINE = InnoDB
    AUTO_INCREMENT = 1
    DEFAULT CHARSET = utf8mb4 comment 't_buy_history';
