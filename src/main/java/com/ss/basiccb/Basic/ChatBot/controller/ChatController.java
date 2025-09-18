package com.ss.basiccb.Basic.ChatBot.controller;

import com.ss.basiccb.Basic.ChatBot.service.DeepSeekService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/chat")
public class ChatController {

    private final DeepSeekService deepSeekService;

    @Autowired
    public ChatController(DeepSeekService deepSeekService) {
        this.deepSeekService = deepSeekService;
    }

    @GetMapping
    public String chat(@RequestParam String message) {
        return "You: " + message + "\n\nDeepSeek: " + deepSeekService.askDeepSeek(message);
    }
}
