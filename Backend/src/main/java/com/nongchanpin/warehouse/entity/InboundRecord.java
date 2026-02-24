package com.nongchanpin.warehouse.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("inbound_order")
public class InboundRecord {
    @TableId(type = IdType.AUTO)
    private Long id;
    @TableField("order_no")
    private String orderNo;
    private Long supplierId;
    private Long warehouseId;
    @TableField("total_quantity")
    private Integer totalQuantity;
    @TableField("total_amount")
    private BigDecimal totalAmount;
    private String status;
    @TableField("inbound_time")
    private LocalDateTime inboundTime;
    private LocalDateTime createTime;
    @TableField("update_time")
    private LocalDateTime updateTime;
    @TableLogic
    @TableField("is_deleted")
    private Integer isDeleted;
    private String remark;
}
