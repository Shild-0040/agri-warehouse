package com.nongchanpin.warehouse.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nongchanpin.warehouse.entity.InboundRecord;
import com.nongchanpin.warehouse.mapper.InboundRecordMapper;
import com.nongchanpin.warehouse.service.InboundRecordService;
import org.springframework.stereotype.Service;

@Service
public class InboundRecordServiceImpl extends ServiceImpl<InboundRecordMapper, InboundRecord> implements InboundRecordService {
}
