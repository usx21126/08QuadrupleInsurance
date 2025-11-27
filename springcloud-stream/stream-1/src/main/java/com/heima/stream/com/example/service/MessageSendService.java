package com.heima.stream.com.example.service;

public interface MessageSendService {

    Boolean sendMsg(String msg);
    Boolean sendDelayMsg(String msg,Long delay);
}
