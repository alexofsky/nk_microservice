-- ----------------------------
-- 区域分类信息表
-- ----------------------------
DROP TABLE IF EXISTS area_info;
CREATE TABLE area_info
(
    area_id      varchar(10) NOT NULL COMMENT '交付区域编号',
    area_name    varchar(15) NOT NULL COMMENT '交付区域名称',
    area_manager varchar(15) DEFAULT '' COMMENT '交付经理名称',
    parent_id    varchar(10) NOT NULL COMMENT '隶属区域编号',
    area_level   int(10) NOT NULL COMMENT '区域级别',
    create_by    varchar(64) DEFAULT '' COMMENT '创建者',
    create_time  datetime    DEFAULT NULL COMMENT '创建时间',
    update_by    varchar(64) DEFAULT '' COMMENT '更新者',
    update_time  datetime    DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (area_id)
) ENGINE = InnoDB  COMMENT = '区域分类信息表';

insert into area_info values('1', '总部',  '总部经理',  '0', 1,  'admin',  sysdate(),  '', null);

-- ----------------------------
-- 项目分类列表
-- ----------------------------
DROP TABLE IF EXISTS project_classify_info;
CREATE TABLE project_classify_info
(
    pro_cla_id     int(11) NOT NULL AUTO_INCREMENT COMMENT '主键',
    pro_cla_num    varchar(25)  NOT NULL COMMENT '项目分类编号',
    pro_cla_name   varchar(100) NOT NULL COMMENT '项目分类名称',
    area_id        varchar(10)  NOT NULL COMMENT '交付区域编号',
    social_ins_num varchar(100) NOT NULL COMMENT '社保分类编号',
    public_cost    decimal(10, 2) DEFAULT 0 COMMENT '公摊系数',
    create_by      varchar(64)    DEFAULT '' COMMENT '创建者',
    create_time    datetime       DEFAULT NULL COMMENT '创建时间',
    update_by      varchar(64)    DEFAULT '' COMMENT '更新者',
    update_time    datetime       DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (pro_cla_id),
    UNIQUE INDEX uk_pro_cla_num(pro_cla_num)
) ENGINE = InnoDB  COMMENT = '项目分类列表';


-- ----------------------------
-- 项目人员列表
-- ----------------------------
DROP TABLE IF EXISTS project_emp_info;
CREATE TABLE project_emp_info
(
    pro_emp_id     int(11) NOT NULL AUTO_INCREMENT COMMENT '主键',
    pro_num        varchar(100)  NOT NULL COMMENT '项目编号',
    pro_name       varchar(100) NOT NULL COMMENT '项目名称',
    emp_id         varchar(18)  NOT NULL COMMENT '身份证号',
    emp_nm         varchar(10)  NOT NULL COMMENT '姓名',
    rank_time      date         NOT NULL COMMENT '评级日期',
    bank_level_num varchar(20)  NOT NULL COMMENT '行方评级编号',
    create_by      varchar(64) DEFAULT '' COMMENT '创建者',
    create_time    datetime    DEFAULT NULL COMMENT '创建时间',
    update_by      varchar(64) DEFAULT '' COMMENT '更新者',
    update_time    datetime    DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (pro_emp_id),
    UNIQUE INDEX uk_pro_num(pro_num, emp_id, rank_time)
) ENGINE = InnoDB  COMMENT = '项目人员列表';


