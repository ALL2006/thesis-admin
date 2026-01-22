-- ================================
-- 毕业设计课题管理系统 - 数据库初始化脚本
-- ================================

-- 创建数据库
CREATE DATABASE IF NOT EXISTS thesis_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE thesis_db;

-- ================================
-- 1. 用户表 (user) - 用于登录认证
-- ================================
DROP TABLE IF EXISTS user;
CREATE TABLE user (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    username VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名（登录用）',
    password VARCHAR(100) NOT NULL COMMENT '密码',
    name VARCHAR(50) NOT NULL COMMENT '真实姓名',
    role VARCHAR(20) NOT NULL COMMENT '角色：teacher/student',
    phone VARCHAR(20) COMMENT '联系电话',
    email VARCHAR(100) COMMENT '邮箱',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- ================================
-- 2. 课题表 (thesis)
-- ================================
DROP TABLE IF EXISTS thesis;
CREATE TABLE thesis (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    title VARCHAR(200) NOT NULL COMMENT '课题名称',
    teacher VARCHAR(50) NOT NULL COMMENT '指导教师',
    category VARCHAR(50) NOT NULL COMMENT '课题分类',
    description TEXT COMMENT '课题描述',
    difficulty VARCHAR(20) DEFAULT '中等' COMMENT '难度等级：简单/中等/困难',
    max_students INT DEFAULT 1 COMMENT '最大人数',
    current_students INT DEFAULT 0 COMMENT '已选人数',
    status VARCHAR(20) DEFAULT 'open' COMMENT '状态：open/full/closed',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='课题表';

-- ================================
-- 3. 学生表 (student)
-- ================================
DROP TABLE IF EXISTS student;
CREATE TABLE student (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    student_no VARCHAR(20) NOT NULL UNIQUE COMMENT '学号',
    name VARCHAR(50) NOT NULL COMMENT '姓名',
    class_name VARCHAR(50) COMMENT '班级',
    phone VARCHAR(20) COMMENT '联系电话',
    email VARCHAR(100) COMMENT '邮箱',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='学生表';

-- ================================
-- 4. 选课记录表 (selection)
-- ================================
DROP TABLE IF EXISTS selection;
CREATE TABLE selection (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    student_id INT NOT NULL COMMENT '学生ID',
    thesis_id INT NOT NULL COMMENT '课题ID',
    select_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '选课时间',
    status VARCHAR(20) DEFAULT 'active' COMMENT '状态：active/cancelled',
    UNIQUE KEY uk_student_thesis (student_id, thesis_id) COMMENT '防止重复选课',
    FOREIGN KEY (student_id) REFERENCES student(id) ON DELETE CASCADE,
    FOREIGN KEY (thesis_id) REFERENCES thesis(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='选课记录表';

-- ================================
-- 插入测试数据
-- ================================

-- 插入测试用户数据（用于登录）
INSERT INTO user (username, password, name, role, phone, email) VALUES
-- 教师账号
('teacher1', '123456', '张教授', 'teacher', '13800001001', 'zhang@college.edu'),
('teacher2', '123456', '李教授', 'teacher', '13800001002', 'li@college.edu'),
('teacher3', '123456', '王教授', 'teacher', '13800001003', 'wang@college.edu'),
-- 学生账号
('student1', '123456', '王小明', 'student', '13800002001', 'wang@student.com'),
('student2', '123456', '陈小红', 'student', '13800002002', 'chen@student.com'),
('student3', '123456', '刘小华', 'student', '13800002003', 'liu@student.com'),
('student4', '123456', '张小强', 'student', '13800002004', 'zhang@student.com'),
('student5', '123456', '李小美', 'student', '13800002005', 'li@student.com');

-- 插入测试学生数据
INSERT INTO student (student_no, name, class_name, phone, email) VALUES
('2021001', '王小明', '21级计算机1班', '13800000001', 'wang@student.com'),
('2021002', '陈小红', '21级软件工程2班', '13800000002', 'chen@student.com'),
('2021003', '刘小华', '21级人工智能1班', '13800000003', 'liu@student.com'),
('2021004', '张小强', '21级计算机2班', '13800000004', 'zhang@student.com'),
('2021005', '李小美', '21级软件工程1班', '13800000005', 'li@student.com');

-- 插入测试课题数据
INSERT INTO thesis (title, teacher, category, description, difficulty, max_students) VALUES
('基于Spring Cloud的微服务架构设计与实现', '张教授', 'Web开发', '设计并实现一个基于Spring Cloud的微服务电商平台，包含服务注册、配置中心、网关路由等核心组件', '困难', 2),
('机器学习在智能推荐系统中的应用研究', '张教授', '人工智能', '研究协同过滤、深度学习等推荐算法，并实现一个个性化推荐系统', '中等', 1),
('基于Vue3+TypeScript的前端组件库开发', '李教授', '前端开发', '使用Vue3和TypeScript开发一套企业级UI组件库，包含20+常用组件', '中等', 2),
('大数据分析在用户行为挖掘中的应用', '李教授', '大数据', '使用Spark进行海量用户行为数据分析，构建用户画像和精准营销模型', '困难', 1),
('移动端跨平台应用开发框架研究', '王教授', '移动开发', '对比研究React Native和Flutter，选择一种框架实现移动端应用', '简单', 3),
('区块链技术在数字版权保护中的应用', '王教授', '区块链', '研究区块链技术特点，设计并实现一个基于区块链的数字版权保护系统', '困难', 1);

-- 查看数据
SELECT '=== 用户数据 ===' AS '';
SELECT id, username, name, role FROM user;

SELECT '=== 学生数据 ===' AS '';
SELECT id, student_no, name, class_name FROM student;

SELECT '=== 课题数据 ===' AS '';
SELECT id, title, teacher, category, difficulty, status FROM thesis;

SELECT '数据库初始化完成！' AS '';
