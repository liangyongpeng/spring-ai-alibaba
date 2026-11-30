package com.zixi.controller;

import jakarta.annotation.Resource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.ToolResponseMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.util.List;

/**
 * @author Administrator
 * @desc 提示词 prompt 学习 出处：https://sca.aliyun.com/en/docs/ai/tutorials/prompt/?spm=7145af80.321ad293.0.0.6f905e63E6jAl1
 * prompt 学习：分为四种角色，包括 system、user、assistant、tool，分别是系统角色、用户角色、助手角色、工具角色
 * system role: 系统角色，指导AI的行为和响应方式，设置AI如何解释和回复输入的参数或者规则，类似于在发起对话之前向AI提供说明。
 * user role: 用户角色，他们向AI提出的问题、命令或陈述。这个角色至关重要，因为它构成了AI响应的基础。
 * assistant role: 助手角色，AI对用户输入的响应，它不仅仅是一个答案或者反应，他对于保持保持对话的流程性至关重要，
 * 通过跟踪AI之前的响应（”助手角色消息“），系统可确保连贯且上下文相关的交互。
 * tool role: 也叫工具/功能角色（Tool/Function Role），专注于响应工具调用助手消息返回附加信息，比如调用一些外部接口。
 */
@RestController
@RequestMapping("/prompt/chatModel")
public class ChatController {

    /**
     * V1 配置 ChatModel 支持自动注入
     */
    @Resource(name = "deepSeekChatModel")
    private ChatModel deepSeekChatModel;

    /**
     * V2 配置 ChatModel 支持自动注入
     */
    @Resource(name = "deepSeekChatClient")
    private ChatClient deepSeekChatClient;


    /**
     * 通过chatModel实现prompt，返回 ChatResponse
     */
    @GetMapping("/steamChatModelChatResponse")
    public Flux<ChatResponse> steamChatModelChatResponse(@RequestParam(value = "msg", defaultValue = "你是谁？") String msg) {
        // 构造系统角色消息
        SystemMessage systemMessage = new SystemMessage("你是一个法律助手，你只能回答法律相关问题，其他问题无可奉告");
        // 构造用户角色消息
        UserMessage userMessage = new UserMessage(msg);
        Prompt prompt = new Prompt(systemMessage, userMessage); //构造提示词
        return deepSeekChatModel.stream(prompt);
    }

    /**
     * 通过chatModel实现 prompt
     */
    @GetMapping("/steamChatModel")
    public Flux<String> steamChatModel(@RequestParam(value = "msg", defaultValue = "你是谁？") String msg) {
        // 构造系统角色消息
        SystemMessage systemMessage = new SystemMessage("你是一个法律助手，你只能回答法律相关问题，其他问题无可奉告");
        // 构造用户角色消息
        UserMessage userMessage = new UserMessage(msg);
        Prompt prompt = new Prompt(systemMessage, userMessage); //构造提示词

        // deepSeekChatModel.stream(prompt.getContents()) 等价于 deepSeekChatModel.stream(prompt).map(chatResponse -> chatResponse.getResults().get(0).getOutput().getText());
        return deepSeekChatModel.stream(prompt.getContents());
    }

    @GetMapping("/steamChatClient")
    public Flux<String> steamChatClient(@RequestParam(value = "msg", defaultValue = "你是谁？") String msg) {
        return deepSeekChatClient.prompt()
                // 构造系统角色消息
                .system("你是一个法律助手，你只能回答法律相关问题，其他问题无可奉告")
                // 构造用户角色消息
                .user(msg)
                .stream()
                .content();
    }

    /**
     * 通过chatClient实现 prompt 的 assistant 角色
     */
    @GetMapping("/steamChatClientAssistant")
    public String steamChatClientAssistant(@RequestParam(value = "msg", defaultValue = "你是谁？") String msg) {
        AssistantMessage assistantMessage = deepSeekChatClient.prompt()
                // 构造系统角色消息
                .system("你是一个法律助手，你只能回答法律相关问题，其他问题无可奉告")
                // 构造用户角色消息
                .user(msg)
                .call().chatResponse().getResult().getOutput();
        return assistantMessage.getText();
    }

    /**
     * 通过chatClient实现 prompt 的 tool 角色
     */
    @GetMapping("/steamChatClientTool")
    public String steamChatClientTool(@RequestParam(value = "msg", defaultValue = "北京") String msg) {
        String result = deepSeekChatClient.prompt()
                // 构造系统角色消息
                .system("你是一个天气助手，你只能回答天气相关问题，其他问题无可奉告")
                // 构造用户角色消息
                .user(msg+"未来三天的天气怎么样？")
                .call().chatResponse().getResult().getOutput().getText();

        ToolResponseMessage toolResponseMessage = new ToolResponseMessage(
                List.of(new ToolResponseMessage.ToolResponse("1", "获得天气",msg))
        );

        result += toolResponseMessage.getText();

        return result;
    }
}
