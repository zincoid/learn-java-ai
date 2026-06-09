package com.zincoid.controller;

import com.zincoid.entity.vo.MessageVO;
import com.zincoid.repository.UserHistoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.messages.Message;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequestMapping("/ai")
@RestController
@RequiredArgsConstructor
public class HistoryController {

    private final UserHistoryRepository userHistoryRepository;
    private final ChatMemory chatMemory;

    @GetMapping("/histories")
    public List<String> histories(Long userId) {
        return userHistoryRepository.get(userId);
    }

    @GetMapping("/history")
    public List<MessageVO> history(String chatId) {
        List<Message> messages = chatMemory.get(chatId);
        return messages.stream()
                .map(MessageVO::new)
                .toList();
    }
}
