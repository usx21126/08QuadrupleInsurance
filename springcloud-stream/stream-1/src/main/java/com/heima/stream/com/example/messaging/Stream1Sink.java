package com.heima.stream.com.example.messaging;

import org.springframework.cloud.stream.annotation.Input;
import org.springframework.messaging.SubscribableChannel;

public interface Stream1Sink {
    String STREAM1_INPUT = "stream1-input";
    @Input(STREAM1_INPUT)
    SubscribableChannel input();
}
