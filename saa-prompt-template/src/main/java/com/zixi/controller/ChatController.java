package com.zixi.controller;

import jakarta.annotation.Resource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.util.Map;

/**
 * @author Administrator
 * @desc 多模型共存
 */
@RestController
@RequestMapping("/promptTemplate/chatModel")
public class ChatController {

    /**
     * V1 配置 ChatModel 支持自动注入
     */
    @Resource(name = "deepSeekChatModel")
    private ChatModel deepSeekChatModel;

    @Resource(name = "qwenChatModel")
    private ChatModel qwenChatModel;

    /**
     * V2 配置 ChatClient 支持自动注入
     */
    @Resource(name = "deepSeekChatClient")
    private ChatClient deepSeekChatClient;

    @Resource(name = "qwenChatClient")
    private ChatClient qwenChatClient;

    @GetMapping("/steamChatModel")
    public Flux<String> steamChatModel(@RequestParam(value = "topic") String topic, @RequestParam(value = "format") String format, @RequestParam(value = "maxNumber") int maxNumber){

        PromptTemplate promptTemplate = new PromptTemplate(
                "讲一个{topic}的故事，格式按照{format}返回，故事字数不超过{maxNumber}个字"
        );

        Prompt prompt = promptTemplate.create(Map.of("topic", topic, "format", format, "maxNumber", maxNumber));

        return deepSeekChatModel.stream(prompt.getContents());
    }

}
