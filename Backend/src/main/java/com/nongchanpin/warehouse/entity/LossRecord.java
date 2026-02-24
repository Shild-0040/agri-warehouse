package com.nongchanpin.warehouse.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("loss_record")
public class LossRecord {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long productId;
    private Long warehouseId;
    private Integer quantity;
    private String reason;
    private LocalDateTime lossTime;
    private LocalDateTime createTime;
    @TableField("is_deleted")
    private Integer isDeleted;
    private String remark;
}