-- ----------------------------
-- 社保基本信息表
-- ----------------------------
DROP TABLE IF EXISTS social_insurance_info;
CREATE TABLE social_insurance_info
(
    social_ins_id      int(11) NOT NULL AUTO_INCREMENT COMMENT '主键',
    social_ins_num     varchar(100)   NOT NULL COMMENT '社保分类编号',
    social_ins_base    decimal(10, 2) NOT NULL COMMENT '社保基数',
    social_ins_ratio   decimal(10, 4) NOT NULL COMMENT '社保公付比例',
    housing_fund_base  decimal(10, 2) NOT NULL COMMENT '公积金基数',
    housing_fund_ratio decimal(10, 2) NOT NULL COMMENT '公积金公付比例',
    service_charge     decimal(10, 2) DEFAULT 0 COMMENT '服务费',
    create_by          varchar(64)    DEFAULT '' COMMENT '创建者',
    create_time        datetime       DEFAULT NULL COMMENT '创建时间',
    update_by          varchar(64)    DEFAULT '' COMMENT '更新者',
    update_time        datetime       DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (social_ins_id),
    UNIQUE INDEX uk_social_ins_num(social_ins_num)
) ENGINE = InnoDB  COMMENT = '社保基本信息表';

-- ----------------------------
-- 人员基本信息表    加入固定四个字段      varchar   default ''
-- ----------------------------
drop table if exists emp_base_info;
create table emp_base_info  (
        emp_id 				varchar(18) 	 not null default '0'   comment '证件号码',
        emp_nm 				varchar(100)	 not null	            comment '姓名',
        emp_id_type 		varchar(50) 		default ''          comment '证件类型',
        emp_tel 			varchar(20) 		default ''          comment '电话',
        emp_sex 			varchar(10) 		default ''          comment '性别',
        emp_comp 			varchar(180)		default ''          comment '所属公司名称',
        emp_skills 			varchar(1000) 	   	default ''          comment '人员技能及特长',
        emp_work_years 		int(11) 			DEFAULT 0 			comment '工作年限',
        emp_bank_years 		int(11) 			DEFAULT 0 			comment '银行工作年限',
        emp_bank_count 		int(11) 			DEFAULT 0 			comment '银行事项个数',
        emp_ccb_years 		int(11) 			DEFAULT 0 			comment '建行工作年限',
        emp_ccb_count 		int(11) 			default 0 			comment '建行事项个数',
        emp_oper_time 		datetime 		    default null	 	comment '导入时间',
        emp_verify_status 	varchar(2) 			default '1' 		comment '核实状态: 0-已核实 1-未核实',
        emp_position		varchar(60)		 	default ''		    comment '当前职位',
        emp_company_years 	int(3) 				default 0 		    comment '进入公司年限',
        emp_in_time 		date			    default null		comment '入职时间',
        emp_biye_time 		date	 		    default null        comment '毕业时间',
        emp_xl 				varchar(10) 	  	default ''		    comment '学历',
        emp_wage			decimal(10,2) 		default 0    	    comment '基本工资',
        emp_work_state		varchar(2) 	  		default '01'		comment '在职状态(01-在职,02-离职，03-挂职)',
        emp_departure_time 	date	 		    default null        comment '离职时间',
        create_by           varchar(64)         default ''          comment '创建者',
        create_time         datetime            default null        comment '创建时间',
        update_by           varchar(64)         default ''          comment '更新者',
        update_time         datetime            default null        comment '更新时间',
        primary key (emp_id)
) ENGINE = InnoDB   comment = '人员基本信息表';

INSERT INTO `sys_dict_type` VALUES (129, '核实状态', 'emp_base_status', '0', 'admin', '2021-12-30 10:07:47', '', NULL, '核实状态');
INSERT INTO `sys_dict_type` VALUES (130, '在职状态', 'emp_base_state', '0', 'admin', '2021-12-30 10:07:47', '', NULL, '在职状态');

