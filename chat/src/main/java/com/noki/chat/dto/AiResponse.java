package com.noki.chat.dto;

import java.util.List;

public class AiResponse {
    
    public List<Choice> choices;

    public static class Choice {
        public Message message;
    }

    public static class Message {
        public String role;
        public String content;
    }
}
