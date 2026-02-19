package com.chatapp.realtime_chat.controller;

import com.chatapp.realtime_chat.dto.TypingStatus;
import com.chatapp.realtime_chat.entity.Message;
import com.chatapp.realtime_chat.entity.User;
import com.chatapp.realtime_chat.repository.MessageRepository;
import com.chatapp.realtime_chat.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/messages")
@RequiredArgsConstructor
public class MessageController {

    private final MessageRepository messageRepository;
    private final UserRepository userRepository;

    @GetMapping("/conversation")
    public List<Message> getConversation(
            @RequestParam String user1,
            @RequestParam String user2) {

        User u1 = userRepository.findByEmail(user1).orElseThrow();
        User u2 = userRepository.findByEmail(user2).orElseThrow();

        return messageRepository.findConversation(u1, u2);
    }

    @PutMapping("/seen")
    public void markSeen(@RequestParam Long messageId) {
        Message msg = messageRepository.findById(messageId).orElseThrow();
        msg.setSeen(true);
        messageRepository.save(msg);
    }

    @GetMapping("/last-seen")
    public LocalDateTime lastSeen(@RequestParam String email) {
        return userRepository.findByEmail(email)
                .orElseThrow()
                .getLastSeen();
    }




}
