-- ----------------------------
-- 20、指标数据表
-- ----------------------------
drop table if exists DAT_T_INDEX_INFO;
create table DAT_T_INDEX_INFO
(
    ID                 serial,
    TIME_TYPE          VARCHAR(32),
    TIMESTRING         VARCHAR(32),
    INDEX_CODE         VARCHAR(36),
    INDEX_NAME         VARCHAR(36),
    INDEX_VALUE        numeric(34, 4),
    BR_CODE            VARCHAR(36),
    BR_NAME            VARCHAR(900),
    BR_LEVEL           VARCHAR(20),
    UP_BR_CODE         VARCHAR(36),
    UP_BR_NAME         VARCHAR(900),
    CUSTOMER_CD        VARCHAR(90),
    CUSTOMER_NM        VARCHAR(900),
    TTSHAST_TPLV_CGYCD VARCHAR(900),
    TTSHAST_TPLV_CGYNM VARCHAR(900),
    primary key (ID)
);

comment
on table DAT_T_INDEX_INFO is '指标数据表';
comment
on column DAT_T_INDEX_INFO.ID is '逻辑ID';
comment
on column DAT_T_INDEX_INFO.TIME_TYPE is '时间类型';
comment
on column DAT_T_INDEX_INFO.TIMESTRING is '时间';
comment
on column DAT_T_INDEX_INFO.INDEX_CODE is '指标编号';
comment
on column DAT_T_INDEX_INFO.INDEX_NAME is '指标名称';
comment
on column DAT_T_INDEX_INFO.INDEX_VALUE is '指标值';
comment
on column DAT_T_INDEX_INFO.BR_CODE is '机构编号';
comment
on column DAT_T_INDEX_INFO.BR_NAME is '机构名称';
comment
on column DAT_T_INDEX_INFO.BR_LEVEL is '机构层';
comment
on column DAT_T_INDEX_INFO.UP_BR_CODE is '上级机构编号';
comment
on column DAT_T_INDEX_INFO.UP_BR_NAME is '上级机构名称';
comment
on column DAT_T_INDEX_INFO.CUSTOMER_CD is '客户编号';
comment
on column DAT_T_INDEX_INFO.CUSTOMER_NM is '客户名称';
comment
on column DAT_T_INDEX_INFO.TTSHAST_TPLV_CGYCD is '资产类型编号';
comment
on column DAT_T_INDEX_INFO.TTSHAST_TPLV_CGYNM is '资产类型名称';

-- ----------------------------
-- 20、指标数据源表
-- ----------------------------
drop table if exists SRC_T_INDEX_INFO;
create table SRC_T_INDEX_INFO
(
    ID                 serial,
    TX_DATE            VARCHAR(32),
    AMT                numeric(34, 4),
    SUM1               INT,
    LOAN_AMT           numeric(34, 4),
    BR_CODE            VARCHAR(36),
    BR_NAME            VARCHAR(900),
    BR_LEVEL           VARCHAR(20),
    UP_BR_CODE         VARCHAR(36),
    UP_BR_NAME         VARCHAR(900),
    CUSTOMER_CD        VARCHAR(90),
    CUSTOMER_NM        VARCHAR(900),
    TTSHAST_TPLV_CGYCD VARCHAR(900),
    TTSHAST_TPLV_CGYNM VARCHAR(900),
    primary key (ID)
);

comment
on table SRC_T_INDEX_INFO is '指标数据源表';
comment
on column SRC_T_INDEX_INFO.ID is '逻辑ID';
comment
on column SRC_T_INDEX_INFO.TX_DATE is '交易日期';
comment
on column SRC_T_INDEX_INFO.AMT is '交易金额';
comment
on column SRC_T_INDEX_INFO.SUM1 is '开户数';
comment
on column SRC_T_INDEX_INFO.LOAN_AMT is '贷款余额';
comment
on column SRC_T_INDEX_INFO.BR_CODE is '机构编号';
comment
on column SRC_T_INDEX_INFO.BR_NAME is '机构名称';
comment
on column SRC_T_INDEX_INFO.BR_LEVEL is '机构层级';
comment
on column SRC_T_INDEX_INFO.UP_BR_CODE is '上级机构编号';
comment
on column SRC_T_INDEX_INFO.UP_BR_NAME is '上级机构名称';
comment
on column SRC_T_INDEX_INFO.CUSTOMER_CD is '客户编号';
comment
on column SRC_T_INDEX_INFO.CUSTOMER_NM is '客户名称';
comment
on column SRC_T_INDEX_INFO.TTSHAST_TPLV_CGYCD is '资产类型编号';
comment
on column SRC_T_INDEX_INFO.TTSHAST_TPLV_CGYNM is '资产类型名称';

-- ----------------------------
-- 1.客户定义表
-- ----------------------------
DROP TABLE IF EXISTS def_t_custinfo;
CREATE TABLE def_t_custinfo
(
    ID                 serial,
    CUST_ID            varchar(32),
    CUST_NAME          varchar(1024),
    CUST_LEVEL         varchar(1),
    CUST_DEPT          varchar(10),
    CUST_NOTICE        varchar(1024),
    DATA_SOURCE_NOTICE varchar(1024),
    STATUS             varchar(1),
    PRIMARY KEY (ID)
);

