package com.nongchanpin.warehouse.controller;

import com.nongchanpin.warehouse.common.Result;
import com.nongchanpin.warehouse.entity.Inventory;
import com.nongchanpin.warehouse.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    @GetMapping("/list")
    public Result list() {
        List<Inventory> inventories = inventoryService.list();
        return Result.success(inventories);
    }

    @PostMapping("/add")
    public Result add(@RequestBody Inventory inventory) {
        boolean success = inventoryService.save(inventory);
        if (success) {
            return Result.success();
        } else {
            return Result.fail("添加失败");
        }
    }

    @PutMapping("/update")
    public Result update(@RequestBody Inventory inventory) {
        boolean success = inventoryService.updateById(inventory);
        if (success) {
            return Result.success();
        } else {
            return Result.fail("更新失败");
        }
    }

    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Long id) {
        boolean success = inventoryService.removeById(id);
        if (success) {
            return Result.success();
        } else {
            return Result.fail("删除失败");
        }
    }
}
