package com.heima.stream.com.example.messaging;

import org.springframework.cloud.stream.annotation.Output;
import org.springframework.messaging.MessageChannel;

public interface Stream1Source {
    // 要与配置文件中绑定的输出组件名称一致
    String STREAM1_OUTPUT = "stream1-output";
    @Output(STREAM1_OUTPUT)
    public MessageChannel output();
}
