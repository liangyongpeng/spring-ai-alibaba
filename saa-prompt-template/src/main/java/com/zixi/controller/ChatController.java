package com.zixi.controller;

import jakarta.annotation.Resource;
import java.util.List;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.chat.prompt.SystemPromptTemplate;
import org.springframework.beans.factory.annotation.Value;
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

    @Value("classpath:/template/alex.txt")
    private org.springframework.core.io.Resource userTemplate;

    /**
     * 使用占位符方式替换提示词模板
     */
    @GetMapping("/steamChatModel")
    public Flux<String> steamChatModel(@RequestParam(value = "topic") String topic, @RequestParam(value = "format") String format, @RequestParam(value = "maxNumber") int maxNumber){

        PromptTemplate promptTemplate = new PromptTemplate(
                "讲一个{topic}的故事，格式按照{format}返回，故事字数不超过{maxNumber}个字"
        );

        Prompt prompt = promptTemplate.create(Map.of("topic", topic, "format", format, "maxNumber", maxNumber));

        return deepSeekChatModel.stream(prompt.getContents());
    }

    /**
     * 使用读取文件方式替换文件中的提示词占位符
     */
    @GetMapping("/promptTemplate/chat1")
    public Flux<String> promptTemplate1(@RequestParam(value = "topic") String topic, @RequestParam(value = "format") String format, @RequestParam(value = "maxNumber") int maxNumber){

        PromptTemplate promptTemplate = new PromptTemplate(userTemplate);

        Prompt prompt = promptTemplate.create(Map.of("topic", topic, "format", format, "maxNumber", maxNumber));

        return deepSeekChatModel.stream(prompt.getContents());
    }

    /**
     * 多角色设定
     * 系统消息（SystemMessage）: 设置AI的行为规则和功能边界（xxx助手/什么格式返回/字数控制）
     * 用户消息（UserMessage）: 用户的提问/主题
     * 正确验证： http://localhost:8081/promptTemplate/chatModel/promptTemplate/chat2?sysTopic=法律&userTopic=知识产权
     *
     * 错误验证： http://localhost:8081/promptTemplate/chatModel/promptTemplate/chat2?sysTopic=法律&userTopic=夫妻肺片
     */
    @GetMapping("/promptTemplate/chat2")
    public Flux<String> promptTemplate2(@RequestParam(value = "sysTopic") String sysTopic, @RequestParam(value = "userTopic") String userTopic){

        // 1.SystemMessage
        SystemPromptTemplate systemPromptTemplate = new SystemPromptTemplate("你是{systemTopic}助手,只回答{systemTopic}相关问题，其他的无可奉告，以txt格式输出结果！");
        Message systemMessage = systemPromptTemplate.createMessage(Map.of("systemTopic",sysTopic));

        // 2.UserMessage
        PromptTemplate userPromptTemplate = new PromptTemplate("解释一下{userTopic}");
        Message userMessage = userPromptTemplate.createMessage(Map.of("userTopic",userTopic));

        // 3.组合【关键】 多个Message -> Prompt
        Prompt prompt = new Prompt(List.of(systemMessage,userMessage));

        // 4.调用大模型
        return deepSeekChatModel.stream(prompt.getContents());
    }

    /**
     * 人物角色设定 （ChatModel版本）
     * 系统消息（SystemMessage）: 通过SystemMessage来实现任务设定
     * 设定AI为“医疗专家”时，只回答医疗问题
     * 设定AI为“编程专家”时，只回答编程问题
     * 正确验证： http://localhost:8081/promptTemplate/chatModel/promptTemplate/chat3?question=Java运行机制
     * 正确验证： http://localhost:8081/promptTemplate/chatModel/promptTemplate/chat3?question=今天吃什么
     */
    @GetMapping("/promptTemplate/chat3")
    public Flux<String> promptTemplate3(@RequestParam(value = "question") String question){

        // 1.SystemMessage
        Message systemMessage = new SystemMessage("你是一个Java编程助手，拒绝回答非技术问题！");

        // 2.UserMessage
        UserMessage userMessage = new UserMessage(question);

        // 3.SystemMessage + UserMessage = 完整提示词
        Prompt prompt = new Prompt(List.of(systemMessage,userMessage));

        // 4.调用大模型
        return deepSeekChatModel.stream(prompt.getContents());
    }


    /**
     * 人物角色设定 （ChatClient版本）
     * 系统消息（SystemMessage）: 通过SystemMessage来实现任务设定
     * 设定AI为“医疗专家”时，只回答医疗问题
     * 设定AI为“编程专家”时，只回答编程问题
     * 正确验证： http://localhost:8081/promptTemplate/chatModel/promptTemplate/chat4?question=Java运行机制
     * 正确验证： http://localhost:8081/promptTemplate/chatModel/promptTemplate/chat4?question=今天吃什么
     */
    @GetMapping("/promptTemplate/chat4")
    public Flux<String> promptTemplate4(@RequestParam(value = "question") String question) {
        return deepSeekChatClient.prompt().system("你是一个Java编程助手，拒绝回答非技术问题！")
            .user(question)
            .stream().content();
    }

}
