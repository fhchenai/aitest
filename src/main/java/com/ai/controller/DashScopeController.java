package com.ai.controller;

import com.ai.service.DashScopeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Data;
import org.springframework.web.bind.annotation.*;

@Tag(name = "AI对话接口", description = "基于 DashScope 的AI对话功能")
@RestController
@RequestMapping("/api/ai")
public class DashScopeController {

    private final DashScopeService dashScopeService;

    public DashScopeController(DashScopeService dashScopeService) {
        this.dashScopeService = dashScopeService;
    }

    @Operation(summary = "简单对话", description = "向AI发送消息并获取回复")
    @PostMapping("/chat/simple")
    public ChatResponse simpleChat(@RequestBody ChatRequest request) {
        String response = dashScopeService.simpleChat(request.getMessage());
        return new ChatResponse(response);
    }

    @Operation(summary = "带系统提示的对话", description = "使用自定义系统角色进行对话")
    @PostMapping("/chat/with-system")
    public ChatResponse chatWithSystem(@RequestBody SystemChatRequest request) {
        String response = dashScopeService.chatWithSystemPrompt(
                request.getSystemPrompt(),
                request.getMessage()
        );
        return new ChatResponse(response);
    }

    @Operation(summary = "编程助手", description = "专业的编程问题解答")
    @PostMapping("/chat/programming")
    public ChatResponse programmingChat(@RequestBody ChatRequest request) {
        String response = dashScopeService.programmingChat(request.getMessage());
        return new ChatResponse(response);
    }

    @Operation(summary = "翻译服务", description = "多语言翻译功能")
    @PostMapping("/translate")
    public ChatResponse translate(@RequestBody TranslateRequest request) {
        String response = dashScopeService.translate(
                request.getText(),
                request.getTargetLanguage()
        );
        return new ChatResponse(response);
    }

    @Operation(summary = "内容总结", description = "对长文本进行简洁总结")
    @PostMapping("/summarize")
    public ChatResponse summarize(@RequestBody ChatRequest request) {
        String response = dashScopeService.summarizeContent(request.getMessage());
        return new ChatResponse(response);
    }

    @Operation(summary = "健康检查", description = "检查AI服务是否可用")
    @GetMapping("/health")
    public HealthResponse healthCheck() {
        try {
            String response = dashScopeService.healthCheck();
            return new HealthResponse("success", "AI服务正常: " + response);
        } catch (Exception e) {
            return new HealthResponse("error", "AI服务异常: " + e.getMessage());
        }
    }

    // DTO 类
    @Data
    public static class ChatRequest {
        private String message;
    }

    @Data
    public static class SystemChatRequest {
        private String systemPrompt;
        private String message;
    }

    @Data
    public static class TranslateRequest {
        private String text;
        private String targetLanguage;
    }

    @Data
    public static class ChatResponse {
        private String response;

        public ChatResponse(String response) {
            this.response = response;
        }
    }

    @Data
    public static class HealthResponse {
        private String status;
        private String message;

        public HealthResponse(String status, String message) {
            this.status = status;
            this.message = message;
        }
    }
}