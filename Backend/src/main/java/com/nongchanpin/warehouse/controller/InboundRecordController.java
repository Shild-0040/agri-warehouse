package com.nongchanpin.warehouse.controller;

import com.nongchanpin.warehouse.common.Result;
import com.nongchanpin.warehouse.entity.InboundRecord;
import com.nongchanpin.warehouse.service.InboundRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inbound")
public class InboundRecordController {

    @Autowired
    private InboundRecordService inboundRecordService;

    @GetMapping("/list")
    public Result list() {
        List<InboundRecord> records = inboundRecordService.list();
        return Result.success(records);
    }

    @PostMapping("/add")
    public Result add(@RequestBody InboundRecord record) {
        boolean success = inboundRecordService.save(record);
        if (success) {
            return Result.success();
        } else {
            return Result.fail("添加失败");
        }
    }

    @PutMapping("/update")
    public Result update(@RequestBody InboundRecord record) {
        boolean success = inboundRecordService.updateById(record);
        if (success) {
            return Result.success();
        } else {
            return Result.fail("更新失败");
        }
    }

    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Long id) {
        boolean success = inboundRecordService.removeById(id);
        if (success) {
            return Result.success();
        } else {
            return Result.fail("删除失败");
        }
    }
}
