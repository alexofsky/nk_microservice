DROP TABLE IF EXISTS `def_t_process_info`;
DROP TABLE IF EXISTS `def_t_product_info`;
DROP TABLE IF EXISTS `def_t_task_op_log`;
DROP TABLE IF EXISTS `def_t_task_op_log_detail`;
DROP TABLE IF EXISTS `def_t_workflow`;


create table `def_t_process_info`  (
  id              int(32)         not null  auto_increment   comment '逻辑ID',
  process_name    varchar(100)    not null     comment '流程名称',
  product_id      int(32)         not null     comment '产品id',
  workflow_id     int(32)         not null     comment '本地的工作流id',
  primary key (id)
) engine = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic comment='产品定义表';


create table `def_t_product_info`  (
  `id`              int(32)        not null  auto_increment comment '逻辑ID',
  `product_code`    varchar(100)   not null  comment '产品编码',
  `product_name`    varchar(100)   not null  comment '产品名称',
  primary key (`id`) USING BTREE
) engine = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic  COMMENT='流程定义表';



create table `def_t_task_op_log`  (
  `id`              int(32)         not null  auto_increment  comment '逻辑ID',
  `workflow_code`   varchar(100)    not null    comment '工作流编码',
  `pcs_exmp_id`     varchar(32)     not null    comment '流程实例编号',
  `task_type`       varchar(128)    null        comment '任务种类',
  `task_name`       varchar(255)    null        comment '任务名称',
  `start_time`      datetime(0)     null        comment '发起时间',
  `task_status`     varchar(2)      null        comment '任务状态[1-待撮合,2-待处理,3-处理完成,4-退原组件,5-待人工指派,6-处理中]',
  `assign_brcode`   varchar(9)      null        comment '指定处理机构',
  `opr_no`          varchar(16)     null        comment '任务处理人员编号',
  `end_time`        datetime(0)     null        comment '完成时间',
  primary key (`id`)
) engine = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic COMMENT='任务主记录表';




create table `def_t_task_op_log_detail`  (
  `id`                  int(11)           not null auto_increment   comment '逻辑ID\r\n',
  `workflow_code`       varchar(100)      not null    comment '工作流编码',
  `pcs_exmp_id`         varchar(32)       not null    comment '流程实例编号',
  `business_code`       varchar(32)       null        comment '业务编码',
  `src_brcode`          varchar(9)        null        comment '发起机构编号',
  `src_name`            varchar(1500)     null        comment '发起机构名称',
  `task_type`           varchar(128)      null        comment '任务种类编号',
  `task_name`           varchar(255)      null        comment '任务种类名称',
  `generation_time`     datetime(0)       null        comment '任务生成时间',
  `obtain_time`         datetime(0)       null        comment '任务分配时间',
  `deal_time`           datetime(0)       null        comment '任务获取时间',
  `commit_time`         datetime(0)       null        comment '任务完成时间',
  `task_status`         varchar(2)        null        comment '任务状态[0-接入，1-分配，2-放弃\r\n，3-完成,4-退回,5-待人工指派,6-处理中,7-分配失败]',
  `admin_nm`            varchar(300)      null        comment '操作员名称',
  `admin_ins`           varchar(9)        null        comment '操作员所属机构',
  `oper_time`           datetime(0)       null        comment '操作员操作时间',
  primary key (`id`)
) engine = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic COMMENT='任务明细记录表';



create table `def_t_workflow`  (
  `id`                  int(32)         not null  auto_increment  comment '逻辑ID',
  `workflow_code`       varchar(100)    not null    comment '工作流编码',
  `workflow_name`       varchar(100)    not null    comment '工作流名称',
  `product_code`        varchar(100)    not null    comment '产品编码',
  `workflow_content`    longblob        null        comment '工作流xml文件',
  `workflow_status`     varchar(3)      not null    comment '状态（0正常 1停用）',
  primary key (`id`),
  unique index `SM_0000`(`workflow_code`) using btree,
  unique index `SM_0001`(`workflow_name`) using btree
) engine = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic COMMENT='本地工作流';

