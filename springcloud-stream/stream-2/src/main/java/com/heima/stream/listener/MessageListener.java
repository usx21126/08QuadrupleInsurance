package com.heima.stream.listener;

import com.heima.stream.messaging.Stream2DelaySink;
import com.heima.stream.messaging.Stream2Sink;
import com.rabbitmq.client.Channel;
import org.springframework.amqp.support.AmqpHeaders;
import org.springframework.cloud.stream.annotation.EnableBinding;
import org.springframework.cloud.stream.annotation.StreamListener;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.time.LocalDateTime;


@Component
@EnableBinding({Stream2Sink.class, Stream2DelaySink.class})
public class MessageListener {
    @StreamListener(Stream2Sink.STREAM2_INPUT)
    public void receive(String msg){
        System.out.println("接收到消息：" + msg);
    }

    /**
     * 监听延迟队列消息
     * @param msg
     * @param channel   通道-确认消息
     * @param deliveryTag   消费的标识符
     */
    @StreamListener(Stream2DelaySink.STREAM2_DELAY_INPUT)
    public void receiveDelay(String msg,
                             @Header(AmqpHeaders.CHANNEL) Channel channel,
                             @Header(AmqpHeaders.DELIVERY_TAG) Long deliveryTag) throws IOException {
        System.out.println("接收到延迟消息：" + msg + "当前时间：" + LocalDateTime.now());
        //确认消息 如果不确认消息会一直停留在队列中，直到队列消息超时
        channel.basicAck(deliveryTag,false);
    }
}
