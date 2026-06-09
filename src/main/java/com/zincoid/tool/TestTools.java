package com.zincoid.tool;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class TestTools {

    @Tool(description = "进行测试打印")
    public String test(@ToolParam(description = "打印的内容文本") String text) {
        log.info("[测试打印] {}", text);
        return "已打印: " + text;
    }
}
