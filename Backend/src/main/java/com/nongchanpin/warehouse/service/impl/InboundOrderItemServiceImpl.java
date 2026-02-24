package com.nongchanpin.warehouse.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nongchanpin.warehouse.entity.InboundOrderItem;
import com.nongchanpin.warehouse.mapper.InboundOrderItemMapper;
import com.nongchanpin.warehouse.service.InboundOrderItemService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InboundOrderItemServiceImpl extends ServiceImpl<InboundOrderItemMapper, InboundOrderItem> implements InboundOrderItemService {

    @Override
    public List<InboundOrderItem> getOrderItemListByOrderId(Long orderId) {
        QueryWrapper<InboundOrderItem> wrapper = new QueryWrapper<>();
        wrapper.eq("order_id", orderId)
               .eq("is_deleted", 0);
        return list(wrapper);
    }

    @Override
    public boolean saveBatchOrderItems(List<InboundOrderItem> orderItems) {
        return saveBatch(orderItems);
    }

    @Override
    public List<InboundOrderItem> getOrderItemListByProductId(Long productId, Integer pageSize, Integer pageNum) {
        Page<InboundOrderItem> page = new Page<>(pageNum, pageSize);
        QueryWrapper<InboundOrderItem> wrapper = new QueryWrapper<>();
        wrapper.eq("product_id", productId)
               .eq("is_deleted", 0)
               .orderByDesc("create_time");
        return page(page, wrapper).getRecords();
    }
}