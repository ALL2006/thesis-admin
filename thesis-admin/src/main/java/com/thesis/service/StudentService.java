package com.thesis.service;

import com.thesis.dao.StudentDao;
import com.thesis.entity.Student;

import java.util.List;
import java.util.Map;

/**
 * 学生服务类
 */
public class StudentService {

    private StudentDao studentDao = new StudentDao();

    public Student findById(Integer id) {
        return studentDao.findById(id);
    }

    public Student findByStudentNo(String studentNo) {
        return studentDao.findByStudentNo(studentNo);
    }

    public List<Student> findAll() {
        return studentDao.findAll();
    }

    public List<Student> search(Map<String, Object> params) {
        return studentDao.search(params);
    }

    public boolean add(Student student) {
        return studentDao.add(student);
    }

    public boolean update(Student student) {
        return studentDao.update(student);
    }

    public boolean delete(Integer id) {
        return studentDao.delete(id);
    }

    public int countAll() {
        return studentDao.countAll();
    }

    public int countByClass(String className) {
        return studentDao.countByClass(className);
    }
}
