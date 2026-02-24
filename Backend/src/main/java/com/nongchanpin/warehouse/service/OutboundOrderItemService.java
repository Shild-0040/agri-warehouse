package com.nongchanpin.warehouse.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.nongchanpin.warehouse.entity.OutboundOrderItem;

import java.util.List;

public interface OutboundOrderItemService extends IService<OutboundOrderItem> {
    /**
     * 根据出库单ID查询出库单明细列表
     * @param orderId 出库单ID
     * @return 出库单明细列表
     */
    List<OutboundOrderItem> getOrderItemListByOrderId(Long orderId);

    /**
     * 批量保存出库单明细
     * @param orderItems 出库单明细列表
     * @return 是否保存成功
     */
    boolean saveBatchOrderItems(List<OutboundOrderItem> orderItems);

    /**
     * 根据产品ID查询出库记录
     * @param productId 产品ID
     * @param pageSize 每页大小
     * @param pageNum 页码
     * @return 出库单明细列表
     */
    List<OutboundOrderItem> getOrderItemListByProductId(Long productId, Integer pageSize, Integer pageNum);
}