comment
on table def_t_custinfo is '客户定义表';
comment
on column def_t_custinfo.ID is '逻辑ID';
comment
on column def_t_custinfo.CUST_ID is '系统编号';
comment
on column def_t_custinfo.CUST_NAME is '系统名称';
comment
on column def_t_custinfo.CUST_LEVEL is '级别';
comment
on column def_t_custinfo.CUST_DEPT is '部门';
comment
on column def_t_custinfo.CUST_NOTICE is '系统说明';
comment
on column def_t_custinfo.DATA_SOURCE_NOTICE is '接入系统密码';
comment
on column def_t_custinfo.STATUS is '系统运行状态';

-- ----------------------------
-- 初始化-客户定义表
-- ----------------------------



-- ----------------------------
-- 2.模型阀值定义表
-- ----------------------------
DROP TABLE IF EXISTS def_t_model_param;
CREATE TABLE def_t_model_param
(
    ID          serial,
    MODEL_ID    varchar(64),
    PARAM_ID    varchar(64),
    PARAM_NAME  varchar(1024),
    PARAM_VALUE varchar(1024),
    PARAM_TYPE  varchar(1),
    STATUS      varchar(1),
    PRIMARY KEY (ID)
);

comment
on table def_t_model_param is '模型阀值定义表';
comment
on column def_t_model_param.ID is '逻辑ID';
comment
on column def_t_model_param.MODEL_ID is '模型编号';
comment
on column def_t_model_param.PARAM_ID is '参数编号';
comment
on column def_t_model_param.PARAM_NAME is '参数名称';
comment
on column def_t_model_param.PARAM_VALUE is '参数值';
comment
on column def_t_model_param.PARAM_TYPE is '参数类型';
comment
on column def_t_model_param.STATUS is '状态';

-- ----------------------------
-- 初始化-模型阀值定义表
-- ----------------------------
INSERT INTO def_t_model_param
VALUES (1, 'M001', 'P001', '性别', '男', '1', '1');



-- ----------------------------
-- 3.模型指标关系表
-- ----------------------------
DROP TABLE IF EXISTS def_t_model_rel_index;
CREATE TABLE def_t_model_rel_index
(
    id       serial,
    model_id varchar(128),
    index_id varchar(1024),
    status   varchar(1),
    PRIMARY KEY (id)
);

comment
on table def_t_model_rel_index is '模型指标关系表';
comment
on column def_t_model_rel_index.id is '逻辑ID';
comment
on column def_t_model_rel_index.model_id is '模型编号';
comment
on column def_t_model_rel_index.index_id is '指标编号ID';
comment
on column def_t_model_rel_index.status is '状态';

-- ----------------------------
-- 初始化-模型指标关系表
-- ----------------------------



-- ----------------------------
-- 4.指标定义表
-- ----------------------------
DROP TABLE IF EXISTS def_t_indexinfo;
CREATE TABLE def_t_indexinfo
(
    id                 serial,
    index_code         varchar(32),
    index_name         varchar(1024),
    index_type         varchar(6),
    index_dim          varchar(1024),
    index_unit         varchar(6),
    value_list         varchar(1024),
    cal_list           varchar(1024),
    data_source_notice varchar(100),
    data_tbnm          varchar(100),
    status             varchar(1),
    PRIMARY KEY (id)
);
CREATE
INDEX def_t_indexinfo_index_code_index ON def_t_indexinfo(index_code);

comment
on table def_t_indexinfo is '指标定义表';
comment
on column def_t_indexinfo.id is '逻辑ID';
comment
on column def_t_indexinfo.index_code is '指标编号';
comment
on column def_t_indexinfo.index_name is '指标名称';
comment
on column def_t_indexinfo.index_type is '指标分类';
comment
on column def_t_indexinfo.index_dim is '指标维度';
comment
on column def_t_indexinfo.index_unit is '指标单位';
comment
on column def_t_indexinfo.value_list is '指标值列表';
comment
on column def_t_indexinfo.cal_list is '指标计算列表';
comment
on column def_t_indexinfo.data_source_notice is '指标存储数据库';
comment
on column def_t_indexinfo.data_tbnm is '指标存储表名';
comment
on column def_t_indexinfo.status is '指标状态';


-- ----------------------------
-- 初始化-指标定义表
-- ----------------------------



-- ----------------------------
-- 5.作业执行情况表
-- ----------------------------
DROP TABLE IF EXISTS flw_t_schedule_run_status;
CREATE TABLE flw_t_schedule_run_status
(
    id                 serial,
    CUST_ID            varchar(32),
    MODEL_ID           varchar(128),
    EXECUTE_STATUS     varchar(1),
    EXECUTE_START_TIME timestamp NOT NULL,
    EXECUTE_END_TIME   timestamp NOT NULL,
    PRIMARY KEY (id)
);

CREATE
INDEX flw_t_schedule_run_status_CUST_ID_index ON flw_t_schedule_run_status(CUST_ID);

