package com.nongchanpin.warehouse.controller;

import com.nongchanpin.warehouse.common.Result;
import com.nongchanpin.warehouse.entity.InboundOrderItem;
import com.nongchanpin.warehouse.service.InboundOrderItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inboundOrderItem")
public class InboundOrderItemController {

    @Autowired
    private InboundOrderItemService inboundOrderItemService;

    /**
     * 根据入库单ID查询入库单明细列表
     * @param orderId 入库单ID
     * @return 入库单明细列表
     */
    @GetMapping("/listByOrderId/{orderId}")
    public Result listByOrderId(@PathVariable Long orderId) {
        List<InboundOrderItem> items = inboundOrderItemService.getOrderItemListByOrderId(orderId);
        return Result.success(items);
    }

    /**
     * 根据产品ID查询入库记录
     * @param productId 产品ID
     * @param pageSize 每页大小
     * @param pageNum 页码
     * @return 入库单明细列表
     */
    @GetMapping("/listByProductId/{productId}")
    public Result listByProductId(@PathVariable Long productId, @RequestParam Integer pageSize, @RequestParam Integer pageNum) {
        List<InboundOrderItem> items = inboundOrderItemService.getOrderItemListByProductId(productId, pageSize, pageNum);
        return Result.success(items);
    }

    /**
     * 添加入库单明细
     * @param item 入库单明细信息
     * @return 添加结果
     */
    @PostMapping("/add")
    public Result add(@RequestBody InboundOrderItem item) {
        boolean success = inboundOrderItemService.save(item);
        if (success) {
            return Result.success();
        } else {
            return Result.fail("添加失败");
        }
    }

    /**
     * 批量保存入库单明细
     * @param items 入库单明细列表
     * @return 保存结果
     */
    @PostMapping("/saveBatch")
    public Result saveBatch(@RequestBody List<InboundOrderItem> items) {
        boolean success = inboundOrderItemService.saveBatchOrderItems(items);
        if (success) {
            return Result.success();
        } else {
            return Result.fail("保存失败");
        }
    }

    /**
     * 更新入库单明细
     * @param item 入库单明细信息
     * @return 更新结果
     */
    @PutMapping("/update")
    public Result update(@RequestBody InboundOrderItem item) {
        boolean success = inboundOrderItemService.updateById(item);
        if (success) {
            return Result.success();
        } else {
            return Result.fail("更新失败");
        }
    }

    /**
     * 删除入库单明细
     * @param id 入库单明细ID
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Long id) {
        boolean success = inboundOrderItemService.removeById(id);
        if (success) {
            return Result.success();
        } else {
            return Result.fail("删除失败");
        }
    }
}