INSERT INTO `sys_dict_data` VALUES (180, 1, '已核实', '0', 'emp_base_status', NULL, NULL, 'N', '0', 'admin', '2021-12-30 10:14:44', '', NULL, '已核实');
INSERT INTO `sys_dict_data` VALUES (181, 2, '未核实', '1', 'emp_base_status', NULL, NULL, 'N', '0', 'admin', '2021-12-30 10:14:44', '', NULL, '未核实');
INSERT INTO `sys_dict_data` VALUES (182, 1, '在职', '01', 'emp_base_state', NULL, NULL, 'N', '0', 'admin', '2021-12-30 10:14:44', '', NULL, '在职');
INSERT INTO `sys_dict_data` VALUES (183, 2, '离职', '02', 'emp_base_state', NULL, NULL, 'N', '0', 'admin', '2021-12-30 10:14:44', '', NULL, '离职');
INSERT INTO `sys_dict_data` VALUES (184, 3, '挂职', '03', 'emp_base_state', NULL, NULL, 'N', '0', 'admin', '2021-12-30 10:14:44', '', NULL, '挂职');

-- ----------------------------
-- 项目考勤信息
-- ----------------------------
drop table if exists pm_sign_info;
CREATE TABLE pm_sign_info  (
       sign_id 			int(11) 		not null auto_increment comment '考勤主键',
       sign_dt 			date 			not null	        comment '考勤日期',
       emp_id 			varchar(18)  	not null 	        comment '证件号码',
       emp_nm 			varchar(100)  	not null	        comment '姓名',
       pro_sn 			varchar(100)  	not null	        comment '项目编号',
       pro_name 		varchar(100)  	not null	        comment '项目名称',
       pro_att_days 	decimal(10,2)  	default 0			comment '项目应出勤(天数)',
       pro_on_office    decimal(10,2)  	default 0			comment '驻场办公(天数)',
       pro_off_office   decimal(10,2)  	default 0			comment '远程办公(天数)',
       sur_date90       decimal(10,2)  	default 0			comment '补助90元(天数)',
       sur_date60       decimal(10,2) 	default 0			comment '补助60元(天数)',
       sur_date40       decimal(10,2) 	default 0		    comment '补助40元(天数)',
       sur_date20       decimal(10,2)  	default 0			comment '补助20元(天数)',
       sur_date10       decimal(10,2)  	default 0		    comment '补助10元(天数)',
       sur_date_total   decimal(10,2)  	default 0			comment '总计补助(天数)',
       sur_amount_total decimal(10,2)  	default 0			comment '总计补助金额(元)',
       sur_extra_work	decimal(10,2)  	default 0			comment '加班补助(元)',
       leave_annual     decimal(10,2)   default 0 			comment 'OA提请年假(小时)',
       leave_sick       decimal(10,2)   default 0			comment '病假(小时)',
       leave_affair     decimal(10,2)	default 0			comment '事假(小时)',
       leave_funeral    decimal(10,2)	default 0			comment '丧假(小时)',
       leave_marriage   decimal(10,2)	default 0			comment '婚假(小时)',
       leave_maternity  decimal(10,2)	default 0			comment '产假(小时)',
       leave_feeding    decimal(10,2)	default 0			comment '哺乳假(小时)',
       leave_paid       decimal(10,2)	default 0			comment '倒休(小时)',
       leave_total      decimal(10,2)	default 0			comment '请假和倒休合计(小时)',
       create_by        varchar(64)     default ''          comment '创建者',
       create_time      datetime        default null        comment '创建时间',
       update_by        varchar(64)     default ''          comment '更新者',
       update_time      datetime        default null        comment '更新时间',
       primary key (sign_id)
) ENGINE = InnoDB  comment = '项目考勤信息';

-- ----------------------------
-- 项目列表
-- ----------------------------
drop table if exists  pm_pro_info ;
CREATE TABLE  pm_pro_info   (
        pro_id  			int(11) not null auto_increment         comment '项目主键',
        pro_num  			varchar(100)   not null	                comment '项目编号',
        pro_name  			varchar(100)  not null	                comment '项目名称',
        pro_cla_num  	    varchar(25)   not null	                comment '项目分类编号',
        pro_state  			varchar(2)    not null	default '01'	comment '项目实施状态（实施中-01，待验收全额收款-02，待验收非全额收款-03，关闭-04）',
        create_by           varchar(64)     default ''              comment '创建者',
        create_time         datetime        default null            comment '创建时间',
        update_by           varchar(64)     default ''              comment '更新者',
        update_time         datetime        default null            comment '更新时间',
        primary key (pro_id),
        unique index uk_sy(pro_num)
) ENGINE = InnoDB   comment = '项目基本信息' ;

