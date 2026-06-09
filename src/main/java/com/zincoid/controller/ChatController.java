package com.zincoid.controller;

import com.zincoid.repository.UserHistoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.content.Media;
import org.springframework.util.MimeType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Objects;

@RequestMapping("/ai")
@RestController
@RequiredArgsConstructor
public class ChatController {

    private final UserHistoryRepository userHistoryRepository;
    private final ChatClient chatClient;

    @RequestMapping("/chat")
    public String chat(Long userId, String chatId, String prompt, List<MultipartFile> files) {
        userHistoryRepository.save(userId, chatId);
        if (files == null || files.isEmpty()) {
            return chatClient.prompt()
                    .user(prompt)
                    .advisors(a -> a.param(ChatMemory.CONVERSATION_ID, chatId))
                    .call()
                    .content();
        }
        List<Media> medias = files.stream()
                .map(file -> new Media(
                        MimeType.valueOf(Objects.requireNonNull(file.getContentType())),
                        file.getResource()
                ))
                .toList();
        return chatClient.prompt()
                .user(p -> p.text(prompt).media(medias.toArray(Media[]::new)))
                .advisors(a -> a.param(ChatMemory.CONVERSATION_ID, chatId))
                .call()
                .content();
    }

    // @GetMapping("/chat")
    // public String chat(Long userId, String chatId, String prompt) {
    //     userHistoryRepository.save(userId, chatId);
    //     return chatClient.prompt()
    //             .user(prompt)
    //             .advisors(a -> a.param(ChatMemory.CONVERSATION_ID, chatId))
    //             .call()
    //             .content();
    // }

    // @GetMapping(path = "/stream", produces = "text/html;charset=utf-8")
    // public Flux<@NonNull String> stream(String prompt) {
    //     return chatClient.prompt()
    //             .user(prompt)
    //             .stream()
    //             .content();
    // }
}
