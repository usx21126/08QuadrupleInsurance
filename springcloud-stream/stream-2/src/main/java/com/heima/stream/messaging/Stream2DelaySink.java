package com.heima.stream.messaging;

import org.springframework.cloud.stream.annotation.Input;
import org.springframework.messaging.SubscribableChannel;

public interface Stream2DelaySink {
    String STREAM2_DELAY_INPUT = "stream2-delay-input";
    @Input("stream2-delay-input")
    SubscribableChannel input();
}
