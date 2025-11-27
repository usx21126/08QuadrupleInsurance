package com.heima.stream.com.example.controller;

import com.heima.stream.com.example.service.MessageSendService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RestController

@RequestMapping("/stream")
public class Stream1MsgController {
    @Resource
    private MessageSendService messageSendService;

    @GetMapping("/send/{msg}")
    public Boolean send(@PathVariable("msg") String msg){
        return messageSendService.sendMsg(msg);
    }

    @GetMapping("/sendDelay/{msg}/{delay}")
    public Boolean sendDelay(@PathVariable("msg") String msg,
                             @PathVariable("delay") Long delay){
        return messageSendService.sendDelayMsg(msg,delay);
    }
}
