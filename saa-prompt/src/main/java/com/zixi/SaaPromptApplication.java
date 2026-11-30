package com.zixi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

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
@SpringBootApplication
public class SaaPromptApplication {
    public static void main(String[] args) {
        SpringApplication.run(SaaPromptApplication.class,args);
        System.out.println("+----------------------------------------------------+ ");
        System.out.println("启动状态：启动成功");
        System.out.println("+----------------------------------------------------+ ");
    }
}
