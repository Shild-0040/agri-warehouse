package com.nongchanpin.warehouse.controller;

import com.nongchanpin.warehouse.common.Result;
import com.nongchanpin.warehouse.entity.LossRecord;
import com.nongchanpin.warehouse.service.LossRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/loss")
public class LossRecordController {

    @Autowired
    private LossRecordService lossRecordService;

    @GetMapping("/list")
    public Result list() {
        List<LossRecord> records = lossRecordService.list();
        return Result.success(records);
    }

    @PostMapping("/add")
    public Result add(@RequestBody LossRecord record) {
        boolean success = lossRecordService.save(record);
        if (success) {
            return Result.success();
        } else {
            return Result.fail("添加失败");
        }
    }

    @PutMapping("/update")
    public Result update(@RequestBody LossRecord record) {
        boolean success = lossRecordService.updateById(record);
        if (success) {
            return Result.success();
        } else {
            return Result.fail("更新失败");
        }
    }

    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Long id) {
        boolean success = lossRecordService.removeById(id);
        if (success) {
            return Result.success();
        } else {
            return Result.fail("删除失败");
        }
    }
}
