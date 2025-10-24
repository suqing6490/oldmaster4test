package com.sm.graduation.root.pojo;

import lombok.Data;
import java.util.Date;

@Data
public class Feedback {
    private Long id;
    private Long userId;
    private Integer attitude;
    private Integer env;
    private Integer care;
    private Integer food;
    private Integer facility;
    private Integer safe;
    private String best;
    private String recommend;
    private String suggest;
    private Date createTime;
} 