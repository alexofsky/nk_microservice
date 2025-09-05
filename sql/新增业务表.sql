-- ----------------------------
-- 20、指标数据表
-- ----------------------------
drop table if exists DAT_T_INDEX_INFO;
create table DAT_T_INDEX_INFO (
  ID                    INT(11)           not null auto_increment    comment '逻辑ID',
  TIME_TYPE            VARCHAR(32)                                 comment '时间类型',
  TIMESTRING            VARCHAR(32)                                 comment '时间',
  INDEX_CODE            VARCHAR(36)                                 comment '指标编号',
  INDEX_NAME            VARCHAR(36)                                 comment '指标名称',
  INDEX_VALUE           numeric (34,4)                                comment '指标值',
  BR_CODE               VARCHAR (36)                                comment '机构编号',
  BR_NAME               VARCHAR(900)                                comment '机构名称',
  BR_LEVEL              VARCHAR(20)                                 comment '机构层??',
  UP_BR_CODE            VARCHAR(36)                                 comment '上级机构编号',
  UP_BR_NAME            VARCHAR(900)                                comment '上级机构名称',
  CUSTOMER_CD           VARCHAR(90)                                 comment '客户编号',
  CUSTOMER_NM           VARCHAR(900)                                comment '客户名称',
  TTSHAST_TPLV_CGYCD    VARCHAR(900)                                comment '资产类型编号',
  TTSHAST_TPLV_CGYNM    VARCHAR(900)                                comment '资产类型名称',
  primary key (ID)
) engine=innodb auto_increment=100 default charset=utf8 comment = '指标数据表';


-- ----------------------------
-- 20、指标数据源表
-- ----------------------------
drop table if exists SRC_T_INDEX_INFO;
create table SRC_T_INDEX_INFO (
  ID                    INT(11)           not null auto_increment    comment '逻辑ID',
  TX_DATE               VARCHAR(32)                                 comment '交易日期',
  AMT                   numeric (34,4)                                comment '交易金额',
  SUM1                  INT                                          comment '开户数',
  LOAN_AMT              numeric (34,4)                                comment '贷款余额',
  BR_CODE               VARCHAR (36)                                comment '机构编号',
  BR_NAME               VARCHAR(900)                                comment '机构名称',
  BR_LEVEL              VARCHAR(20)                                 comment '机构层级',
  UP_BR_CODE            VARCHAR(36)                                 comment '上级机构编号',
  UP_BR_NAME            VARCHAR(900)                                comment '上级机构名称',
  CUSTOMER_CD           VARCHAR(90)                                 comment '客户编号',
  CUSTOMER_NM           VARCHAR(900)                                comment '客户名称',
  TTSHAST_TPLV_CGYCD    VARCHAR(900)                                comment '资产类型编号',
  TTSHAST_TPLV_CGYNM    VARCHAR(900)                                comment '资产类型名称',
  primary key (ID)
) engine=innodb auto_increment=100 default charset=utf8 comment = '指标数据源表';

CREATE TABLE src_t_index_info_zb (
  `ID` int(11) NOT NULL AUTO_INCREMENT COMMENT '逻辑ID',
  `TX_DATE` varchar(32) DEFAULT NULL COMMENT '交易日期',
  `INDEX_CODE` varchar(34) DEFAULT NULL COMMENT '指标编号',
  `INDEX_NAME` varchar(100) DEFAULT NULL COMMENT '指标名称',
  `INDEX_VALUE` int(11) DEFAULT NULL COMMENT '指标值',
  `INDEX_DIM` varchar(100) DEFAULT NULL COMMENT '指标维度',
  `BR_CODE` varchar(36) DEFAULT NULL COMMENT '机构编号',
  `BR_NAME` varchar(200) DEFAULT NULL COMMENT '机构名称',
  `BR_LEVEL` varchar(20) DEFAULT NULL COMMENT '机构层级',
  `UP_BR_CODE` varchar(36) DEFAULT NULL COMMENT '上级机构编号',
  `UP_BR_NAME` varchar(200) DEFAULT NULL COMMENT '上级机构名称',
  `CUSTOMER_CD` varchar(90) DEFAULT NULL COMMENT '客户编号',
  `CUSTOMER_NM` varchar(200) DEFAULT NULL COMMENT '客户名称',
  PRIMARY KEY (`ID`)
) ENGINE=InnoDB AUTO_INCREMENT=126 DEFAULT CHARSET=utf8 COMMENT='指标数据源表';