INSERT INTO `sys_dict_type` VALUES (128, '项目实施状态', 'pm_pro_state', '0', 'admin', '2021-12-30 10:07:47', '', NULL, '项目实施状态');

INSERT INTO `sys_dict_data` VALUES (176, 1, '实施中', '01', 'pm_pro_state', NULL, NULL, 'N', '0', 'admin', '2021-12-30 10:13:44', '', NULL, '实施中');
INSERT INTO `sys_dict_data` VALUES (177, 2, '待验收全额收款', '02', 'pm_pro_state', NULL, NULL, 'N', '0', 'admin', '2021-12-30 10:13:44', '', NULL, '待验收全额收款');
INSERT INTO `sys_dict_data` VALUES (178, 3, '待验收非全额收款', '03', 'pm_pro_state', NULL, NULL, 'N', '0', 'admin', '2021-12-30 10:13:44', '', NULL, '待验收非全额收款');
INSERT INTO `sys_dict_data` VALUES (179, 4, '关闭', '04', 'pm_pro_state', NULL, NULL, 'N', '0', 'admin', '2021-12-30 10:13:44', '', NULL, '关闭');

-- ----------------------------
-- 项目级别列表
-- ----------------------------
drop table if exists  pm_pro_level ;
CREATE TABLE  pm_pro_level   (
         pro_id  		   int(11) not null auto_increment      comment '项目主键',
         pro_num  		   varchar(100)      not null	        comment '项目编号',
         pro_name  		   varchar(100)     not null	        comment '项目名称',
         bank_level_num    varchar(20)      not null	        comment '行方评级编码',
         bank_level_name   varchar(50)      not null	        comment '行方评级名称',
         pro_price_state   varchar(2)       not null            comment '是否是人天单价(是1，否-0)',
         pro_day_price     decimal(10,2)    default 0           comment '日单价',
         pro_month_price   decimal(10,2)    default 0           comment '月单价',
         pro_month_level   decimal(10,2)    default 0           comment '级别人月数',
         pro_month_day     decimal(10,2)    default 0           comment '人月折算天数',
         create_by         varchar(64)      default ''          comment '创建者',
         create_time       datetime         default null        comment '创建时间',
         update_by         varchar(64)      default ''          comment '更新者',
         update_time       datetime         default null        comment '更新时间',
         primary key (pro_id),
         unique index uk_sy(pro_num, bank_level_num)
) ENGINE = InnoDB   comment = '项目级别列表';

-- ----------------------------
-- 每月统计（员工口径）表
-- ----------------------------
drop table if exists month_emp_statis;
create table month_emp_statis (
	emp_statis_id			       int(10)			    not null auto_increment		comment '逻辑id',
  emp_id			            varchar(18)		  not null				            comment '身份证',
	emp_nm		              varchar(100)		  not null			              comment '姓名',
	pro_num                varchar(100)      not null                  comment '隶属项目编号',
	pro_name               varchar(100)     not null                  comment '隶属项目名称',
	month                  varchar(10)      not null                  comment '月份',
	bank_level_num         varchar(20)     default ''                 comment '行方评级编码',
  bank_level_name        varchar(50)     default ''	                comment '行方评级名称',
	pro_price 	            decimal(10,2)		default 0					          comment '级别单价',
	attendance_day	        decimal(10,2)		default 0					          comment '出勤人天',
	income_forecast	      decimal(10,2)		default 0					          comment '收入预估',
	basic_wage		          decimal(10,2)		default 0					          comment '基本工资',
	insurance_fund	        decimal(10,2)		default 0 					        comment '五险一金',
	public_cost	            decimal(10,2)		default 0					          comment '公摊',
	sub_performance	      decimal(10,2)	  default 0				            comment '补助绩效',
	humen_cost_forecast	  decimal(10,2)	    default 0					          comment '人力成本预估',
	gross_profit	          decimal(10,2)		default 0					          comment '毛利',
	gross_profit_margin	  decimal(10,2)	    default 0					          comment '毛利率',
	create_by              varchar(64)      default ''                comment '创建者',
  create_time            datetime         default null              comment '创建时间',
  update_by              varchar(64)      default ''                comment '更新者',
  update_time            datetime         default null              comment '更新时间',
	primary key (emp_statis_id	)
)engine=innodb comment = '每月统计（员工口径）表';

