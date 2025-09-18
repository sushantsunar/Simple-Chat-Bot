package com.ss.basiccb.Basic.ChatBot.controller;

import com.ss.basiccb.Basic.ChatBot.service.GPTService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin(origins = "*")
public class ChatController {

    @Autowired
    private GPTService gptService;

    @PostMapping("/message")
    public String sendMessage(@RequestParam String message) {
        return gptService.getGPTResponse(message);
    }
}
//