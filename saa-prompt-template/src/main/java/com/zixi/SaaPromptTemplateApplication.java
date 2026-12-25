package com.zixi;

import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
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
        // Windows 上 stdout.encoding 默认跟随控制台(GBK)，IDEA 控制台按 UTF-8 解码导致中文乱码；
        // 统一以 UTF-8 输出 System.out / System.err，再配合 logging.charset.console=UTF-8
        try {
            System.setOut(new PrintStream(new FileOutputStream(FileDescriptor.out), true, StandardCharsets.UTF_8.name()));
            System.setErr(new PrintStream(new FileOutputStream(FileDescriptor.err), true, StandardCharsets.UTF_8.name()));
        } catch (UnsupportedEncodingException ignored) {
            // UTF-8 必然受支持，不会发生
        }
        SpringApplication.run(SaaPromptTemplateApplication.class, args);
        System.out.println("+----------------------------------------------------+ ");
        System.out.println("启动状态：启动成功");
        System.out.println("+----------------------------------------------------+ ");
    }
}
