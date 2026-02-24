package com.nongchanpin.warehouse.controller;

import com.nongchanpin.warehouse.common.Result;
import com.nongchanpin.warehouse.entity.WarehouseLocation;
import com.nongchanpin.warehouse.service.WarehouseLocationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/warehouseLocation")
public class WarehouseLocationController {

    @Autowired
    private WarehouseLocationService warehouseLocationService;

    /**
     * 根据仓库ID查询仓位列表
     * @param warehouseId 仓库ID
     * @return 仓位列表
     */
    @GetMapping("/listByWarehouseId/{warehouseId}")
    public Result listByWarehouseId(@PathVariable Long warehouseId) {
        List<WarehouseLocation> locations = warehouseLocationService.getLocationListByWarehouseId(warehouseId);
        return Result.success(locations);
    }

    /**
     * 获取空闲仓位列表
     * @param warehouseId 仓库ID
     * @return 空闲仓位列表
     */
    @GetMapping("/getAvailableLocations/{warehouseId}")
    public Result getAvailableLocations(@PathVariable Long warehouseId) {
        List<WarehouseLocation> locations = warehouseLocationService.getAvailableLocations(warehouseId);
        return Result.success(locations);
    }

    /**
     * 根据仓位编码查询仓位
     * @param locationCode 仓位编码
     * @return 仓位信息
     */
    @GetMapping("/getByCode/{locationCode}")
    public Result getByCode(@PathVariable String locationCode) {
        WarehouseLocation location = warehouseLocationService.getLocationByCode(locationCode);
        if (location != null) {
            return Result.success(location);
        } else {
            return Result.fail("仓位不存在");
        }
    }

    /**
     * 添加仓位
     * @param location 仓位信息
     * @return 添加结果
     */
    @PostMapping("/add")
    public Result add(@RequestBody WarehouseLocation location) {
        boolean success = warehouseLocationService.save(location);
        if (success) {
            return Result.success();
        } else {
            return Result.fail("添加失败");
        }
    }

    /**
     * 更新仓位信息
     * @param location 仓位信息
     * @return 更新结果
     */
    @PutMapping("/update")
    public Result update(@RequestBody WarehouseLocation location) {
        boolean success = warehouseLocationService.updateById(location);
        if (success) {
            return Result.success();
        } else {
            return Result.fail("更新失败");
        }
    }

    /**
     * 删除仓位
     * @param id 仓位ID
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Long id) {
        boolean success = warehouseLocationService.removeById(id);
        if (success) {
            return Result.success();
        } else {
            return Result.fail("删除失败");
        }
    }
}