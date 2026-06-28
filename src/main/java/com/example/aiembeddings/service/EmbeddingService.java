package com.example.aiembeddings.service;

import com.example.aiembeddings.dto.EmbeddingResponse;
import com.example.aiembeddings.dto.SimilarityResponse;

public interface EmbeddingService {

    EmbeddingResponse generateEmbedding(String text);

    SimilarityResponse calculateSimilarity(String text1, String text2);
}
