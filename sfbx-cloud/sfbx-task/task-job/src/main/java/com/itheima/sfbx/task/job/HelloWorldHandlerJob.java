package com.itheima.sfbx.task.job;

import com.itheima.sfbx.file.feign.FileBusinessFeign;
import com.xxl.job.core.biz.model.ReturnT;
import com.xxl.job.core.handler.annotation.XxlJob;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class HelloWorldHandlerJob {


    @XxlJob(value = "hello-world")
    public ReturnT<String> execute(String param) {
        for (int i = 0; i < 100; i++) {
            System.out.println("------------hello-world--------------"+i);
        }
        ReturnT.SUCCESS.setMsg("计划任务：输出字符-成功");
        return ReturnT.SUCCESS;
    }
}
