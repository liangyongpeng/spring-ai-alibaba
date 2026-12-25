package com.zixi.controller;

import com.zixi.records.StudentRecord;
import jakarta.annotation.Resource;
import java.util.function.Consumer;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.ChatClient.PromptSystemSpec;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

/**
 * @author Administrator
 * @desc 结构化示例
 */
@RestController
@RequestMapping("/stream/chatModel")
public class ChatController {

    /**
     * V1 配置 ChatModel 支持自动注入
     */
    @Resource(name = "deepSeekChatModel")
    private ChatModel deepSeekChatModel;

    @Resource(name = "qwenChatClient")
    private ChatClient qwenChatClient;

    @GetMapping("/struct/chat")
    public StudentRecord chat(@RequestParam(value = "name") String name, @RequestParam(value = "email") String email) {
        return qwenChatClient.prompt().user(new Consumer<ChatClient.PromptUserSpec>(){
            @Override
            public void accept(ChatClient.PromptUserSpec promptUserSpec) {
                promptUserSpec.text("学号1001，我叫{name},大学专业计算机科学与技术,邮箱{email}")
                        .param("name", name)
                        .param("email", email);
            }
        }).call().entity(StudentRecord.class);
    }

    @GetMapping("/struct/chat2")
    public StudentRecord chat2(@RequestParam(value = "name") String name, @RequestParam(value = "email") String email) {
        String stringTemp = "学号1001，我叫{name},软件工程,邮箱{email}";
        return qwenChatClient.prompt().user(promptUserSpec ->
                promptUserSpec.text(stringTemp)
                    .param("name", name)
                    .param("email", email)).call().entity(StudentRecord.class);
    }
}
