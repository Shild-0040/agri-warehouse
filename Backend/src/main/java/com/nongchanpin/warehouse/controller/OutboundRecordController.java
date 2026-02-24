package com.nongchanpin.warehouse.controller;

import com.nongchanpin.warehouse.common.Result;
import com.nongchanpin.warehouse.entity.OutboundRecord;
import com.nongchanpin.warehouse.service.OutboundRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/outbound")
public class OutboundRecordController {

    @Autowired
    private OutboundRecordService outboundRecordService;

    @GetMapping("/list")
    public Result list() {
        List<OutboundRecord> records = outboundRecordService.list();
        return Result.success(records);
    }

    @PostMapping("/add")
    public Result add(@RequestBody OutboundRecord record) {
        boolean success = outboundRecordService.save(record);
        if (success) {
            return Result.success();
        } else {
            return Result.fail("添加失败");
        }
    }

    @PutMapping("/update")
    public Result update(@RequestBody OutboundRecord record) {
        boolean success = outboundRecordService.updateById(record);
        if (success) {
            return Result.success();
        } else {
            return Result.fail("更新失败");
        }
    }

    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Long id) {
        boolean success = outboundRecordService.removeById(id);
        if (success) {
            return Result.success();
        } else {
            return Result.fail("删除失败");
        }
    }
}
