package com.nongchanpin.warehouse.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.nongchanpin.warehouse.entity.StockCheck;

import java.util.List;

public interface StockCheckService extends IService<StockCheck> {
    /**
     * 根据仓库ID查询盘点记录
     * @param warehouseId 仓库ID
     * @param pageSize 每页大小
     * @param pageNum 页码
     * @return 盘点记录列表
     */
    List<StockCheck> getCheckListByWarehouseId(Long warehouseId, Integer pageSize, Integer pageNum);

    /**
     * 根据盘点单号查询盘点记录
     * @param checkNo 盘点单号
     * @return 盘点记录
     */
    StockCheck getCheckByNo(String checkNo);

    /**
     * 开始盘点
     * @param check 盘点记录
     * @return 是否开始成功
     */
    boolean startCheck(StockCheck check);

    /**
     * 结束盘点
     * @param checkId 盘点记录ID
     * @param remark 备注
     * @return 是否结束成功
     */
    boolean endCheck(Long checkId, String remark);
}