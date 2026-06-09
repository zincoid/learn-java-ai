package com.zincoid.repository.impl;

import com.zincoid.repository.FileRepository;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileWriter;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Properties;

@Slf4j
@Component
@RequiredArgsConstructor
public class LocalPdfFileRepositoryImpl implements FileRepository {

    private static final String FILES_PATH = "files";

    private final VectorStore vectorStore;
    private final Properties chatFiles = new Properties();

    @PostConstruct
    public void init() {
        FileSystemResource pdfResource = new FileSystemResource(FILES_PATH + "/chat.properties");
        if (pdfResource.exists()) {
            try {
                chatFiles.load(new BufferedReader(new InputStreamReader(pdfResource.getInputStream())));
            } catch (Exception e) {
                log.error("Error loading chat files", e);
            }
        }
        FileSystemResource vectorResource = new FileSystemResource(FILES_PATH + "/chat.json");
        if (vectorResource.exists()) {
            SimpleVectorStore simpleVectorStore = (SimpleVectorStore) vectorStore;
            simpleVectorStore.load(vectorResource);
        }
    }

    @PreDestroy
    public void destroy() {
        try {
            chatFiles.store(new FileWriter(FILES_PATH + "/chat.properties"), LocalDateTime.now().toString());
            SimpleVectorStore simpleVectorStore = (SimpleVectorStore) vectorStore;
            simpleVectorStore.save(new File(FILES_PATH + "/chat.json"));
        } catch (Exception e) {
            log.error("Error saving chat files", e);
        }
    }

    @Override
    public boolean save(String chatId, Resource resource) {
        String fileName = resource.getFilename();
        String filePath = FILES_PATH + "/" + fileName;
        File target = new File(Objects.requireNonNull(filePath));
        if (!target.exists()) {
            try {
                Files.copy(resource.getInputStream(), target.toPath());
            } catch (Exception e) {
                log.error("Error saving file", e);
                return false;
            }
        }
        chatFiles.put(chatId, fileName);
        return true;
    }

    @Override
    public Resource getFile(String chatId) {
        return new FileSystemResource(FILES_PATH + "/" + chatFiles.getProperty(chatId));
    }
}
