package com.thesis.dao;

import com.thesis.entity.Selection;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 选课记录DAO
 */
public class SelectionDao {

    private SqlSessionFactory sqlSessionFactory = com.thesis.util.MyBatisUtil.getSqlSessionFactory();

    public Selection findById(Integer id) {
        try (SqlSession session = sqlSessionFactory.openSession(true)) {
            return session.selectOne("com.thesis.mapper.SelectionMapper.findById", id);
        }
    }

    public List<Selection> findAll() {
        try (SqlSession session = sqlSessionFactory.openSession(true)) {
            return session.selectList("com.thesis.mapper.SelectionMapper.findAll");
        }
    }

    public List<Selection> findByStudentId(Integer studentId) {
        try (SqlSession session = sqlSessionFactory.openSession(true)) {
            return session.selectList("com.thesis.mapper.SelectionMapper.findByStudentId", studentId);
        }
    }

    public List<Selection> findByThesisId(Integer thesisId) {
        try (SqlSession session = sqlSessionFactory.openSession(true)) {
            return session.selectList("com.thesis.mapper.SelectionMapper.findByThesisId", thesisId);
        }
    }

    public List<Selection> findByStatus(String status) {
        try (SqlSession session = sqlSessionFactory.openSession(true)) {
            return session.selectList("com.thesis.mapper.SelectionMapper.findByStatus", status);
        }
    }

    public boolean add(Selection selection) {
        try (SqlSession session = sqlSessionFactory.openSession(true)) {
            int result = session.insert("com.thesis.mapper.SelectionMapper.add", selection);
            return result > 0;
        }
    }

    public boolean update(Selection selection) {
        try (SqlSession session = sqlSessionFactory.openSession(true)) {
            int result = session.update("com.thesis.mapper.SelectionMapper.update", selection);
            return result > 0;
        }
    }

    public boolean delete(Integer id) {
        try (SqlSession session = sqlSessionFactory.openSession(true)) {
            int result = session.delete("com.thesis.mapper.SelectionMapper.delete", id);
            return result > 0;
        }
    }

    public int countAll() {
        try (SqlSession session = sqlSessionFactory.openSession(true)) {
            Integer count = session.selectOne("com.thesis.mapper.SelectionMapper.countAll");
            return count != null ? count : 0;
        }
    }

    public int countByStatus(String status) {
        try (SqlSession session = sqlSessionFactory.openSession(true)) {
            Integer count = session.selectOne("com.thesis.mapper.SelectionMapper.countByStatus", status);
            return count != null ? count : 0;
        }
    }

    /**
     * 检查学生是否已选该课题
     */
    public boolean hasSelected(Integer studentId, Integer thesisId) {
        try (SqlSession session = sqlSessionFactory.openSession(true)) {
            Map<String, Object> params = new HashMap<>();
            params.put("studentId", studentId);
            params.put("thesisId", thesisId);
            Integer count = session.selectOne("com.thesis.mapper.SelectionMapper.hasSelected", params);
            return count != null && count > 0;
        }
    }
}
