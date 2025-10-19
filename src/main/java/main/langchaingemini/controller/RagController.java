package main.langchaingemini.controller;

import lombok.RequiredArgsConstructor;
import main.langchaingemini.service.GeminiService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rag")
@RequiredArgsConstructor
public class RagController {

    private final GeminiService geminiService;

    @GetMapping("sync")
    public String chat(@RequestParam String message, @RequestParam String chatId) {
        return geminiService.chat(chatId, message);
    }
}

