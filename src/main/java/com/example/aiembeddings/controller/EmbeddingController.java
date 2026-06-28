package com.example.aiembeddings.controller;

import com.example.aiembeddings.dto.EmbeddingRequest;
import com.example.aiembeddings.dto.EmbeddingResponse;
import com.example.aiembeddings.dto.SimilarityRequest;
import com.example.aiembeddings.dto.SimilarityResponse;
import com.example.aiembeddings.service.EmbeddingService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ai/embeddings")
public class EmbeddingController {

    private final EmbeddingService embeddingService;

    public EmbeddingController(EmbeddingService embeddingService) {
        this.embeddingService = embeddingService;
    }

    @PostMapping
    public EmbeddingResponse generateEmbedding(@Valid @RequestBody EmbeddingRequest request) {
        return embeddingService.generateEmbedding(request.text());
    }

    @PostMapping("/similarity")
    public SimilarityResponse calculateSimilarity(@Valid @RequestBody SimilarityRequest request) {
        return embeddingService.calculateSimilarity(request.text1(), request.text2());
    }
}