comment
on table flw_t_schedule_run_status is '作业执行情况表';
comment
on column flw_t_schedule_run_status.id is '逻辑ID';
comment
on column flw_t_schedule_run_status.CUST_ID is '隶属客户编号';
comment
on column flw_t_schedule_run_status.MODEL_ID is '模型编号';
comment
on column flw_t_schedule_run_status.EXECUTE_STATUS is '执行结果状态';
comment
on column flw_t_schedule_run_status.EXECUTE_START_TIME is '执行开始时间';
comment
on column flw_t_schedule_run_status.EXECUTE_END_TIME is '执行结束时间';

-- ----------------------------
-- 初始化-作业执行情况表
-- ----------------------------



-- ----------------------------
-- 6.实时查询引擎明细表
-- ----------------------------
DROP TABLE IF EXISTS flw_t_query_log;
CREATE TABLE flw_t_query_log
(
    id                 serial,
    CUST_ID            varchar(32),
    MODEL_ID           varchar(128),
    EXECUTE_START_TIME timestamp NOT NULL,
    EXECUTE_END_TIME   timestamp NOT NULL,
    current_stage_desc varchar(1024),
    PRIMARY KEY (id)
);

comment
on table flw_t_query_log is '作业执行情况表';
comment
on column flw_t_query_log.id is '逻辑ID';
comment
on column flw_t_query_log.CUST_ID is '隶属客户编号';
comment
on column flw_t_query_log.MODEL_ID is '模型编号';
comment
on column flw_t_query_log.EXECUTE_START_TIME is '执行开始时间';
comment
on column flw_t_query_log.EXECUTE_END_TIME is '执行结束时间';
comment
on column flw_t_query_log.current_stage_desc is '当前执行阶段描述';

-- ----------------------------
-- 初始化-实时查询引擎明细表
-- ----------------------------



-- ----------------------------
-- 7.模型定义表
-- ----------------------------
DROP TABLE IF EXISTS def_t_modelinfo;
CREATE TABLE def_t_modelinfo
(
    ID           serial,
    CUST_ID      varchar(32),
    MODEL_ID     varchar(128),
    MODEL_NAME   varchar(1024),
    MODEL_NOTICE varchar(1024),
    APP_TYPE     varchar(1),
    BUSI_TYPE    varchar(3),
    MODEL_LEVEL  varchar(1),
    RULE_INFO    varchar(3000),
    RUN_PERIOD   varchar(1),
    APP_SCOPE    varchar(1),
    MODEL_SCRIPT varchar(5000),
    STATUS       varchar(1),
    PRIMARY KEY (ID)
);

comment
on table def_t_modelinfo is '模型定义表';
comment
on column def_t_modelinfo.ID is '逻辑ID';
comment
on column def_t_modelinfo.CUST_ID is '隶属客户ID';
comment
on column def_t_modelinfo.MODEL_ID is '模型编号';
comment
on column def_t_modelinfo.MODEL_NAME is '模型名称';
comment
on column def_t_modelinfo.MODEL_NOTICE is '模型描述';
comment
on column def_t_modelinfo.APP_TYPE is '场景分类';
comment
on column def_t_modelinfo.BUSI_TYPE is '业务分类';
comment
on column def_t_modelinfo.BUSI_TYPE is '模型等级';
comment
on column def_t_modelinfo.RULE_INFO is '规则说明';
comment
on column def_t_modelinfo.RUN_PERIOD is '运行周期';
comment
on column def_t_modelinfo.APP_SCOPE is '应用范围';
comment
on column def_t_modelinfo.MODEL_SCRIPT is '模型脚本';
comment
on column def_t_modelinfo.STATUS is '状态';

-- ----------------------------
-- 初始化-模型定义表
-- ----------------------------
INSERT INTO def_t_modelinfo
VALUES (1, '1', 'M001', '按性别统计操作个数', '按性别统计操作个数', '1', '1', '1', '1', '1', '1', 'P_AUTO_MODEL1', '1');
INSERT INTO def_t_modelinfo
VALUES (2, '2', 'M002', '只有入参', '只有入参', '1', '1', '1', '1', '1', '1', 'P_AUTO_MODEL2', '1');
INSERT INTO def_t_modelinfo
VALUES (3, '3', 'M003', '只有出参', '只有出参', '1', '1', '1', '1', '1', '1', 'P_AUTO_MODEL3', '1');
INSERT INTO def_t_modelinfo
VALUES (4, '4', 'M004', '出入参都有', '出入参都有', '1', '1', '1', '1', '1', '1', 'P_AUTO_MODEL4', '1');



-- ----------------------------
-- 8、菜单权限表
-- ----------------------------
-- 模型管理按钮
INSERT INTO sys_menu
VALUES (2000, '模型管理', 0, 4, 'model', NULL, 1, 0, 'M', '0', '0', NULL, 'model', 'admin', '2021-08-30 14:20:19', '', NULL,
        '模型管理目录');
INSERT INTO sys_menu
VALUES (2001, '客户管理', 2000, 1, 'custinfo', 'model/custinfo/index', 1, 0, 'C', '0', '0', 'model:custinfo:list', '#',
        'admin', '2021-08-30 14:22:39', '', NULL, '客户管理目录');
