package com.thesis.dao;

import com.thesis.entity.User;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

/**
 * 用户DAO（支持教师和学生登录）
 */
public class UserDao {

    private SqlSessionFactory sqlSessionFactory = com.thesis.util.MyBatisUtil.getSqlSessionFactory();

    /**
     * 根据用户名和角色查找用户（用于登录）
     */
    public User findByUsernameAndRole(String username, String role) {
        try (SqlSession session = sqlSessionFactory.openSession(true)) {
            return session.selectOne("com.thesis.mapper.UserMapper.findByUsernameAndRole",
                    new User() {{
                        setUsername(username);
                        setRole(role);
                    }});
        }
    }

    /**
     * 根据用户名查找用户
     */
    public User findByUsername(String username) {
        try (SqlSession session = sqlSessionFactory.openSession(true)) {
            return session.selectOne("com.thesis.mapper.UserMapper.findByUsername", username);
        }
    }

    /**
     * 根据ID查找用户
     */
    public User findById(Integer id) {
        try (SqlSession session = sqlSessionFactory.openSession(true)) {
            return session.selectOne("com.thesis.mapper.UserMapper.findById", id);
        }
    }

    /**
     * 添加新用户
     */
    public boolean add(User user) {
        try (SqlSession session = sqlSessionFactory.openSession(true)) {
            int result = session.insert("com.thesis.mapper.UserMapper.add", user);
            return result > 0;
        }
    }

    /**
     * 更新用户信息
     */
    public boolean update(User user) {
        try (SqlSession session = sqlSessionFactory.openSession(true)) {
            int result = session.update("com.thesis.mapper.UserMapper.update", user);
            return result > 0;
        }
    }

    /**
     * 删除用户
     */
    public boolean delete(Integer id) {
        try (SqlSession session = sqlSessionFactory.openSession(true)) {
            int result = session.delete("com.thesis.mapper.UserMapper.delete", id);
            return result > 0;
        }
    }

    /**
     * 更新密码
     */
    public boolean updatePassword(Integer id, String newPassword) {
        try (SqlSession session = sqlSessionFactory.openSession(true)) {
            int result = session.update("com.thesis.mapper.UserMapper.updatePassword",
                    new User() {{
                        setId(id);
                        setPassword(newPassword);
                    }});
            return result > 0;
        }
    }
}
