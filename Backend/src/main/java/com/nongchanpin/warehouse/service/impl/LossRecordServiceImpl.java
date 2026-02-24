package com.nongchanpin.warehouse.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nongchanpin.warehouse.entity.LossRecord;
import com.nongchanpin.warehouse.mapper.LossRecordMapper;
import com.nongchanpin.warehouse.service.LossRecordService;
import org.springframework.stereotype.Service;

@Service
public class LossRecordServiceImpl extends ServiceImpl<LossRecordMapper, LossRecord> implements LossRecordService {
}
