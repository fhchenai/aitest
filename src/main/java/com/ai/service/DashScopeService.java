package com.ai.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class DashScopeService {

    private final ChatClient chatClient;

    public DashScopeService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    /**
     * 简单对话
     */
    public String simpleChat(String message) {
        log.info("简单对话 - 用户消息: {}", message);

        String response = chatClient.prompt()
                .user(message)
                .call()
                .content();

        log.info("简单对话 - AI响应: {}", response);
        return response;
    }

    /**
     * 带系统提示的对话
     */
    public String chatWithSystemPrompt(String systemPrompt, String message) {
        log.info("系统提示对话 - 系统提示: {}, 用户消息: {}", systemPrompt, message);

        String response = chatClient.prompt()
                .system(systemPrompt)
                .user(message)
                .call()
                .content();

        log.info("系统提示对话 - AI响应: {}", response);
        return response;
    }

    /**
     * 专业领域对话 - 编程助手
     */
    public String programmingChat(String message) {
        String systemPrompt = "你是一个专业的编程助手，擅长各种编程语言和技术问题。请用专业但易懂的方式回答编程相关问题。";

        log.info("编程对话 - 用户消息: {}", message);

        String response = chatClient.prompt()
                .system(systemPrompt)
                .user(message)
                .call()
                .content();

        log.info("编程对话 - AI响应: {}", response);
        return response;
    }

    /**
     * 翻译服务
     */
    public String translate(String text, String targetLanguage) {
        String systemPrompt = String.format("你是一个专业的翻译助手。请将用户输入的内容翻译成%s，保持原意不变。", targetLanguage);

        log.info("翻译服务 - 原文: {}, 目标语言: {}", text, targetLanguage);

        String response = chatClient.prompt()
                .system(systemPrompt)
                .user(text)
                .call()
                .content();

        log.info("翻译服务 - 译文: {}", response);
        return response;
    }

    /**
     * 健康检查
     */
    public String healthCheck() {
        try {
            log.info("执行健康检查");

            String response = chatClient.prompt()
                    .user("请简单回复'服务正常'")
                    .call()
                    .content();

            log.info("健康检查成功: {}", response);
            return response;
        } catch (Exception e) {
            log.error("健康检查失败", e);
            throw new RuntimeException("AI服务健康检查失败: " + e.getMessage(), e);
        }
    }

    /**
     * 内容总结
     */
    public String summarizeContent(String content) {
        String systemPrompt = "你是一个专业的内容总结助手。请将用户提供的内容进行简洁明了的总结，突出关键信息。";

        log.info("内容总结 - 原文长度: {}", content.length());

        String response = chatClient.prompt()
                .system(systemPrompt)
                .user("请总结以下内容：\n" + content)
                .call()
                .content();

        log.info("内容总结完成");
        return response;
    }
}