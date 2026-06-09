package com.zincoid;

import com.zincoid.utils.VectorDistanceUtils;
import org.junit.jupiter.api.Test;
import org.springframework.ai.document.Document;
import org.springframework.ai.openai.OpenAiEmbeddingModel;
import org.springframework.ai.reader.ExtractedTextFormatter;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.ai.reader.pdf.config.PdfDocumentReaderConfig;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;

import java.util.List;

@SpringBootTest
class LearnJavaAiApplicationTests {

    @Autowired
    private OpenAiEmbeddingModel embeddingModel;

    @Autowired
    private VectorStore vectorStore;

    @Test
    void contextLoads() {
        float[] vec1 = embeddingModel.embed("Hello World");
        float[] vec2 = embeddingModel.embed("Hello");
        float[] vec3 = embeddingModel.embed("Morning");
        System.out.println(VectorDistanceUtils.cosineSimilarity(vec1, vec2));
        System.out.println(VectorDistanceUtils.cosineSimilarity(vec1, vec3));
        System.out.println(VectorDistanceUtils.cosineSimilarity(vec2, vec3));
    }

    @Test
    void testVectorStore() {
        Resource resource = new FileSystemResource("src/main/resources/pdf/text.pdf");
        PagePdfDocumentReader reader = new PagePdfDocumentReader(
                resource,
                PdfDocumentReaderConfig.builder()
                        .withPageExtractedTextFormatter(ExtractedTextFormatter.defaults())
                        .withPagesPerDocument(1)
                        .build()
        );
        List<Document> documents = reader.read();
        vectorStore.add(documents);

        SearchRequest request = SearchRequest.builder()
                .query("Python为什么受欢迎？")
                .topK(1)
                .similarityThreshold(0.5)
                .filterExpression("file_name == 'text.pdf'")
                .build();

        List<Document> results = vectorStore.similaritySearch(request);
        // List<Document> results = vectorStore.similaritySearch("Python为什么受欢迎？");
        for (Document document : results) {
            System.out.println(document.getId());
            System.out.println(document.getScore());
            System.out.println(document.getText());
        }
    }

}
