package com.thesis.service;

import com.thesis.dao.ThesisDao;
import com.thesis.dao.SelectionDao;
import com.thesis.entity.Thesis;

import java.util.List;
import java.util.Map;

/**
 * 课题服务类
 */
public class ThesisService {

    private ThesisDao thesisDao = new ThesisDao();
    private SelectionDao selectionDao = new SelectionDao();

    public Thesis findById(Integer id) {
        return thesisDao.findById(id);
    }

    public List<Thesis> findAll() {
        return thesisDao.findAll();
    }

    public List<Thesis> findAvailable() {
        return thesisDao.findAvailable();
    }

    public List<Thesis> findByTeacher(String teacher) {
        return thesisDao.findByTeacher(teacher);
    }

    public List<Thesis> search(Map<String, Object> params) {
        return thesisDao.search(params);
    }

    public boolean add(Thesis thesis) {
        return thesisDao.add(thesis);
    }

    public boolean update(Thesis thesis) {
        return thesisDao.update(thesis);
    }

    public boolean delete(Integer id) {
        return thesisDao.delete(id);
    }

    /**
     * 检查课题是否可选
     */
    public boolean canSelect(Integer thesisId) {
        Thesis thesis = thesisDao.findById(thesisId);
        if (thesis == null) {
            return false;
        }
        return "open".equals(thesis.getStatus()) &&
               thesis.getCurrentStudents() < thesis.getMaxStudents();
    }

    /**
     * 更新课题当前人数
     */
    public boolean updateCurrentStudents(Integer thesisId, int delta) {
        return thesisDao.updateCurrentStudents(thesisId, delta);
    }

    public int countAll() {
        return thesisDao.countAll();
    }

    public int countByCategory(String category) {
        return thesisDao.countByCategory(category);
    }

    public int countByDifficulty(String difficulty) {
        return thesisDao.countByDifficulty(difficulty);
    }
}
