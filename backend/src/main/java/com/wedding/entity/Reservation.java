package com.wedding.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("reservation")
public class Reservation {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String name;
    private String phone;
    private Long packageId;
    private LocalDate shootingDate;
    private String shootingTime;
    private String remark;
    private String status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
