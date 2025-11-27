package com.heima.stream.com.example.messaging;

import org.springframework.cloud.stream.annotation.Output;
import org.springframework.messaging.MessageChannel;

public interface Stream1DelaySource {
    String STREAM1_DELAY_OUTPUT = "stream1-delay-output";
    @Output(STREAM1_DELAY_OUTPUT)
    MessageChannel output();
}
