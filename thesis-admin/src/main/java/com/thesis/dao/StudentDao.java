package com.thesis.dao;

import com.thesis.entity.Student;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import java.util.List;
import java.util.Map;

/**
 * 学生DAO
 */
public class StudentDao {

    private SqlSessionFactory sqlSessionFactory = com.thesis.util.MyBatisUtil.getSqlSessionFactory();

    public Student findById(Integer id) {
        try (SqlSession session = sqlSessionFactory.openSession(true)) {
            return session.selectOne("com.thesis.mapper.StudentMapper.findById", id);
        }
    }

    public Student findByStudentNo(String studentNo) {
        try (SqlSession session = sqlSessionFactory.openSession(true)) {
            return session.selectOne("com.thesis.mapper.StudentMapper.findByStudentNo", studentNo);
        }
    }

    public List<Student> findAll() {
        try (SqlSession session = sqlSessionFactory.openSession(true)) {
            return session.selectList("com.thesis.mapper.StudentMapper.findAll");
        }
    }

    public List<Student> search(Map<String, Object> params) {
        try (SqlSession session = sqlSessionFactory.openSession(true)) {
            return session.selectList("com.thesis.mapper.StudentMapper.search", params);
        }
    }

    public boolean add(Student student) {
        try (SqlSession session = sqlSessionFactory.openSession(true)) {
            int result = session.insert("com.thesis.mapper.StudentMapper.add", student);
            return result > 0;
        }
    }

    public boolean update(Student student) {
        try (SqlSession session = sqlSessionFactory.openSession(true)) {
            int result = session.update("com.thesis.mapper.StudentMapper.update", student);
            return result > 0;
        }
    }

    public boolean delete(Integer id) {
        try (SqlSession session = sqlSessionFactory.openSession(true)) {
            int result = session.delete("com.thesis.mapper.StudentMapper.delete", id);
            return result > 0;
        }
    }

    public int countAll() {
        try (SqlSession session = sqlSessionFactory.openSession(true)) {
            Integer count = session.selectOne("com.thesis.mapper.StudentMapper.countAll");
            return count != null ? count : 0;
        }
    }

    public int countByClass(String className) {
        try (SqlSession session = sqlSessionFactory.openSession(true)) {
            Integer count = session.selectOne("com.thesis.mapper.StudentMapper.countByClass", className);
            return count != null ? count : 0;
        }
    }
}
