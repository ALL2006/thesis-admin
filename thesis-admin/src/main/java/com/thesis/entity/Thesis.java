package com.thesis.entity;

import java.time.LocalDateTime;

/**
 * 毕业设计课题实体类
 */
public class Thesis {

    private Integer id;
    private String title;
    private String teacher;
    private String category;
    private String description;
    private String difficulty;
    private Integer maxStudents;
    private Integer currentStudents;
    private String status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;

    public Thesis() {
    }

    public Thesis(String title, String teacher, String category, String description, String difficulty, Integer maxStudents) {
        this.title = title;
        this.teacher = teacher;
        this.category = category;
        this.description = description;
        this.difficulty = difficulty;
        this.maxStudents = maxStudents;
    }

    // Getters and Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getTeacher() {
        return teacher;
    }

    public void setTeacher(String teacher) {
        this.teacher = teacher;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }

    public Integer getMaxStudents() {
        return maxStudents;
    }

    public void setMaxStudents(Integer maxStudents) {
        this.maxStudents = maxStudents;
    }

    public Integer getCurrentStudents() {
        return currentStudents;
    }

    public void setCurrentStudents(Integer currentStudents) {
        this.currentStudents = currentStudents;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    public LocalDateTime getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(LocalDateTime updateTime) {
        this.updateTime = updateTime;
    }

    @Override
    public String toString() {
        return "Thesis{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", teacher='" + teacher + '\'' +
                ", category='" + category + '\'' +
                ", difficulty='" + difficulty + '\'' +
                ", maxStudents=" + maxStudents +
                ", currentStudents=" + currentStudents +
                ", status='" + status + '\'' +
                '}';
    }
}
