package com.heima.stream.controller;

import com.heima.stream.service.MessageSendService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.Map;

@RestController
@RequestMapping("/stream")
public class Stream2MsgController {
    @Resource
    private MessageSendService messageSendService;

    @GetMapping("/send")
    public Boolean send(@RequestParam Map<String,Object> msg){
        System.out.println("发送方消息：" + msg);
        return messageSendService.sendMsg(msg);
    }
}
