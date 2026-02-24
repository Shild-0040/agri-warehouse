package com.nongchanpin.warehouse.controller;

import com.nongchanpin.warehouse.common.Result;
import com.nongchanpin.warehouse.entity.StockCheck;
import com.nongchanpin.warehouse.service.StockCheckService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/stockCheck")
public class StockCheckController {

    @Autowired
    private StockCheckService stockCheckService;

    /**
     * 根据仓库ID查询盘点记录
     * @param warehouseId 仓库ID
     * @param pageSize 每页大小
     * @param pageNum 页码
     * @return 盘点记录列表
     */
    @GetMapping("/listByWarehouseId/{warehouseId}")
    public Result listByWarehouseId(@PathVariable Long warehouseId, @RequestParam Integer pageSize, @RequestParam Integer pageNum) {
        List<StockCheck> checks = stockCheckService.getCheckListByWarehouseId(warehouseId, pageSize, pageNum);
        return Result.success(checks);
    }

    /**
     * 根据盘点单号查询盘点记录
     * @param checkNo 盘点单号
     * @return 盘点记录
     */
    @GetMapping("/getByNo/{checkNo}")
    public Result getByNo(@PathVariable String checkNo) {
        StockCheck check = stockCheckService.getCheckByNo(checkNo);
        if (check != null) {
            return Result.success(check);
        } else {
            return Result.fail("盘点记录不存在");
        }
    }

    /**
     * 添加盘点记录
     * @param check 盘点记录信息
     * @return 添加结果
     */
    @PostMapping("/add")
    public Result add(@RequestBody StockCheck check) {
        boolean success = stockCheckService.save(check);
        if (success) {
            return Result.success();
        } else {
            return Result.fail("添加失败");
        }
    }

    /**
     * 开始盘点
     * @param check 盘点记录信息
     * @return 开始结果
     */
    @PostMapping("/startCheck")
    public Result startCheck(@RequestBody StockCheck check) {
        boolean success = stockCheckService.startCheck(check);
        if (success) {
            return Result.success();
        } else {
            return Result.fail("开始盘点失败");
        }
    }

    /**
     * 结束盘点
     * @param checkId 盘点记录ID
     * @param remark 备注
     * @return 结束结果
     */
    @PutMapping("/endCheck")
    public Result endCheck(@RequestParam Long checkId, @RequestParam String remark) {
        boolean success = stockCheckService.endCheck(checkId, remark);
        if (success) {
            return Result.success();
        } else {
            return Result.fail("结束盘点失败");
        }
    }

    /**
     * 更新盘点记录
     * @param check 盘点记录信息
     * @return 更新结果
     */
    @PutMapping("/update")
    public Result update(@RequestBody StockCheck check) {
        boolean success = stockCheckService.updateById(check);
        if (success) {
            return Result.success();
        } else {
            return Result.fail("更新失败");
        }
    }

    /**
     * 删除盘点记录
     * @param id 盘点记录ID
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Long id) {
        boolean success = stockCheckService.removeById(id);
        if (success) {
            return Result.success();
        } else {
            return Result.fail("删除失败");
        }
    }
}