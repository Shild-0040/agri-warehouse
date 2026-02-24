package com.nongchanpin.warehouse.controller;

import com.nongchanpin.warehouse.common.Result;
import com.nongchanpin.warehouse.entity.OutboundOrderItem;
import com.nongchanpin.warehouse.service.OutboundOrderItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/outboundOrderItem")
public class OutboundOrderItemController {

    @Autowired
    private OutboundOrderItemService outboundOrderItemService;

    /**
     * 根据出库单ID查询出库单明细列表
     * @param orderId 出库单ID
     * @return 出库单明细列表
     */
    @GetMapping("/listByOrderId/{orderId}")
    public Result listByOrderId(@PathVariable Long orderId) {
        List<OutboundOrderItem> items = outboundOrderItemService.getOrderItemListByOrderId(orderId);
        return Result.success(items);
    }

    /**
     * 根据产品ID查询出库记录
     * @param productId 产品ID
     * @param pageSize 每页大小
     * @param pageNum 页码
     * @return 出库单明细列表
     */
    @GetMapping("/listByProductId/{productId}")
    public Result listByProductId(@PathVariable Long productId, @RequestParam Integer pageSize, @RequestParam Integer pageNum) {
        List<OutboundOrderItem> items = outboundOrderItemService.getOrderItemListByProductId(productId, pageSize, pageNum);
        return Result.success(items);
    }

    /**
     * 添加出库单明细
     * @param item 出库单明细信息
     * @return 添加结果
     */
    @PostMapping("/add")
    public Result add(@RequestBody OutboundOrderItem item) {
        boolean success = outboundOrderItemService.save(item);
        if (success) {
            return Result.success();
        } else {
            return Result.fail("添加失败");
        }
    }

    /**
     * 批量保存出库单明细
     * @param items 出库单明细列表
     * @return 保存结果
     */
    @PostMapping("/saveBatch")
    public Result saveBatch(@RequestBody List<OutboundOrderItem> items) {
        boolean success = outboundOrderItemService.saveBatchOrderItems(items);
        if (success) {
            return Result.success();
        } else {
            return Result.fail("保存失败");
        }
    }

    /**
     * 更新出库单明细
     * @param item 出库单明细信息
     * @return 更新结果
     */
    @PutMapping("/update")
    public Result update(@RequestBody OutboundOrderItem item) {
        boolean success = outboundOrderItemService.updateById(item);
        if (success) {
            return Result.success();
        } else {
            return Result.fail("更新失败");
        }
    }

    /**
     * 删除出库单明细
     * @param id 出库单明细ID
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Long id) {
        boolean success = outboundOrderItemService.removeById(id);
        if (success) {
            return Result.success();
        } else {
            return Result.fail("删除失败");
        }
    }
}