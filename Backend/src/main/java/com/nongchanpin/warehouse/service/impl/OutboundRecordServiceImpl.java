package com.nongchanpin.warehouse.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nongchanpin.warehouse.entity.OutboundRecord;
import com.nongchanpin.warehouse.mapper.OutboundRecordMapper;
import com.nongchanpin.warehouse.service.OutboundRecordService;
import org.springframework.stereotype.Service;

@Service
public class OutboundRecordServiceImpl extends ServiceImpl<OutboundRecordMapper, OutboundRecord> implements OutboundRecordService {
}
