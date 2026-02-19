package com.chatapp.realtime_chat.controller;

import com.chatapp.realtime_chat.entity.Message;
import com.chatapp.realtime_chat.repository.MessageRepository;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class ChatController {

    private final MessageRepository messageRepository;

    public ChatController(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    @MessageMapping("/send")
    @SendTo("/topic/public")
    public Message send(Message message) {

        Message savedMessage = messageRepository.save(message);

        return savedMessage;
    }
}
