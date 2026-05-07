package com.wzcai.wzcai.demo.invoke;

import com.alibaba.cloud.ai.dashscope.api.DashScopeApi;
import com.alibaba.cloud.ai.dashscope.chat.DashScopeChatModel;

import jakarta.annotation.Resource;
import org.springframework.ai.chat.client.advisor.api.Advisor;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.model.ToolContext;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.ai.tool.function.FunctionToolCallback;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class AgentALI implements CommandLineRunner {
    @Resource
    private ChatModel dashscopeChatModel;



    @Override
    public void run(String... args) throws Exception {
        AssistantMessage assistantmessage = dashscopeChatModel.call(new Prompt("你好我是魏子超"))
                .getResult()
                .getOutput();
        System.out.println(assistantmessage.getText());
    }
 }