INSERT INTO sys_menu
VALUES (2002, '模型阀值管理', 2000, 2, 'param', 'model/param/index', 1, 0, 'C', '0', '0', 'model:param:list', '#', 'admin',
        '2021-08-30 14:24:33', '', NULL, '模型阀值管理目录');
INSERT INTO sys_menu
VALUES (2003, '模型指标关系管理', 2000, 3, 'index', 'model/index/index', 1, 0, 'C', '0', '0', 'model:index:list', '#', 'admin',
        '2021-08-30 14:25:45', '', NULL, '模型指标关系管理目录');
INSERT INTO sys_menu
VALUES (2004, '指标管理', 2000, 4, 'indexinfo', 'model/indexinfo/index', 1, 0, 'C', '0', '0', 'model:indexinfo:list', '#',
        'admin', '2021-08-30 14:27:12', '', NULL, '指标管理目录');
INSERT INTO sys_menu
VALUES (2005, '作业执行情况', 2000, 5, 'status', 'model/status/index', 1, 0, 'C', '0', '0', 'model:status:list', '#', 'admin',
        '2021-08-30 14:30:19', '', NULL, '作业执行情况目录');
INSERT INTO sys_menu
VALUES (2006, '实时查询引擎明细', 2000, 6, 'log', 'model/log/index', 1, 0, 'C', '0', '0', 'model:log:list', '#', 'admin',
        '2021-08-30 14:31:43', '', NULL, '实时查询引擎明细目录');
INSERT INTO sys_menu
VALUES (2007, '模型管理', 2000, 7, 'modelinfo', 'model/modelinfo/index', 1, 0, 'C', '0', '0', 'model:modelinfo:list', '#',
        'admin', '2021-08-30 14:33:06', '', NULL, '模型管理目录');
INSERT INTO sys_menu
VALUES (2008, '工作流', 0, 5, 'workFlow', NULL, 1, 0, 'M', '0', '0', '', 'sentinel', 'admin', '2021-10-21 09:37:00',
        'admin', '2021-10-25 14:24:53', '');
INSERT INTO sys_menu
VALUES (2009, '流程定义表', 2008, 2, 'processDefinition', 'workFlow/processDefinition/index', 1, 0, 'C', '0', '0', '',
        'chart', 'admin', '2021-10-21 09:38:30', 'admin', '2021-10-25 14:30:22', '');
INSERT INTO sys_menu
VALUES (2010, '产品定义表', 2008, 1, 'productDefinition', 'workFlow/productDefinition/index', 1, 0, 'C', '0', '0', '',
        'color', 'admin', '2021-10-21 09:46:37', 'admin', '2021-10-25 14:30:18', '');
INSERT INTO sys_menu
VALUES (2011, '工作流实例', 2008, 4, 'masterSheet', 'workFlow/masterSheet/index', 1, 0, 'C', '0', '0', '', 'time-range',
        'admin', '2021-10-21 11:26:50', 'admin', '2021-10-25 14:27:31', '');
INSERT INTO sys_menu
VALUES (2012, '工作流定义', 2008, 3, 'localWorkFlow', 'workFlow/localWorkFlow/index', 1, 0, 'C', '0', '0', '', 'dict',
        'admin', '2021-10-22 10:04:42', 'admin', '2021-10-25 14:27:35', '');


-- ----------------------------
-- 9、字典类型表
-- ----------------------------
INSERT INTO sys_dict_type
VALUES (110, '级别', 'def_cust_level', '0', 'admin', '2018-03-16 11:33:00', 'ry', '2018-03-16 11:33:00', '客户部门列表');
INSERT INTO sys_dict_type
VALUES (111, '状态', 'def_cust_status', '0', 'admin', '2021-07-29 09:50:54', 'ry', '2021-07-29 09:50:58', '客户状态列表');
INSERT INTO sys_dict_type
VALUES (112, '参数类型', 'def_param_type', '0', 'admin', '2021-07-29 15:36:14', 'ry', '2021-07-29 15:36:18', '参数类型列表');
INSERT INTO sys_dict_type
VALUES (113, '指标单位', 'def_index_unit', '0', 'admin', '2021-07-29 17:18:09', 'ry', '2021-07-29 17:18:15', '指标单位列表');
INSERT INTO sys_dict_type
VALUES (114, '指标值列表', 'def_index_value', '0', 'admin', '2021-07-30 00:18:28', 'ry', '2021-07-30 00:18:33', '指标值列表');
INSERT INTO sys_dict_type
VALUES (115, '指标计算列表', 'def_index_cal', '0', 'admin', '2021-07-30 00:24:12', 'ry', '2021-07-30 00:24:17', '指标计算列表');
INSERT INTO sys_dict_type
VALUES (116, '场景分类', 'def_model_type', '0', 'admin', '2021-07-30 00:49:51', 'ry', '2021-07-30 00:49:55', '场景分类列表');
INSERT INTO sys_dict_type
VALUES (117, '业务分类', 'def_model_busi', '0', 'admin', '2021-07-30 00:50:42', 'ry', '2021-07-30 00:50:46', '业务分类列表');
INSERT INTO sys_dict_type
VALUES (118, '模型等级', 'def_model_level', '0', 'admin', '2021-07-30 00:51:27', 'ry', '2021-07-30 00:51:31', '模型等级列表');
INSERT INTO sys_dict_type
VALUES (119, '运行周期', 'def_model_run', '0', 'admin', '2021-07-30 00:52:12', 'ry', '2021-07-30 00:52:16', '运行周期列表');
INSERT INTO sys_dict_type
VALUES (120, '部门', 'def_cust_dept', '0', 'admin', '2021-09-02 09:38:06', 'ry', '2021-09-02 09:38:12', '客户部门列表');
INSERT INTO sys_dict_type
VALUES (121, '指标分类', 'def_index_type', '0', 'admin', '2021-09-02 09:51:14', 'ry', '2021-09-02 09:51:19', '指标分类列表');
INSERT INTO sys_dict_type
VALUES (122, '指标维度', 'def_index_dim', '0', 'admin', '2021-09-02 09:54:02', 'ry', '2021-09-02 09:54:06', '指标维度列表');
INSERT INTO sys_dict_type
VALUES (123, '指标存储数据库', 'def_index_source', '0', 'admin', '2021-09-02 10:07:48', 'ry', '2021-09-02 10:07:51',
        '指标存储数据库');