INSERT INTO sys_menu VALUES (2008, '工作流', 0, 5, 'workFlow', NULL, 1, 0, 'M', '0', '0', '', 'sentinel', 'admin', '2021-10-21 09:37:00', 'admin', '2021-10-25 14:24:53', '');
INSERT INTO sys_menu VALUES (2009, '流程定义表', 2008, 2, 'processDefinition', 'workFlow/processDefinition/index', 1, 0, 'C', '0', '0', '', 'chart', 'admin', '2021-10-21 09:38:30', 'admin', '2021-10-25 14:30:22', '');
INSERT INTO sys_menu VALUES (2010, '产品定义表', 2008, 1, 'productDefinition', 'workFlow/productDefinition/index', 1, 0, 'C', '0', '0', '', 'color', 'admin', '2021-10-21 09:46:37', 'admin', '2021-10-25 14:30:18', '');
INSERT INTO sys_menu VALUES (2011, '工作流实例', 2008, 4, 'masterSheet', 'workFlow/masterSheet/index', 1, 0, 'C', '0', '0', '', 'time-range', 'admin', '2021-10-21 11:26:50', 'admin', '2021-10-25 14:27:31', '');
INSERT INTO sys_menu VALUES (2012, '工作流定义', 2008, 3, 'localWorkFlow', 'workFlow/localWorkFlow/index', 1, 0, 'C', '0', '0', '', 'dict', 'admin', '2021-10-22 10:04:42', 'admin', '2021-10-25 14:27:35', '');

INSERT INTO sys_dict_type VALUES (126, '任务状态', 'task_status', '0', 'admin', '2021-10-21 15:32:00', 'ry', '2021-10-21 15:32:00', '任务状态');
INSERT INTO sys_dict_type VALUES (127, '工作流状态', 'workflow_status', '0', 'admin', '2021-10-22 10:51:47', '', NULL, '工作流状态');

INSERT INTO sys_dict_data VALUES (168, 1, '待撮合', '1', 'task_status', '', '', 'N', '0', 'admin', '2021-10-21 15:32:00', 'ry', '2021-10-21 15:32:00', '待撮合');
INSERT INTO sys_dict_data VALUES (169, 2, '待处理', '2', 'task_status', '', '', 'N', '0', 'admin', '2021-10-21 15:32:00', 'ry', '2021-10-21 15:32:00', '待处理');
INSERT INTO sys_dict_data VALUES (170, 3, '处理完成', '3', 'task_status', '', '', 'N', '0', 'admin', '2021-10-21 15:32:00', 'ry', '2021-10-21 15:32:00', '处理完成');
INSERT INTO sys_dict_data VALUES (171, 4, '退原组件', '4', 'task_status', '', '', 'N', '0', 'admin', '2021-10-21 15:32:00', 'ry', '2021-10-21 15:32:00', '退原组件');
INSERT INTO sys_dict_data VALUES (172, 5, '待人工指派', '5', 'task_status', '', '', 'N', '0', 'admin', '2021-10-21 15:32:00', 'ry', '2021-10-21 15:32:00', '待人工指派');
INSERT INTO sys_dict_data VALUES (173, 6, '处理中', '6', 'task_status', '', '', 'N', '0', 'admin', '2021-10-21 15:32:00', 'ry', '2021-10-21 15:32:00', '处理中');
INSERT INTO sys_dict_data VALUES (174, 1, '正常', '0', 'workflow_status', NULL, NULL, 'N', '0', 'admin', '2021-10-22 10:54:09', '', NULL, '正常');
INSERT INTO sys_dict_data VALUES (175, 2, '停用', '1', 'workflow_status', NULL, NULL, 'N', '0', 'admin', '2021-10-22 10:55:44', '', NULL, '停用');

