package com.thesis.service;

import com.thesis.dao.SelectionDao;
import com.thesis.dao.ThesisDao;
import com.thesis.dao.StudentDao;
import com.thesis.entity.Selection;
import com.thesis.entity.Thesis;
import com.thesis.entity.Student;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 选课服务类
 */
public class SelectionService {

    private SelectionDao selectionDao = new SelectionDao();
    private ThesisDao thesisDao = new ThesisDao();
    private StudentDao studentDao = new StudentDao();

    public Selection findById(Integer id) {
        return selectionDao.findById(id);
    }

    public List<Selection> findAll() {
        return selectionDao.findAll();
    }

    public List<Selection> findByStudentId(Integer studentId) {
        return selectionDao.findByStudentId(studentId);
    }

    public List<Selection> findByThesisId(Integer thesisId) {
        return selectionDao.findByThesisId(thesisId);
    }

    public List<Selection> findByStatus(String status) {
        return selectionDao.findByStatus(status);
    }

    /**
     * 学生选课
     */
    public Map<String, Object> selectThesis(Integer studentId, Integer thesisId) {
        Map<String, Object> result = new HashMap<>();

        // 检查学生是否存在
        Student student = studentDao.findById(studentId);
        if (student == null) {
            result.put("success", false);
            result.put("message", "学生不存在");
            return result;
        }

        // 检查课题是否存在
        Thesis thesis = thesisDao.findById(thesisId);
        if (thesis == null) {
            result.put("success", false);
            result.put("message", "课题不存在");
            return result;
        }

        // 检查是否已选该课题
        if (selectionDao.hasSelected(studentId, thesisId)) {
            result.put("success", false);
            result.put("message", "已选该课题，请勿重复选课");
            return result;
        }

        // 检查课题是否可选
        if (!"open".equals(thesis.getStatus())) {
            result.put("success", false);
            result.put("message", "该课题未开放选课");
            return result;
        }

        if (thesis.getCurrentStudents() >= thesis.getMaxStudents()) {
            result.put("success", false);
            result.put("message", "该课题人数已满");
            return result;
        }

        // 创建选课记录
        Selection selection = new Selection();
        selection.setStudentId(studentId);
        selection.setThesisId(thesisId);
        selection.setStatus("active");

        if (selectionDao.add(selection)) {
            // 更新课题人数
            thesisDao.updateCurrentStudents(thesisId, 1);
            result.put("success", true);
            result.put("message", "选课成功");
        } else {
            result.put("success", false);
            result.put("message", "选课失败");
        }

        return result;
    }

    /**
     * 学生退课
     */
    public Map<String, Object> dropThesis(Integer selectionId) {
        Map<String, Object> result = new HashMap<>();

        Selection selection = selectionDao.findById(selectionId);
        if (selection == null) {
            result.put("success", false);
            result.put("message", "选课记录不存在");
            return result;
        }

        if (!"active".equals(selection.getStatus())) {
            result.put("success", false);
            result.put("message", "该选课记录已取消");
            return result;
        }

        // 更新状态为已取消
        selection.setStatus("cancelled");

        if (selectionDao.update(selection)) {
            // 更新课题人数
            thesisDao.updateCurrentStudents(selection.getThesisId(), -1);
            result.put("success", true);
            result.put("message", "退课成功");
        } else {
            result.put("success", false);
            result.put("message", "退课失败");
        }

        return result;
    }

    public boolean add(Selection selection) {
        return selectionDao.add(selection);
    }

    public boolean update(Selection selection) {
        return selectionDao.update(selection);
    }

    public boolean delete(Integer id) {
        return selectionDao.delete(id);
    }

    public int countAll() {
        return selectionDao.countAll();
    }

    public int countByStatus(String status) {
        return selectionDao.countByStatus(status);
    }
}