INSERT INTO sys_dict_type
VALUES (124, '执行结果状态', 'flw_execute_status', '0', 'admin', '2021-09-02 10:11:31', 'ry', '2021-09-02 10:11:35',
        '执行结果状态');
INSERT INTO sys_dict_type
VALUES (125, '应用范围', 'def_model_score', '0', 'admin', '2021-09-02 10:24:01', 'ry', '2021-09-02 10:24:05', '应用范围');
INSERT INTO sys_dict_type
VALUES (126, '任务状态', 'task_status', '0', 'admin', '2021-10-21 15:32:00', 'ry', '2021-10-21 15:32:00', '任务状态');
INSERT INTO sys_dict_type
VALUES (127, '工作流状态', 'workflow_status', '0', 'admin', '2021-10-22 10:51:47', '', NULL, '工作流状态');



-- ----------------------------
-- 10、字典数据表
-- ----------------------------
INSERT INTO sys_dict_data
VALUES (127, 1, '总行', '0', 'def_cust_level', '', '', 'N', '0', 'admin', '2018-03-16 11:33:00', 'ry',
        '2018-03-16 11:33:00', '总行');
INSERT INTO sys_dict_data
VALUES (128, 2, '分行', '1', 'def_cust_level', '', '', 'N', '0', 'admin', '2018-03-16 11:33:00', 'ry',
        '2018-03-16 11:33:00', '分行');
INSERT INTO sys_dict_data
VALUES (129, 1, '初始', '0', 'def_cust_status', '', '', 'N', '0', 'admin', '2018-03-16 11:33:00', 'ry',
        '2018-03-16 11:33:00', '初始');
INSERT INTO sys_dict_data
VALUES (130, 2, '启用', '1', 'def_cust_status', '', '', 'N', '0', 'admin', '2018-03-16 11:33:00', 'ry',
        '2018-03-16 11:33:00', '启用');
INSERT INTO sys_dict_data
VALUES (131, 1, '数字', '0', 'def_param_type', '', '', 'N', '0', 'admin', '2021-07-29 15:37:04', 'ry',
        '2021-07-29 15:37:08', '数字');
INSERT INTO sys_dict_data
VALUES (132, 2, '日期', '1', 'def_param_type', '', '', 'N', '0', 'admin', '2021-07-29 15:37:35', 'ry',
        '2021-07-29 15:37:43', '日期');
INSERT INTO sys_dict_data
VALUES (133, 1, '元', '0', 'def_index_unit', '', '', 'N', '0', 'admin', '2021-07-29 17:20:23', 'ry',
        '2021-07-29 17:20:26', '元');
INSERT INTO sys_dict_data
VALUES (134, 2, '个', '1', 'def_index_unit', '', '', 'N', '0', 'admin', '2021-07-29 17:21:04', 'ry',
        '2021-07-29 17:21:08', '个');
INSERT INTO sys_dict_data
VALUES (135, 1, '现值', '0', 'def_index_value', '', '', 'N', '0', 'admin', '2021-07-30 00:19:35', 'ry',
        '2021-07-30 00:19:39', '现值');
INSERT INTO sys_dict_data
VALUES (136, 2, '同比', '1', 'def_index_value', '', '', 'N', '0', 'admin', '2021-07-30 00:20:08', 'ry',
        '2021-07-30 00:20:11', '同比');
INSERT INTO sys_dict_data
VALUES (137, 3, '环比', '2', 'def_index_value', '', '', 'N', '0', 'admin', '2021-07-30 00:21:28', 'ry',
        '2021-07-30 00:21:32', '环比');
INSERT INTO sys_dict_data
VALUES (138, 1, '中位值', '0', 'def_index_cal', '', '', 'N', '0', 'admin', '2021-07-30 00:27:08', 'ry',
        '2021-07-30 00:27:12', '中位值');
INSERT INTO sys_dict_data
VALUES (139, 2, '平均值', '1', 'def_index_cal', '', '', 'N', '0', 'admin', '2021-07-30 00:27:42', 'ry',
        '2021-07-30 00:27:46', '平均值');