-- ----------------------------
-- 每月统计（人数汇总）表
-- ----------------------------
drop table if exists month_humen_statis;
create table month_humen_statis (
	humen_statis_id				 int(10)			    not null auto_increment		  comment '逻辑id',
	area_id 	              varchar(10)	    default '' 					        comment '交付区域编号',
	area_name	              varchar(15)	    default ''					          comment '交付区域名称',
	pro_cla_num	            varchar(25)     	default ''				            comment '项目分类编号',
	pro_cla_name  	        varchar(100)	    default ''				            comment '项目分类名称',
	month			              varchar(20)		  default ''					          comment '月份',
	humen_count		          int(10)			    default 0					            comment '人数',
	type			             varchar(20)	      not null					            comment '类型（正常-1，小计-2，总计-3）',
	create_by              varchar(64)      default ''                  comment '创建者',
  create_time            datetime         default null                comment '创建时间',
  update_by              varchar(64)      default ''                  comment '更新者',
  update_time            datetime         default null                comment '更新时间',
	primary key (humen_statis_id)
)engine=innodb comment = '每月统计（人数汇总）表';

-- ----------------------------
-- 每月统计收入表
-- ----------------------------
drop table if exists month_income_statis;
create table month_income_statis (
	income_id				         int(10)			    not null auto_increment		    comment '逻辑id',
	area_id 	              varchar(10)	    default '' 					          comment '交付区域编号',
	area_name	              varchar(15)	    default ''					            comment '交付区域名称',
	pro_cla_num	            varchar(25)     	default ''				              comment '项目分类编号',
	pro_cla_name  	        varchar(100)	    default ''				              comment '项目分类名称',
	month                  varchar(20)     default ''                     comment '月份',
	average_humen	          int(10)			    default 0					              comment '平均人数',
	reference_month	      decimal(10,2)		default 0					              comment '参考人月',
	average_price	          decimal(10,2)		default 0 					            comment '平均单价',
	workload_income	      decimal(10,2)		default 0					              comment '工作量收入',
	humen_cost_forecast	  decimal(10,2)   	default 0				              	comment '人力成本预估',
	gross_profit	          decimal(10,2)		default 0					              comment '毛利',
	gross_profit_margin	  decimal(10,2)   	default 0					              comment '毛利率',
	type			             varchar(20)	      not null					              comment '类型（正常-1，小计-2，总计-3）',
	create_by              varchar(64)      default ''                    comment '创建者',
  create_time            datetime         default null                  comment '创建时间',
  update_by              varchar(64)      default ''                    comment '更新者',
  update_time            datetime         default null                  comment '更新时间',
	primary key (income_id)
)engine=innodb comment = '每月统计收入表';

INSERT INTO `sys_job` VALUES (102, '每月统计-员工口径', 'DEFAULT', 'monthEmpStatisTask.start(\'2021-10\',\'2021-11\')', '0/20 * * * * ?', '2', '1', '1', 'admin', '2022-1-7 09:33:05', 'admin', '2022-1-7 09:33:17', '');

