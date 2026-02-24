package com.nongchanpin.warehouse.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("stock_check")
public class StockCheck {
    @TableId(type = IdType.AUTO)
    private Long id;
    @TableField("check_no")
    private String checkNo;
    private Long warehouseId;
    @TableField("check_time")
    private LocalDateTime checkTime;
    private String status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    @TableField("is_deleted")
    private Integer isDeleted;
    private String remark;
}