INSERT INTO sys_dict_data
VALUES (140, 1, '实时', '0', 'def_model_type', '', '', 'N', '0', 'admin', '2021-07-30 01:00:40', 'ry',
        '2021-07-30 01:00:44', '实时');
INSERT INTO sys_dict_data
VALUES (141, 2, '事中', '1', 'def_model_type', '', '', 'N', '0', 'admin', '2021-07-30 01:01:19', 'ry',
        '2021-07-30 01:01:23', '事中');
INSERT INTO sys_dict_data
VALUES (142, 3, '事后', '2', 'def_model_type', '', '', 'N', '0', 'admin', '2021-07-30 01:01:50', 'ry',
        '2021-07-30 01:01:54', '事后');
INSERT INTO sys_dict_data
VALUES (143, 1, '个人业务', '0', 'def_model_busi', '', '', 'N', '0', 'admin', '2021-07-30 01:03:20', 'ry',
        '2021-07-30 01:03:23', '个人业务');
INSERT INTO sys_dict_data
VALUES (144, 2, '公司业务', '1', 'def_model_busi', '', '', 'N', '0', 'admin', '2021-07-30 01:03:54', 'ry',
        '2021-07-30 01:03:57', '公司业务');
INSERT INTO sys_dict_data
VALUES (145, 1, '一', '0', 'def_model_level', '', '', 'N', '0', 'admin', '2021-07-30 01:04:35', 'ry',
        '2021-07-30 01:04:38', '一');
INSERT INTO sys_dict_data
VALUES (146, 2, '二', '1', 'def_model_level', '', '', 'N', '0', 'admin', '2021-07-30 01:05:03', 'ry',
        '2021-07-30 01:05:07', '二');
INSERT INTO sys_dict_data
VALUES (147, 3, '三', '2', 'def_model_level', '', '', 'N', '0', 'admin', '2021-07-30 01:05:30', 'ry',
        '2021-07-30 01:05:34', '三');
INSERT INTO sys_dict_data
VALUES (148, 1, '日', '0', 'def_model_run', '', '', 'N', '0', 'admin', '2021-07-30 01:08:09', 'ry',
        '2021-07-30 01:08:12', '日');
INSERT INTO sys_dict_data
VALUES (149, 2, '周', '1', 'def_model_run', '', '', 'N', '0', 'admin', '2021-07-30 01:08:37', 'ry',
        '2021-07-30 01:08:43', '周');
INSERT INTO sys_dict_data
VALUES (150, 3, '旬', '2', 'def_model_run', '', '', 'N', '0', 'admin', '2021-07-30 01:09:09', 'ry',
        '2021-07-30 01:09:14', '旬');
INSERT INTO sys_dict_data
VALUES (151, 4, '月', '3', 'def_model_run', '', '', 'N', '0', 'admin', '2021-07-30 01:09:37', 'ry',
        '2021-07-30 01:09:41', '月');
INSERT INTO sys_dict_data
VALUES (152, 5, '季', '4', 'def_model_run', '', '', 'N', '0', 'admin', '2021-07-30 01:10:07', 'ry',
        '2021-07-30 01:10:10', '季');
INSERT INTO sys_dict_data
VALUES (153, 6, '年', '5', 'def_model_run', '', '', 'N', '0', 'admin', '2021-07-30 01:10:37', 'ry',
        '2021-07-30 01:10:42', '年');
INSERT INTO sys_dict_data
VALUES (154, 1, '运营管理', '0', 'def_cust_dept', '', '', 'N', '0', 'admin', '2021-09-02 09:39:32', 'ry',
        '2021-09-02 09:39:36', '运营管理');
INSERT INTO sys_dict_data
VALUES (155, 2, '公司业务部', '1', 'def_cust_dept', '', '', 'N', '0', 'admin', '2021-09-02 09:42:17', 'ry',
        '2021-09-02 09:42:23', '公司业务部');
INSERT INTO sys_dict_data
VALUES (156, 1, '指标分类一', '0', 'def_index_type', '', '', 'N', '0', 'admin', '2021-09-02 09:56:23', 'ry',
        '2021-09-02 09:56:27', '指标分类一');
INSERT INTO sys_dict_data
VALUES (157, 2, '指标分类二', '1', 'def_index_type', '', '', 'N', '0', 'admin', '2021-09-02 09:57:10', 'ry',
        '2021-09-02 09:57:14', '指标分类二');
INSERT INTO sys_dict_data
VALUES (158, 3, '指标分类三', '2', 'def_index_type', '', '', 'N', '0', 'admin', '2021-09-02 09:57:40', 'ry',
        '2021-09-02 09:57:44', '指标分类三');
INSERT INTO sys_dict_data
VALUES (159, 1, '指标维度一', '0', 'def_index_dim', '', '', 'N', '0', 'admin', '2021-09-02 09:58:21', 'ry',
        '2021-09-02 09:58:25', '指标维度一');
INSERT INTO sys_dict_data
VALUES (160, 2, '指标维度二', '1', 'def_index_dim', '', '', 'N', '0', 'admin', '2021-09-02 09:58:52', 'ry',
        '2021-09-02 09:58:54', '指标维度二');
