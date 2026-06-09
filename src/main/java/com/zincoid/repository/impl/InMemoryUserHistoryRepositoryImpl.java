package com.zincoid.repository.impl;

import com.zincoid.repository.UserHistoryRepository;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class InMemoryUserHistoryRepositoryImpl implements UserHistoryRepository {

    private final Map<Long, List<String>> userHistory = new ConcurrentHashMap<>();

    @Override
    public void save(Long userId, String chatId) {
        List<String> chatIds = userHistory
                .computeIfAbsent(userId, k -> new ArrayList<>());
        if (chatIds.contains(chatId)) return;
        chatIds.add(chatId);
    }

    @Override
    public List<String> get(Long userId) {
        return userHistory.getOrDefault(userId, List.of());
    }
}
