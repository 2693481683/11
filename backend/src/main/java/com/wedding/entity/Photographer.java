package com.wedding.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("photographer")
public class Photographer {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String name;
    private String style;
    private String introduction;
    private String imageUrl;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