INSERT INTO sys_dict_data
VALUES (161, 3, '指标维度三', '2', 'def_index_dim', '', '', 'N', '0', 'admin', '2021-09-02 09:59:18', 'ry',
        '2021-09-02 09:59:21', '指标维度三');
INSERT INTO sys_dict_data
VALUES (162, 1, 'oracle', '0', 'def_index_source', '', '', 'N', '0', 'admin', '2021-09-02 10:06:00', 'ry',
        '2021-09-02 10:06:03', 'oracle');
INSERT INTO sys_dict_data
VALUES (163, 2, 'mysql', '1', 'def_index_source', '', '', 'N', '0', 'admin', '2021-09-02 10:06:48', 'ry',
        '2021-09-02 10:06:51', 'mysql');
INSERT INTO sys_dict_data
VALUES (164, 1, '9', '0', 'flw_execute_status', '', '', 'N', '0', 'admin', '2021-09-02 10:12:20', 'ry',
        '2021-09-02 10:12:24', '初始状态');
INSERT INTO sys_dict_data
VALUES (165, 2, '1', '1', 'flw_execute_status', '', '', 'N', '0', 'admin', '2021-09-02 10:12:50', 'ry',
        '2021-09-02 10:12:53', '执行成功');
INSERT INTO sys_dict_data
VALUES (166, 1, '总行', '0', 'def_model_score', '', '', 'N', '0', 'admin', '2021-09-02 10:25:18', 'ry',
        '2021-09-02 10:25:22', '总行');
INSERT INTO sys_dict_data
VALUES (167, 2, '分行', '1', 'def_model_score', '', '', 'N', '0', 'admin', '2021-09-02 10:28:10', 'ry',
        '2021-09-02 10:28:14', '分行');
INSERT INTO sys_dict_data
VALUES (168, 1, '待撮合', '1', 'task_status', '', '', 'N', '0', 'admin', '2021-10-21 15:32:00', 'ry',
        '2021-10-21 15:32:00', '待撮合');
INSERT INTO sys_dict_data
VALUES (169, 2, '待处理', '2', 'task_status', '', '', 'N', '0', 'admin', '2021-10-21 15:32:00', 'ry',
        '2021-10-21 15:32:00', '待处理');
INSERT INTO sys_dict_data
VALUES (170, 3, '处理完成', '3', 'task_status', '', '', 'N', '0', 'admin', '2021-10-21 15:32:00', 'ry',
        '2021-10-21 15:32:00', '处理完成');
INSERT INTO sys_dict_data
VALUES (171, 4, '退原组件', '4', 'task_status', '', '', 'N', '0', 'admin', '2021-10-21 15:32:00', 'ry',
        '2021-10-21 15:32:00', '退原组件');
INSERT INTO sys_dict_data
VALUES (172, 5, '待人工指派', '5', 'task_status', '', '', 'N', '0', 'admin', '2021-10-21 15:32:00', 'ry',
        '2021-10-21 15:32:00', '待人工指派');
INSERT INTO sys_dict_data
VALUES (173, 6, '处理中', '6', 'task_status', '', '', 'N', '0', 'admin', '2021-10-21 15:32:00', 'ry',
        '2021-10-21 15:32:00', '处理中');
INSERT INTO sys_dict_data
VALUES (174, 1, '正常', '0', 'workflow_status', NULL, NULL, 'N', '0', 'admin', '2021-10-22 10:54:09', '', NULL, '正常');
INSERT INTO sys_dict_data
VALUES (175, 2, '停用', '1', 'workflow_status', NULL, NULL, 'N', '0', 'admin', '2021-10-22 10:55:44', '', NULL, '停用');



INSERT INTO sys_job
VALUES (100, '模拟测试文件导入数据', 'DEFAULT', 'subDemoTask01.start(''d:\\\\src_t_index_info.txt'')', '0/20 * * * * ?', '3', '1',
        '1', 'admin', '2021-09-02 11:27:00', 'admin', '2021-09-02 11:56:07', '');


-- ----------------------------
-- 21、流程定义表
-- ----------------------------
DROP TABLE IF EXISTS def_t_process_info;
create table def_t_process_info
(
    id           serial,
    process_name varchar(100) not null,
    product_id   int          not null,
    workflow_id  int          not null,
    primary key (id)
);

comment
on table def_t_process_info is '流程定义表';
comment
on column def_t_process_info.id is '逻辑ID';
comment
on column def_t_process_info.process_name is '流程名称';
comment
on column def_t_process_info.product_id is '产品id';
comment
on column def_t_process_info.workflow_id is '本地的工作流id';


-- ----------------------------
-- 22、产品定义表
-- ----------------------------
DROP TABLE IF EXISTS def_t_product_info;
create table def_t_product_info
(
    id           serial,
    product_code varchar(100) not null,
    product_name varchar(100) not null,
    primary key (id)
);

comment
on table def_t_product_info is '产品定义表';
comment
on column def_t_product_info.id is '逻辑ID';
comment
on column def_t_product_info.product_code is '产品编码';
comment
on column def_t_product_info.product_name is '产品名称';


