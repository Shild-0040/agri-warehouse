package com.nongchanpin.warehouse.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nongchanpin.warehouse.entity.OutboundOrderItem;
import com.nongchanpin.warehouse.mapper.OutboundOrderItemMapper;
import com.nongchanpin.warehouse.service.OutboundOrderItemService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OutboundOrderItemServiceImpl extends ServiceImpl<OutboundOrderItemMapper, OutboundOrderItem> implements OutboundOrderItemService {

    @Override
    public List<OutboundOrderItem> getOrderItemListByOrderId(Long orderId) {
        QueryWrapper<OutboundOrderItem> wrapper = new QueryWrapper<>();
        wrapper.eq("order_id", orderId)
               .eq("is_deleted", 0);
        return list(wrapper);
    }

    @Override
    public boolean saveBatchOrderItems(List<OutboundOrderItem> orderItems) {
        return saveBatch(orderItems);
    }

    @Override
    public List<OutboundOrderItem> getOrderItemListByProductId(Long productId, Integer pageSize, Integer pageNum) {
        Page<OutboundOrderItem> page = new Page<>(pageNum, pageSize);
        QueryWrapper<OutboundOrderItem> wrapper = new QueryWrapper<>();
        wrapper.eq("product_id", productId)
               .eq("is_deleted", 0)
               .orderByDesc("create_time");
        return page(page, wrapper).getRecords();
    }
}