-- ----------------------------
-- 1.客户定义表
-- ----------------------------
DROP TABLE IF EXISTS `def_t_custinfo`;
CREATE TABLE `def_t_custinfo`  (
  `ID` int NOT NULL AUTO_INCREMENT COMMENT '逻辑ID',
  `CUST_ID` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '客户编号',
  `CUST_NAME` varchar(1024) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '客户名称',
  `CUST_LEVEL` varchar(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '级别',
  `CUST_DEPT` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '部门',
  `CUST_NOTICE` varchar(1024) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '客户说明',
  `DATA_SOURCE_NOTICE` varchar(1024) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '数据源说明',
  `STATUS` varchar(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '状态',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 8 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '客户定义表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- 初始化-客户定义表
-- ----------------------------

SET FOREIGN_KEY_CHECKS = 1;

-- ----------------------------
-- 2.模型阀值定义表
-- ----------------------------
DROP TABLE IF EXISTS `def_t_model_param`;
CREATE TABLE `def_t_model_param`  (
  `ID` int NOT NULL AUTO_INCREMENT COMMENT '逻辑ID',
  `MODEL_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '模型编号',
  `PARAM_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '参数编号',
  `PARAM_NAME` varchar(1024) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '参数名称',
  `PARAM_VALUE` varchar(1024) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '参数值',
  `PARAM_TYPE` varchar(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '参数类型',
  `STATUS` varchar(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '状态',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '模型阀值定义表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- 初始化-模型阀值定义表
-- ----------------------------
INSERT INTO `def_t_model_param` VALUES (1, 'M001', 'P001', '性别', '男', '1', '1');

SET FOREIGN_KEY_CHECKS = 1;

-- ----------------------------
-- 3.模型指标关系表
-- ----------------------------
DROP TABLE IF EXISTS `def_t_model_rel_index`;
CREATE TABLE `def_t_model_rel_index`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '逻辑ID',
  `model_id` varchar(128) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '模型编号',
  `index_id` varchar(1024) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '指标编号ID',
  `status` varchar(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '状态',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '模型指标定义表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- 初始化-模型指标关系表
-- ----------------------------

SET FOREIGN_KEY_CHECKS = 1;

-- ----------------------------
-- 4.指标定义表
-- ----------------------------
DROP TABLE IF EXISTS `def_t_indexinfo`;
CREATE TABLE `def_t_indexinfo`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '逻辑ID',
  `index_code` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '指标编号',
  `index_name` varchar(1024) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '指标名称',
  `index_type` varchar(6) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '指标分类',
  `index_dim` varchar(1024) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '指标维度',
  `index_unit` varchar(6) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '指标单位',
  `value_list` varchar(1024) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '指标值列表',
  `cal_list` varchar(1024) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '指标计算列表',
  `data_source_notice` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '指标存储数据库',
  `data_tbnm` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '指标存储表名',
  `status` varchar(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '指标状态',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `index_code`(`index_code`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '指标定义表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- 初始化-指标定义表
-- ----------------------------

SET FOREIGN_KEY_CHECKS = 1;

-- ----------------------------
-- 5.作业执行情况表
-- ----------------------------
DROP TABLE IF EXISTS `flw_t_schedule_run_status`;
CREATE TABLE `flw_t_schedule_run_status`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '逻辑ID',
  `CUST_ID` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '隶属客户编号',
  `MODEL_ID` varchar(128) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '模型编号',
  `EXECUTE_STATUS` varchar(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '执行结果状态',
  `EXECUTE_START_TIME` timestamp NOT NULL COMMENT '执行开始时间',
  `EXECUTE_END_TIME` timestamp NOT NULL COMMENT '执行结束时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `CUST_ID`(`CUST_ID`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3618 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '作业执行情况表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- 初始化-作业执行情况表
-- ----------------------------

SET FOREIGN_KEY_CHECKS = 1;

-- ----------------------------
-- 6.实时查询引擎明细表
-- ----------------------------
DROP TABLE IF EXISTS `flw_t_query_log`;
CREATE TABLE `flw_t_query_log`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '逻辑ID',
  `CUST_ID` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '隶属客户编号',
  `MODEL_ID` varchar(128) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '模型编号',
  `EXECUTE_START_TIME` timestamp NOT NULL COMMENT '执行开始时间',
  `EXECUTE_END_TIME` timestamp NOT NULL COMMENT '执行结束时间',
  `current_stage_desc` varchar(1024) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '当前执行阶段描述',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '实时查询引擎明细表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- 初始化-实时查询引擎明细表
-- ----------------------------

SET FOREIGN_KEY_CHECKS = 1;

-- ----------------------------
-- 7.模型定义表
-- ----------------------------
DROP TABLE IF EXISTS `def_t_modelinfo`;
CREATE TABLE `def_t_modelinfo`  (
  `ID` int NOT NULL AUTO_INCREMENT COMMENT '逻辑ID',
  `CUST_ID` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '隶属客户ID',
  `MODEL_ID` varchar(128) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '模型编号',
  `MODEL_NAME` varchar(1024) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '模型名称',
  `MODEL_NOTICE` varchar(1024) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '模型描述',
  `APP_TYPE` varchar(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '场景分类',
  `BUSI_TYPE` varchar(3) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '业务分类',
  `MODEL_LEVEL` varchar(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '模型等级',
  `RULE_INFO` varchar(3000) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '规则说明',
  `RUN_PERIOD` varchar(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '运行周期',
  `APP_SCOPE` varchar(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '应用范围',
  `MODEL_SCRIPT` varchar(5000) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '模型脚本',
  `STATUS` varchar(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '状态',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '模型定义表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- 初始化-模型定义表
-- ----------------------------
INSERT INTO `def_t_modelinfo` VALUES (1, '1', 'M001', '按性别统计操作个数', '按性别统计操作个数', '1', '1', '1', '1', '1', '1', 'P_AUTO_MODEL1', '1');
INSERT INTO `def_t_modelinfo` VALUES (2, '2', 'M002', '只有入参', '只有入参', '1', '1', '1', '1', '1', '1', 'P_AUTO_MODEL2', '1');
INSERT INTO `def_t_modelinfo` VALUES (3, '3', 'M003', '只有出参', '只有出参', '1', '1', '1', '1', '1', '1', 'P_AUTO_MODEL3', '1');
INSERT INTO `def_t_modelinfo` VALUES (4, '4', 'M004', '出入参都有', '出入参都有', '1', '1', '1', '1', '1', '1', 'P_AUTO_MODEL4', '1');

SET FOREIGN_KEY_CHECKS = 1;


-- ----------------------------
-- 8、菜单权限表
-- ----------------------------
-- 模型管理按钮
INSERT INTO `sys_menu` VALUES (2000, '模型管理', 0, 4, 'model', NULL, 1, 0, 'M', '0', '0', NULL, 'model', 'admin', '2021-08-30 14:20:19', '', NULL, '模型管理目录');
INSERT INTO `sys_menu` VALUES (2001, '客户管理', 2000, 1, 'custinfo', 'model/custinfo/index', 1, 0, 'C', '0', '0', 'model:custinfo:list', '#', 'admin', '2021-08-30 14:22:39', '', NULL, '客户管理目录');
INSERT INTO `sys_menu` VALUES (2002, '模型阀值管理', 2000, 2, 'param', 'model/param/index', 1, 0, 'C', '0', '0', 'model:param:list', '#', 'admin', '2021-08-30 14:24:33', '', NULL, '模型阀值管理目录');
INSERT INTO `sys_menu` VALUES (2003, '模型指标关系管理', 2000, 3, 'index', 'model/index/index', 1, 0, 'C', '0', '0', 'model:index:list', '#', 'admin', '2021-08-30 14:25:45', '', NULL, '模型指标关系管理目录');
INSERT INTO `sys_menu` VALUES (2004, '指标管理', 2000, 4, 'indexinfo', 'model/indexinfo/index', 1, 0, 'C', '0', '0', 'model:indexinfo:list', '#', 'admin', '2021-08-30 14:27:12', '', NULL, '指标管理目录');
INSERT INTO `sys_menu` VALUES (2005, '作业执行情况', 2000, 6, 'status', 'model/status/index', 1, 0, 'C', '0', '1', 'model:status:list', '#', 'admin', '2021-08-30 14:30:19', '', NULL, '作业执行情况目录');
INSERT INTO `sys_menu` VALUES (2006, '实时查询引擎明细', 2000, 7, 'log', 'model/log/index', 1, 0, 'C', '0', '1', 'model:log:list', '#', 'admin', '2021-08-30 14:31:43', '', NULL, '实时查询引擎明细目录');
INSERT INTO `sys_menu` VALUES (2007, '模型管理', 2000, 8, 'modelinfo', 'model/modelinfo/index', 1, 0, 'C', '0', '0', 'model:modelinfo:list', '#', 'admin', '2021-08-30 14:33:06', '', NULL, '模型管理目录');
INSERT INTO `sys_menu` VALUES (2013, '接口服务', 2000, 5, 'services', 'model/services/index', 1, 0, 'C', '0', '0', '', '#', 'admin', '2021-08-30 14:33:06', '', NULL, '');

-- ----------------------------
-- 9、字典类型表
-- ----------------------------
INSERT INTO `sys_dict_type` VALUES (110, '级别', 'def_cust_level', '0', 'admin', '2018-03-16 11:33:00', 'ry', '2018-03-16 11:33:00', '客户部门列表');
INSERT INTO `sys_dict_type` VALUES (111, '状态', 'def_cust_status', '0', 'admin', '2021-07-29 09:50:54', 'ry', '2021-07-29 09:50:58', '客户状态列表');
INSERT INTO `sys_dict_type` VALUES (112, '参数类型', 'def_param_type', '0', 'admin', '2021-07-29 15:36:14', 'ry', '2021-07-29 15:36:18', '参数类型列表');
INSERT INTO `sys_dict_type` VALUES (113, '指标单位', 'def_index_unit', '0', 'admin', '2021-07-29 17:18:09', 'ry', '2021-07-29 17:18:15', '指标单位列表');
INSERT INTO `sys_dict_type` VALUES (114, '指标值列表', 'def_index_value', '0', 'admin', '2021-07-30 00:18:28', 'ry', '2021-07-30 00:18:33', '指标值列表');
INSERT INTO `sys_dict_type` VALUES (115, '指标计算列表', 'def_index_cal', '0', 'admin', '2021-07-30 00:24:12', 'ry', '2021-07-30 00:24:17', '指标计算列表');
INSERT INTO `sys_dict_type` VALUES (116, '场景分类', 'def_model_type', '0', 'admin', '2021-07-30 00:49:51', 'ry', '2021-07-30 00:49:55', '场景分类列表');
INSERT INTO `sys_dict_type` VALUES (117, '业务分类', 'def_model_busi', '0', 'admin', '2021-07-30 00:50:42', 'ry', '2021-07-30 00:50:46', '业务分类列表');
INSERT INTO `sys_dict_type` VALUES (118, '模型等级', 'def_model_level', '0', 'admin', '2021-07-30 00:51:27', 'ry', '2021-07-30 00:51:31', '模型等级列表');
INSERT INTO `sys_dict_type` VALUES (119, '运行周期', 'def_model_run', '0', 'admin', '2021-07-30 00:52:12', 'ry', '2021-07-30 00:52:16', '运行周期列表');
INSERT INTO `sys_dict_type` VALUES (120, '部门', 'def_cust_dept', '0', 'admin', '2021-09-02 09:38:06', 'ry', '2021-09-02 09:38:12', '客户部门列表');
INSERT INTO `sys_dict_type` VALUES (121, '指标分类', 'def_index_type', '0', 'admin', '2021-09-02 09:51:14', 'ry', '2021-09-02 09:51:19', '指标分类列表');
INSERT INTO `sys_dict_type` VALUES (122, '指标维度', 'def_index_dim', '0', 'admin', '2021-09-02 09:54:02', 'ry', '2021-09-02 09:54:06', '指标维度列表');
INSERT INTO `sys_dict_type` VALUES (123, '指标存储数据库', 'def_index_source', '0', 'admin', '2021-09-02 10:07:48', 'ry', '2021-09-02 10:07:51', '指标存储数据库');
INSERT INTO `sys_dict_type` VALUES (124, '执行结果状态', 'flw_execute_status', '0', 'admin', '2021-09-02 10:11:31', 'ry', '2021-09-02 10:11:35', '执行结果状态');
INSERT INTO `sys_dict_type` VALUES (125, '应用范围', 'def_model_score', '0', 'admin', '2021-09-02 10:24:01', 'ry', '2021-09-02 10:24:05', '应用范围');

SET FOREIGN_KEY_CHECKS = 1;


-- ----------------------------
-- 10、字典数据表
-- ----------------------------
INSERT INTO `sys_dict_data` VALUES (127, 1, '总行', '0', 'def_cust_level', '', '', 'N', '0', 'admin', '2018-03-16 11:33:00', 'ry', '2018-03-16 11:33:00', '总行');
INSERT INTO `sys_dict_data` VALUES (128, 2, '分行', '1', 'def_cust_level', '', '', 'N', '0', 'admin', '2018-03-16 11:33:00', 'ry', '2018-03-16 11:33:00', '分行');
INSERT INTO `sys_dict_data` VALUES (129, 1, '初始', '0', 'def_cust_status', '', '', 'N', '0', 'admin', '2018-03-16 11:33:00', 'ry', '2018-03-16 11:33:00', '初始');
INSERT INTO `sys_dict_data` VALUES (130, 2, '启用', '1', 'def_cust_status', '', '', 'N', '0', 'admin', '2018-03-16 11:33:00', 'ry', '2018-03-16 11:33:00', '启用');
INSERT INTO `sys_dict_data` VALUES (131, 1, '数字', '0', 'def_param_type', '', '', 'N', '0', 'admin', '2021-07-29 15:37:04', 'ry', '2021-07-29 15:37:08', '数字');
INSERT INTO `sys_dict_data` VALUES (132, 2, '日期', '1', 'def_param_type', '', '', 'N', '0', 'admin', '2021-07-29 15:37:35', 'ry', '2021-07-29 15:37:43', '日期');
INSERT INTO `sys_dict_data` VALUES (133, 1, '元', '0', 'def_index_unit', '', '', 'N', '0', 'admin', '2021-07-29 17:20:23', 'ry', '2021-07-29 17:20:26', '元');
INSERT INTO `sys_dict_data` VALUES (134, 2, '个', '1', 'def_index_unit', '', '', 'N', '0', 'admin', '2021-07-29 17:21:04', 'ry', '2021-07-29 17:21:08', '个');
INSERT INTO `sys_dict_data` VALUES (135, 1, '现值', '0', 'def_index_value', '', '', 'N', '0', 'admin', '2021-07-30 00:19:35', 'ry', '2021-07-30 00:19:39', '现值');
INSERT INTO `sys_dict_data` VALUES (136, 2, '同比', '1', 'def_index_value', '', '', 'N', '0', 'admin', '2021-07-30 00:20:08', 'ry', '2021-07-30 00:20:11', '同比');
INSERT INTO `sys_dict_data` VALUES (137, 3, '环比', '2', 'def_index_value', '', '', 'N', '0', 'admin', '2021-07-30 00:21:28', 'ry', '2021-07-30 00:21:32', '环比');
INSERT INTO `sys_dict_data` VALUES (138, 1, '中位值', '0', 'def_index_cal', '', '', 'N', '0', 'admin', '2021-07-30 00:27:08', 'ry', '2021-07-30 00:27:12', '中位值');
INSERT INTO `sys_dict_data` VALUES (139, 2, '平均值', '1', 'def_index_cal', '', '', 'N', '0', 'admin', '2021-07-30 00:27:42', 'ry', '2021-07-30 00:27:46', '平均值');
INSERT INTO `sys_dict_data` VALUES (140, 1, '实时', '0', 'def_model_type', '', '', 'N', '0', 'admin', '2021-07-30 01:00:40', 'ry', '2021-07-30 01:00:44', '实时');
INSERT INTO `sys_dict_data` VALUES (141, 2, '事中', '1', 'def_model_type', '', '', 'N', '0', 'admin', '2021-07-30 01:01:19', 'ry', '2021-07-30 01:01:23', '事中');
INSERT INTO `sys_dict_data` VALUES (142, 3, '事后', '2', 'def_model_type', '', '', 'N', '0', 'admin', '2021-07-30 01:01:50', 'ry', '2021-07-30 01:01:54', '事后');
INSERT INTO `sys_dict_data` VALUES (143, 1, '个人业务', '0', 'def_model_busi', '', '', 'N', '0', 'admin', '2021-07-30 01:03:20', 'ry', '2021-07-30 01:03:23', '个人业务');
INSERT INTO `sys_dict_data` VALUES (144, 2, '公司业务', '1', 'def_model_busi', '', '', 'N', '0', 'admin', '2021-07-30 01:03:54', 'ry', '2021-07-30 01:03:57', '公司业务');
INSERT INTO `sys_dict_data` VALUES (145, 1, '一', '0', 'def_model_level', '', '', 'N', '0', 'admin', '2021-07-30 01:04:35', 'ry', '2021-07-30 01:04:38', '一');
INSERT INTO `sys_dict_data` VALUES (146, 2, '二', '1', 'def_model_level', '', '', 'N', '0', 'admin', '2021-07-30 01:05:03', 'ry', '2021-07-30 01:05:07', '二');
INSERT INTO `sys_dict_data` VALUES (147, 3, '三', '2', 'def_model_level', '', '', 'N', '0', 'admin', '2021-07-30 01:05:30', 'ry', '2021-07-30 01:05:34', '三');
INSERT INTO `sys_dict_data` VALUES (148, 1, '日', '0', 'def_model_run', '', '', 'N', '0', 'admin', '2021-07-30 01:08:09', 'ry', '2021-07-30 01:08:12', '日');
INSERT INTO `sys_dict_data` VALUES (149, 2, '周', '1', 'def_model_run', '', '', 'N', '0', 'admin', '2021-07-30 01:08:37', 'ry', '2021-07-30 01:08:43', '周');
INSERT INTO `sys_dict_data` VALUES (150, 3, '旬', '2', 'def_model_run', '', '', 'N', '0', 'admin', '2021-07-30 01:09:09', 'ry', '2021-07-30 01:09:14', '旬');
INSERT INTO `sys_dict_data` VALUES (151, 4, '月', '3', 'def_model_run', '', '', 'N', '0', 'admin', '2021-07-30 01:09:37', 'ry', '2021-07-30 01:09:41', '月');
INSERT INTO `sys_dict_data` VALUES (152, 5, '季', '4', 'def_model_run', '', '', 'N', '0', 'admin', '2021-07-30 01:10:07', 'ry', '2021-07-30 01:10:10', '季');
INSERT INTO `sys_dict_data` VALUES (153, 6, '年', '5', 'def_model_run', '', '', 'N', '0', 'admin', '2021-07-30 01:10:37', 'ry', '2021-07-30 01:10:42', '年');
INSERT INTO `sys_dict_data` VALUES (154, 1, '运营管理', '0', 'def_cust_dept', '', '', 'N', '0', 'admin', '2021-09-02 09:39:32', 'ry', '2021-09-02 09:39:36', '运营管理');
INSERT INTO `sys_dict_data` VALUES (155, 2, '公司业务部', '1', 'def_cust_dept', '', '', 'N', '0', 'admin', '2021-09-02 09:42:17', 'ry', '2021-09-02 09:42:23', '公司业务部');
INSERT INTO `sys_dict_data` VALUES (156, 1, '指标分类一', '0', 'def_index_type', '', '', 'N', '0', 'admin', '2021-09-02 09:56:23', 'ry', '2021-09-02 09:56:27', '指标分类一');
INSERT INTO `sys_dict_data` VALUES (157, 2, '指标分类二', '1', 'def_index_type', '', '', 'N', '0', 'admin', '2021-09-02 09:57:10', 'ry', '2021-09-02 09:57:14', '指标分类二');
INSERT INTO `sys_dict_data` VALUES (158, 3, '指标分类三', '2', 'def_index_type', '', '', 'N', '0', 'admin', '2021-09-02 09:57:40', 'ry', '2021-09-02 09:57:44', '指标分类三');
INSERT INTO `sys_dict_data` VALUES (159, 1, '指标维度一', '0', 'def_index_dim', '', '', 'N', '0', 'admin', '2021-09-02 09:58:21', 'ry', '2021-09-02 09:58:25', '指标维度一');
INSERT INTO `sys_dict_data` VALUES (160, 2, '指标维度二', '1', 'def_index_dim', '', '', 'N', '0', 'admin', '2021-09-02 09:58:52', 'ry', '2021-09-02 09:58:54', '指标维度二');
INSERT INTO `sys_dict_data` VALUES (161, 3, '指标维度三', '2', 'def_index_dim', '', '', 'N', '0', 'admin', '2021-09-02 09:59:18', 'ry', '2021-09-02 09:59:21', '指标维度三');
INSERT INTO `sys_dict_data` VALUES (162, 1, 'oracle', '0', 'def_index_source', '', '', 'N', '0', 'admin', '2021-09-02 10:06:00', 'ry', '2021-09-02 10:06:03', 'oracle');
INSERT INTO `sys_dict_data` VALUES (163, 2, 'mysql', '1', 'def_index_source', '', '', 'N', '0', 'admin', '2021-09-02 10:06:48', 'ry', '2021-09-02 10:06:51', 'mysql');
INSERT INTO `sys_dict_data` VALUES (164, 1, '9', '0', 'flw_execute_status', '', '', 'N', '0', 'admin', '2021-09-02 10:12:20', 'ry', '2021-09-02 10:12:24', '初始状态');
INSERT INTO `sys_dict_data` VALUES (165, 2, '1', '1', 'flw_execute_status', '', '', 'N', '0', 'admin', '2021-09-02 10:12:50', 'ry', '2021-09-02 10:12:53', '执行成功');
INSERT INTO `sys_dict_data` VALUES (166, 1, '总行', '0', 'def_model_score', '', '', 'N', '0', 'admin', '2021-09-02 10:25:18', 'ry', '2021-09-02 10:25:22', '总行');
INSERT INTO `sys_dict_data` VALUES (167, 2, '分行', '1', 'def_model_score', '', '', 'N', '0', 'admin', '2021-09-02 10:28:10', 'ry', '2021-09-02 10:28:14', '分行');

SET FOREIGN_KEY_CHECKS = 1;

INSERT INTO `sys_job` (`job_id`, `job_name`, `job_group`, `invoke_target`, `cron_expression`, `misfire_policy`, `concurrent`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (100, '模拟测试文件导入数据', 'DEFAULT', 'subDemoTask01.start(\'d:\\\\src_t_index_info.txt\')', '0/20 * * * * ?', '3', '1', '1', 'admin', '2021-09-02 11:27:00', 'admin', '2021-09-02 11:56:07', '');

create table inter_services  (
         table_id  	    varchar(32)     not null            comment '逻辑主键',
         req_name       varchar(100)        default null    comment '接口名称',
         req_url   	    varchar(255)        default null    comment '请求地址',
         req_way   	    varchar(10)         default null    comment '请求方式',
         req_message    text                                comment '请求报文',
         remark 		varchar(200)        default null    comment '接口说明',
         create_by 	    varchar(64)         default null    comment '创建者',
         create_time    datetime(0)         default null    comment '创建时间',
         update_by 	    varchar(64)         default null    comment '更新者',
         update_time    datetime(0)         default null    comment '更新时间',
         primary key (table_id)
) ENGINE = InnoDB  comment = '接口服务表';
