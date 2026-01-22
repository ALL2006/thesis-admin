package com.thesis.dao;

import com.thesis.entity.Thesis;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 课题DAO
 */
public class ThesisDao {

    private SqlSessionFactory sqlSessionFactory = com.thesis.util.MyBatisUtil.getSqlSessionFactory();

    public Thesis findById(Integer id) {
        try (SqlSession session = sqlSessionFactory.openSession(true)) {
            return session.selectOne("com.thesis.mapper.ThesisMapper.findById", id);
        }
    }

    public List<Thesis> findAll() {
        try (SqlSession session = sqlSessionFactory.openSession(true)) {
            return session.selectList("com.thesis.mapper.ThesisMapper.findAll");
        }
    }

    public List<Thesis> findAvailable() {
        try (SqlSession session = sqlSessionFactory.openSession(true)) {
            return session.selectList("com.thesis.mapper.ThesisMapper.findAvailable");
        }
    }

    public List<Thesis> findByTeacher(String teacher) {
        try (SqlSession session = sqlSessionFactory.openSession(true)) {
            return session.selectList("com.thesis.mapper.ThesisMapper.findByTeacher", teacher);
        }
    }

    public List<Thesis> search(Map<String, Object> params) {
        try (SqlSession session = sqlSessionFactory.openSession(true)) {
            return session.selectList("com.thesis.mapper.ThesisMapper.search", params);
        }
    }

    public boolean add(Thesis thesis) {
        try (SqlSession session = sqlSessionFactory.openSession(true)) {
            int result = session.insert("com.thesis.mapper.ThesisMapper.add", thesis);
            return result > 0;
        }
    }

    public boolean update(Thesis thesis) {
        try (SqlSession session = sqlSessionFactory.openSession(true)) {
            int result = session.update("com.thesis.mapper.ThesisMapper.update", thesis);
            return result > 0;
        }
    }

    public boolean delete(Integer id) {
        try (SqlSession session = sqlSessionFactory.openSession(true)) {
            int result = session.delete("com.thesis.mapper.ThesisMapper.delete", id);
            return result > 0;
        }
    }

    public boolean updateCurrentStudents(Integer thesisId, int delta) {
        try (SqlSession session = sqlSessionFactory.openSession(true)) {
            Map<String, Object> params = new HashMap<>();
            params.put("thesisId", thesisId);
            params.put("delta", delta);
            int result = session.update("com.thesis.mapper.ThesisMapper.updateCurrentStudents", params);
            return result > 0;
        }
    }

    public int countAll() {
        try (SqlSession session = sqlSessionFactory.openSession(true)) {
            Integer count = session.selectOne("com.thesis.mapper.ThesisMapper.countAll");
            return count != null ? count : 0;
        }
    }

    public int countByCategory(String category) {
        try (SqlSession session = sqlSessionFactory.openSession(true)) {
            Integer count = session.selectOne("com.thesis.mapper.ThesisMapper.countByCategory", category);
            return count != null ? count : 0;
        }
    }

    public int countByDifficulty(String difficulty) {
        try (SqlSession session = sqlSessionFactory.openSession(true)) {
            Integer count = session.selectOne("com.thesis.mapper.ThesisMapper.countByDifficulty", difficulty);
            return count != null ? count : 0;
        }
    }
}
