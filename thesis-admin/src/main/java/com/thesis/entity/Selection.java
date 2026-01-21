package com.thesis.entity;

import java.time.LocalDateTime;

/**
 * 选课记录实体类
 */
public class Selection {

    private Integer id;
    private Integer studentId;
    private Integer thesisId;
    private String studentName;  // 联查字段
    private String thesisTitle;  // 联查字段
    private String studentNo;    // 联查字段
    private LocalDateTime selectTime;
    private String status;

    public Selection() {
    }

    public Selection(Integer studentId, Integer thesisId) {
        this.studentId = studentId;
        this.thesisId = thesisId;
    }

    // Getters and Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getStudentId() {
        return studentId;
    }

    public void setStudentId(Integer studentId) {
        this.studentId = studentId;
    }

    public Integer getThesisId() {
        return thesisId;
    }

    public void setThesisId(Integer thesisId) {
        this.thesisId = thesisId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getThesisTitle() {
        return thesisTitle;
    }

    public void setThesisTitle(String thesisTitle) {
        this.thesisTitle = thesisTitle;
    }

    public String getStudentNo() {
        return studentNo;
    }

    public void setStudentNo(String studentNo) {
        this.studentNo = studentNo;
    }

    public LocalDateTime getSelectTime() {
        return selectTime;
    }

    public void setSelectTime(LocalDateTime selectTime) {
        this.selectTime = selectTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Selection{" +
                "id=" + id +
                ", studentId=" + studentId +
                ", thesisId=" + thesisId +
                ", studentName='" + studentName + '\'' +
                ", thesisTitle='" + thesisTitle + '\'' +
                ", studentNo='" + studentNo + '\'' +
                ", selectTime=" + selectTime +
                ", status='" + status + '\'' +
                '}';
    }
}
