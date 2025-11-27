package com.heima.stream.messaging;

import org.springframework.cloud.stream.annotation.Output;
import org.springframework.messaging.MessageChannel;

public interface Stream2Source {
    String STREAM2_OUTPUT = "stream2-output";
    @Output(STREAM2_OUTPUT)
    MessageChannel output();
}
