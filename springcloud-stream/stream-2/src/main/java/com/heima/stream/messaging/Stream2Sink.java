package com.heima.stream.messaging;

import org.springframework.cloud.stream.annotation.Input;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.SubscribableChannel;

public interface Stream2Sink {
    String STREAM2_INPUT = "stream2-input";
    @Input(STREAM2_INPUT)
    SubscribableChannel input();
}
