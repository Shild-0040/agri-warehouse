package com.nongchanpin.warehouse.controller;

import com.nongchanpin.warehouse.common.Result;
import com.nongchanpin.warehouse.entity.Warehouse;
import com.nongchanpin.warehouse.service.WarehouseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/warehouse")
public class WarehouseController {

    @Autowired
    private WarehouseService warehouseService;

    @GetMapping("/list")
    public Result list() {
        List<Warehouse> warehouses = warehouseService.list();
        return Result.success(warehouses);
    }

    @PostMapping("/add")
    public Result add(@RequestBody Warehouse warehouse) {
        boolean success = warehouseService.save(warehouse);
        if (success) {
            return Result.success();
        } else {
            return Result.fail("添加失败");
        }
    }

    @PutMapping("/update")
    public Result update(@RequestBody Warehouse warehouse) {
        boolean success = warehouseService.updateById(warehouse);
        if (success) {
            return Result.success();
        } else {
            return Result.fail("更新失败");
        }
    }

    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Long id) {
        boolean success = warehouseService.removeById(id);
        if (success) {
            return Result.success();
        } else {
            return Result.fail("删除失败");
        }
    }
}
