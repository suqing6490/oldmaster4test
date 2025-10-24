package com.sm.graduation.nurse.pojo;

public class NurseTrack {
    private Integer id;
    private String name;
    private String status;
    private String location;
    private Integer progress;
    private String updateTime;
    private String detail; // JSON字符串

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public Integer getProgress() { return progress; }
    public void setProgress(Integer progress) { this.progress = progress; }
    public String getUpdateTime() { return updateTime; }
    public void setUpdateTime(String updateTime) { this.updateTime = updateTime; }
    public String getDetail() { return detail; }
    public void setDetail(String detail) { this.detail = detail; }
} 