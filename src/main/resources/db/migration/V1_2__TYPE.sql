/* -----------------------------------------------------
-- 修改表结构`t_product`
-- ---------------------------------------------------*/
DROP PROCEDURE IF EXISTS t_product_change_1;
DELIMITER //
CREATE PROCEDURE t_product_change_1()
BEGIN
    DECLARE CurrentDatabase VARCHAR(100);
SELECT DATABASE() INTO CurrentDatabase;
IF NOT EXISTS(SELECT *
                  FROM information_schema.columns
                  WHERE table_schema = CurrentDatabase
                    AND table_name = 't_product'
                    AND column_name = 'hot_product') THEN
ALTER TABLE t_product
    ADD COLUMN `hot_product` bit comment '是否为热销商品';
END IF;
END//
DELIMITER ;
CALL t_product_change_1();