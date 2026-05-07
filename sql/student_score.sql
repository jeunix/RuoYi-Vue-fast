-- ----------------------------
-- 学生分数表
-- ----------------------------
DROP TABLE IF EXISTS `sys_student_score`;
CREATE TABLE `sys_student_score` (
  `score_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '分数ID',
  `student_name` varchar(30) DEFAULT '' COMMENT '学生姓名',
  `student_no` varchar(30) DEFAULT '' COMMENT '学号',
  `subject` varchar(30) DEFAULT '' COMMENT '科目',
  `score` decimal(5,2) DEFAULT NULL COMMENT '分数',
  `exam_date` date DEFAULT NULL COMMENT '考试日期',
  `remark` varchar(255) DEFAULT '' COMMENT '备注',
  `del_flag` char(1) DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`score_id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COMMENT='学生分数表';
