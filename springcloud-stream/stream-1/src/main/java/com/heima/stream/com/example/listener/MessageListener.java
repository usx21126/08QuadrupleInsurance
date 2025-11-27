package com.heima.stream.com.example.listener;

import com.heima.stream.com.example.messaging.Stream1Sink;
import org.springframework.cloud.stream.annotation.EnableBinding;
import org.springframework.cloud.stream.annotation.StreamListener;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@EnableBinding(Stream1Sink.class)
public class MessageListener {
    @StreamListener(Stream1Sink.STREAM1_INPUT)
    public void receive(Map<String,Object> msg){
        System.out.println("接收方接收到消息：" + msg);
    }
}
