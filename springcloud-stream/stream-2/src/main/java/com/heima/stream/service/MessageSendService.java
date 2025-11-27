package com.heima.stream.service;

import java.util.Map;

public interface MessageSendService {
    Boolean sendMsg(Map<String,Object> msg);
}
