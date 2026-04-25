package com.noki.chat.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.noki.chat.dto.ChatDto;
import com.noki.chat.services.ChatService;

@RestController
@RequestMapping("/api/chat")
public class ChatController {
    
    @Autowired
    private ChatService chatService;

    @PostMapping
    ResponseEntity<ChatDto> chatResponseWithoutInterface(@RequestBody ChatDto requestChatDto) {
        try {
            ChatDto response = chatService.chatResponseWithoutInterface(requestChatDto.message());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            throw new RuntimeException("Error occurred while fetching chat response", e);
        }
    }
}
