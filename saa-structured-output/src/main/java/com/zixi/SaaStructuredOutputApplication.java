package com.zixi;

import java.io.PrintStream;
import java.io.FileOutputStream;
import java.io.FileDescriptor;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 格式化输出示例：
 *  将大模型返回的结果转换为结构化格式，如转为JSON、XML或者Java类。
 */
@SpringBootApplication
public class SaaStructuredOutputApplication {
    public static void main(String[] args) {
        try {
            System.setOut(new PrintStream(new FileOutputStream(FileDescriptor.out), true, StandardCharsets.UTF_8.name()));
            System.setErr(new PrintStream(new FileOutputStream(FileDescriptor.err), true, StandardCharsets.UTF_8.name()));
        } catch (UnsupportedEncodingException ignored) {
            // UTF-8 必然受支持，不会发生
        }
        SpringApplication.run(SaaStructuredOutputApplication.class, args);
        System.out.println("+----------------------------------------------------+ ");
        System.out.println("启动状态：启动成功");
        System.out.println("+----------------------------------------------------+ ");
    }
}

