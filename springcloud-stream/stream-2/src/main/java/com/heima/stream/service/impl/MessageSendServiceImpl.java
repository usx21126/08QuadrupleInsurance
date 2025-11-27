package com.heima.stream.service.impl;

import com.heima.stream.messaging.Stream2Source;
import com.heima.stream.service.MessageSendService;
import org.springframework.cloud.stream.annotation.EnableBinding;
import org.springframework.context.annotation.EnableMBeanExport;
import org.springframework.integration.support.MessageBuilder;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Map;

@Service
@EnableBinding(Stream2Source.class)
public class MessageSendServiceImpl implements MessageSendService {
    @Resource
    private Stream2Source stream2Source;
    @Override
    public Boolean sendMsg(Map<String,Object> msg) {
        Message<Map<String,Object>> message = MessageBuilder.withPayload(msg).build();
        return stream2Source.output().send(message);
    }
}