-- ----------------------------
-- 23、任务主记录表
-- ----------------------------
DROP TABLE IF EXISTS def_t_task_op_log;
create table def_t_task_op_log
(
    id            serial,
    workflow_code varchar(100) not null,
    pcs_exmp_id   varchar(32)  not null,
    task_type     varchar(128),
    task_name     varchar(255),
    start_time    TIMESTAMP(0),
    task_status   varchar(2),
    assign_brcode varchar(9),
    opr_no        varchar(16),
    end_time      TIMESTAMP(0),
    primary key (id)
);

comment
on table def_t_task_op_log is '任务主记录表';
comment
on column def_t_task_op_log.id is '逻辑ID';
comment
on column def_t_task_op_log.workflow_code is '工作流编码';
comment
on column def_t_task_op_log.pcs_exmp_id is '流程实例编号';
comment
on column def_t_task_op_log.task_type is '任务种类';
comment
on column def_t_task_op_log.task_name is '任务名称';
comment
on column def_t_task_op_log.start_time is '发起时间';
comment
on column def_t_task_op_log.task_status is '任务状态[1-待撮合,2-待处理,3-处理完成,4-退原组件,5-待人工指派,6-处理中]';
comment
on column def_t_task_op_log.assign_brcode is '指定处理机构';
comment
on column def_t_task_op_log.opr_no is '任务处理人员编号';
comment
on column def_t_task_op_log.end_time is '完成时间';


-- ----------------------------
-- 24、任务明细记录表
-- ----------------------------
DROP TABLE IF EXISTS def_t_task_op_log_detail;
create table def_t_task_op_log_detail
(
    id              serial,
    workflow_code   varchar(100) not null,
    pcs_exmp_id     varchar(32)  not null,
    business_code   varchar(32),
    src_brcode      varchar(9),
    src_name        varchar(1500),
    task_type       varchar(128),
    task_name       varchar(255),
    generation_time TIMESTAMP,
    obtain_time     TIMESTAMP,
    deal_time       TIMESTAMP,
    commit_time     TIMESTAMP,
    task_status     varchar(2),
    admin_nm        varchar(300),
    admin_ins       varchar(9),
    oper_time       TIMESTAMP,
    primary key (id)
);

comment
on table def_t_task_op_log_detail is '任务明细记录表';
comment
on column def_t_task_op_log_detail.id is '逻辑ID';
comment
on column def_t_task_op_log_detail.workflow_code is '工作流编码';
comment
on column def_t_task_op_log_detail.pcs_exmp_id is '流程实例编号';
comment
on column def_t_task_op_log_detail.business_code is '业务编码';
comment
on column def_t_task_op_log_detail.src_brcode is '发起机构编号';
comment
on column def_t_task_op_log_detail.src_name is '发起机构名称';
comment
on column def_t_task_op_log_detail.task_type is '任务种类编号';
comment
on column def_t_task_op_log_detail.task_name is '任务种类名称';
comment
on column def_t_task_op_log_detail.generation_time is '任务生成时间';
comment
on column def_t_task_op_log_detail.obtain_time is '任务分配时间';
comment
on column def_t_task_op_log_detail.deal_time is '任务获取时间';
comment
on column def_t_task_op_log_detail.commit_time is '任务完成时间';
comment
on column def_t_task_op_log_detail.task_status is '任务状态[0-接入，1-分配，2-放弃\r\n，3-完成,4-退回,5-待人工指派,6-处理中,7-分配失败]';
comment
on column def_t_task_op_log_detail.admin_nm is '操作员名称';
comment
on column def_t_task_op_log_detail.admin_ins is '操作员所属机构';
comment
on column def_t_task_op_log_detail.oper_time is '操作员操作时间';


-- ----------------------------
-- 25、本地工作流表
-- ----------------------------
DROP TABLE IF EXISTS def_t_workflow;
create table def_t_workflow
(
    id               serial,
    workflow_code    varchar(100) not null,
    workflow_name    varchar(100) not null,
    workflow_content BYTEA,
    workflow_status  varchar(4)   not null,
    primary key (id)
);
Create
Unique Index idx_def_t_workflow On def_t_workflow(workflow_code,workflow_name);

comment
on table def_t_workflow is '本地工作流表';
comment
on column def_t_workflow.id is '逻辑ID';
comment
on column def_t_workflow.workflow_code is '工作流编码';
comment
on column def_t_workflow.workflow_name is '工作流名称';
comment
on column def_t_workflow.workflow_content is '工作流xml文件';
comment
on column def_t_workflow.workflow_status is '状态（0正常 1停用）';

drop table if exists src_t_index_info_zb;
CREATE TABLE src_t_index_info_zb (
  ID                 serial,
  TX_DATE varchar(32),
  INDEX_CODE varchar(34),
  INDEX_NAME varchar(100),
  INDEX_VALUE int,
  INDEX_DIM varchar(100),
  BR_CODE varchar(36),
  BR_NAME varchar(200),
  BR_LEVEL varchar(20),
  UP_BR_CODE varchar(36),
  UP_BR_NAME varchar(200),
  CUSTOMER_CD varchar(90),
  CUSTOMER_NM varchar(200),
  PRIMARY KEY (ID)
);


