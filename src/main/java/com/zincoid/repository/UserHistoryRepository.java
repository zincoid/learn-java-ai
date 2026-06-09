package com.zincoid.repository;

import java.util.List;

public interface UserHistoryRepository {

    void save(Long userId, String chatId);

    List<String> get(Long userId);
}
