package com.nongchanpin.warehouse.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.nongchanpin.warehouse.entity.InboundOrderItem;

import java.util.List;

public interface InboundOrderItemService extends IService<InboundOrderItem> {
    /**
     * 根据入库单ID查询入库单明细列表
     * @param orderId 入库单ID
     * @return 入库单明细列表
     */
    List<InboundOrderItem> getOrderItemListByOrderId(Long orderId);

    /**
     * 批量保存入库单明细
     * @param orderItems 入库单明细列表
     * @return 是否保存成功
     */
    boolean saveBatchOrderItems(List<InboundOrderItem> orderItems);

    /**
     * 根据产品ID查询入库记录
     * @param productId 产品ID
     * @param pageSize 每页大小
     * @param pageNum 页码
     * @return 入库单明细列表
     */
    List<InboundOrderItem> getOrderItemListByProductId(Long productId, Integer pageSize, Integer pageNum);
}