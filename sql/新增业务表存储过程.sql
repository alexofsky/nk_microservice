

DROP PROCEDURE IF EXISTS P_AUTO_MODEL9;

/*
	功能名称：DEMO 统计每天的交易信息 
	输入参数：model_id    模型编号
	输入参数：date_string 统计日期
	输出参数：out_msg     返回消息
	调用方式：call P_AUTO_MODEL9（'','',@tt);

*/
CREATE PROCEDURE P_AUTO_MODEL9(IN model_id VARCHAR(50),	IN date_string VARCHAR(50),	OUT out_msg VARCHAR(100))
BEGIN

	DECLARE idx int DEFAULT 0;  
	
	DECLARE v_param_id VARCHAR(65);
	DECLARE v_model_id VARCHAR(65);
	DECLARE v_date_string VARCHAR(65);

	DECLARE param_name  VARCHAR(1025);
	DECLARE param_value VARCHAR(1025);
	
	
	/** 1：根据传过来的模型编号和参数编号：M001 查询阀值参数表  */

 
	SET v_model_id = 'M001' ;    
	SET v_param_id = 'P001';
	
	
	/*SET v_date_string =date_string;*/
	
	SET v_date_string ='﻿20210901';
	
	
	
	/*1:清理当天的汇总数据，可以重复处理*/
	DELETE FROM   dat_t_index_info  
	       WHERE 	timestring=v_date_string and time_type='1' ;


	INSERT INTO 	dat_t_index_info(time_type,timestring,br_code,br_name,br_level,CUSTOMER_CD,CUSTOMER_NM,index_code,index_name,index_value)
	SELECT  			"1" AS time_type ,tx_date,
								br_code,br_name,br_level,CUSTOMER_CD,CUSTOMER_NM,
								"in_001" AS index_type,"交易金额" AS index_name ,sum(amt) AS index_value 
			FROM 			src_t_index_info 
	    WHERE 		tx_date=v_date_string 
	    GROUP BY 	br_code,br_name,br_level,CUSTOMER_CD,CUSTOMER_NM;



	INSERT INTO 	dat_t_index_info(time_type,timestring,br_code,br_name,br_level,CUSTOMER_CD,CUSTOMER_NM,index_code,index_name,index_value)
	SELECT 				"1" as time_type ,tx_date,
								br_code,br_name,br_level,CUSTOMER_CD,CUSTOMER_NM,
								"in_002" as index_type,"交易笔数" as index_name ,sum(sum1) as index_value 
			FROM 			src_t_index_info 
	    WHERE 		tx_date=v_date_string 
	    GROUP BY br_code,br_name,br_level,CUSTOMER_CD,CUSTOMER_NM;


	INSERT INTO 	dat_t_index_info(time_type,timestring,br_code,br_name,br_level,CUSTOMER_CD,CUSTOMER_NM,index_code,index_name,index_value)
	SELECT 				"1" as time_type ,tx_date,
								br_code,br_name,br_level,CUSTOMER_CD,CUSTOMER_NM,
								"in_003" as index_type,"贷款余额" as index_name ,sum(loan_amt) as index_value 
			FROM 			src_t_index_info 
	    WHERE 		tx_date=v_date_string 
	    GROUP BY 	br_code,br_name,br_level,CUSTOMER_CD,CUSTOMER_NM;

 
	/*SET out_msg = CONCAT(date_string,' 成功');*/
 
END;
