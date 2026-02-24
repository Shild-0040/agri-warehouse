package com.nongchanpin.warehouse.controller;

import com.nongchanpin.warehouse.common.Result;
import com.nongchanpin.warehouse.entity.Report;
import com.nongchanpin.warehouse.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/report")
public class ReportController {

    @Autowired
    private ReportService reportService;

    @GetMapping("/list")
    public Result list() {
        List<Report> reports = reportService.list();
        return Result.success(reports);
    }

    @PostMapping("/add")
    public Result add(@RequestBody Report report) {
        boolean success = reportService.save(report);
        if (success) {
            return Result.success();
        } else {
            return Result.fail("添加失败");
        }
    }

    @PutMapping("/update")
    public Result update(@RequestBody Report report) {
        boolean success = reportService.updateById(report);
        if (success) {
            return Result.success();
        } else {
            return Result.fail("更新失败");
        }
    }

    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Long id) {
        boolean success = reportService.removeById(id);
        if (success) {
            return Result.success();
        } else {
            return Result.fail("删除失败");
        }
    }
}
