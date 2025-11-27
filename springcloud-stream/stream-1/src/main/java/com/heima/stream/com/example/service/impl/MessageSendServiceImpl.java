package com.heima.stream.com.example.service.impl;

import com.heima.stream.com.example.messaging.Stream1DelaySource;
import com.heima.stream.com.example.messaging.Stream1Source;
import com.heima.stream.com.example.service.MessageSendService;
import org.springframework.cloud.stream.annotation.EnableBinding;
import org.springframework.integration.support.MessageBuilder;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;

@Service
@EnableBinding({Stream1Source.class,Stream1DelaySource.class}) //绑定输出组件
public class MessageSendServiceImpl implements MessageSendService {

    @Resource
    private Stream1Source stream1Source;
    @Resource
    private Stream1DelaySource stream1DelaySource;
    @Override
    public Boolean sendMsg(String msg) {
        Message<String> stringMessage = MessageBuilder.withPayload(msg).build();
        return stream1Source.output().send(stringMessage);
    }

    @Override
    public Boolean sendDelayMsg(String msg, Long delay) {
        //设置消息的延迟时间
        Message<String> stringMessage = MessageBuilder.withPayload(msg).setHeader("x-delay",delay*1000).build();
        System.out.println("发送延迟消息：" + msg + "发送时间：" + LocalDateTime.now());
        return stream1DelaySource.output().send(stringMessage);
    }
}
