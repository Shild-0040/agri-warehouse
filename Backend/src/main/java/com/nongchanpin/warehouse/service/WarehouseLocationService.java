package com.nongchanpin.warehouse.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.nongchanpin.warehouse.entity.WarehouseLocation;

import java.util.List;

public interface WarehouseLocationService extends IService<WarehouseLocation> {
    /**
     * 根据仓库ID查询仓位列表
     * @param warehouseId 仓库ID
     * @return 仓位列表
     */
    List<WarehouseLocation> getLocationListByWarehouseId(Long warehouseId);

    /**
     * 根据仓位编码查询仓位
     * @param locationCode 仓位编码
     * @return 仓位信息
     */
    WarehouseLocation getLocationByCode(String locationCode);

    /**
     * 获取空闲仓位列表
     * @param warehouseId 仓库ID
     * @return 空闲仓位列表
     */
    List<WarehouseLocation> getAvailableLocations(Long warehouseId);
}