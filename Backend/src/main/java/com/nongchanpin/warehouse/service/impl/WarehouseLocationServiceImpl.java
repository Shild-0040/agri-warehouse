package com.nongchanpin.warehouse.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nongchanpin.warehouse.entity.WarehouseLocation;
import com.nongchanpin.warehouse.mapper.WarehouseLocationMapper;
import com.nongchanpin.warehouse.service.WarehouseLocationService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WarehouseLocationServiceImpl extends ServiceImpl<WarehouseLocationMapper, WarehouseLocation> implements WarehouseLocationService {

    @Override
    public List<WarehouseLocation> getLocationListByWarehouseId(Long warehouseId) {
        QueryWrapper<WarehouseLocation> wrapper = new QueryWrapper<>();
        wrapper.eq("warehouse_id", warehouseId)
               .eq("is_deleted", 0);
        return list(wrapper);
    }

    @Override
    public WarehouseLocation getLocationByCode(String locationCode) {
        QueryWrapper<WarehouseLocation> wrapper = new QueryWrapper<>();
        wrapper.eq("location_code", locationCode)
               .eq("is_deleted", 0);
        return getOne(wrapper);
    }

    @Override
    public List<WarehouseLocation> getAvailableLocations(Long warehouseId) {
        QueryWrapper<WarehouseLocation> wrapper = new QueryWrapper<>();
        wrapper.eq("warehouse_id", warehouseId)
               .eq("status", "空闲")
               .eq("is_deleted", 0);
        return list(wrapper);
    }
}