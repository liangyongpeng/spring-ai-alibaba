package com.zixi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @author Administrator
 * @desc 提示词模板学习，内容出处：https://sca.aliyun.com/en/docs/ai/tutorials/prompt/?spm=7145af80.6354641f.0.0.4657a1dcH7bIyF
 * 主要内容：在代码中使用占位符“{xxx}” 的形式，通过参数设置我们的提示词模板
 *
 */
@SpringBootApplication
public class SaaPromptTemplateApplication {
    public static void main(String[] args) {
        SpringApplication.run(SaaPromptTemplateApplication.class, args);
        System.out.println("+----------------------------------------------------+ ");
        System.out.println("启动状态：启动成功");
        System.out.println("+----------------------------------------------------+ ");
    }
}
