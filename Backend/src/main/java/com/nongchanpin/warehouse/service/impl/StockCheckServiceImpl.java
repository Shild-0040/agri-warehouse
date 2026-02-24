package com.nongchanpin.warehouse.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nongchanpin.warehouse.entity.StockCheck;
import com.nongchanpin.warehouse.mapper.StockCheckMapper;
import com.nongchanpin.warehouse.service.StockCheckService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class StockCheckServiceImpl extends ServiceImpl<StockCheckMapper, StockCheck> implements StockCheckService {

    @Override
    public List<StockCheck> getCheckListByWarehouseId(Long warehouseId, Integer pageSize, Integer pageNum) {
        Page<StockCheck> page = new Page<>(pageNum, pageSize);
        QueryWrapper<StockCheck> wrapper = new QueryWrapper<>();
        wrapper.eq("warehouse_id", warehouseId)
               .eq("is_deleted", 0)
               .orderByDesc("check_time");
        return page(page, wrapper).getRecords();
    }

    @Override
    public StockCheck getCheckByNo(String checkNo) {
        QueryWrapper<StockCheck> wrapper = new QueryWrapper<>();
        wrapper.eq("check_no", checkNo)
               .eq("is_deleted", 0);
        return getOne(wrapper);
    }

    @Override
    public boolean startCheck(StockCheck check) {
        check.setStatus("进行中");
        check.setCheckTime(LocalDateTime.now());
        return save(check);
    }

    @Override
    public boolean endCheck(Long checkId, String remark) {
        StockCheck check = getById(checkId);
        if (check == null || check.getIsDeleted() == 1) {
            return false;
        }
        check.setStatus("已完成");
        check.setRemark(remark);
        return updateById(check);
    }
}